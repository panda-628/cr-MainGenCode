import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 enum Mode {
    NORMAL, LOW_DATA, OFFLINE
}

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Adds a new running activity to the specified date.
     * @param date Date of the activity
     * @param speed Running speed (must be ≥0)
     * @param distance Distance covered (must be ≥0)
     * @param time Duration in seconds (must be ≥3)
     * @param calories Calories burned (must be ≥0)
     * @return true if activity is valid and added successfully, false otherwise
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) return false;
        
        DayRecord targetDay = findDayRecordByDate(date);
        if (targetDay == null) {
            targetDay = new DayRecord();
            targetDay.setDate(date);
            dayRecords.add(targetDay);
        }
        
        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);
        
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(exercise);
        
        targetDay.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a diet plan to the specified date if none exists.
     * @param date Date for the diet plan
     * @param diet Diet object to add
     * @return true if diet added successfully, false if already exists
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord targetDay = findDayRecordByDate(date);
        if (targetDay == null) {
            targetDay = new DayRecord();
            targetDay.setDate(date);
            dayRecords.add(targetDay);
        }
        
        if (targetDay.getPlannedDiet() != null) return false;
        
        targetDay.setPlannedDiet(diet);
        return true;
    }

    private DayRecord findDayRecordByDate(Date date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        return null;
    }

    /**
     * Calculates total calories burned from all running activities.
     * @return Sum of calories multiplied by repetitions for each activity
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                total += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes average repetitions across all exercises (planned and activity-based).
     * @return Average rounded to one decimal place, 0.0 if no exercises
     */
    public double findAverageRepetitions() {
        List<Exercise> allExercises = new ArrayList<>();
        for (DayRecord day : dayRecords) {
            allExercises.addAll(day.getPlannedExercises());
            for (RunningActivity activity : day.getRunnings()) {
                allExercises.add(activity.getExercise());
            }
        }
        
        if (allExercises.isEmpty()) return 0.0;
        
        int sum = allExercises.stream().mapToInt(Exercise::getRepetitions).sum();
        return Math.round(sum * 10.0 / allExercises.size()) / 10.0;
    }

    /**
     * Sums total distance covered in all running activities with repetition adjustments.
     * @return Total distance covered, 0.0 if no activities
     */
    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                total += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Calculates average running speed across all activities.
     * @return Average speed rounded to one decimal place, 0.0 if no activities
     */
    public double findAverageRunningSpeed() {
        int count = 0;
        double sum = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                sum += activity.getSpeed();
                count++;
            }
        }
        if (count == 0) return 0.0;
        return Math.round((sum / count) * 10) / 10.0;
    }
}

class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

class Exercise {
    private int repetitions;

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}

class Diet {}

class Video {}
/*=== COMPILE LOG ===
2025-06-27 14:58:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
