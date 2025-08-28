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
     * Adds a new running activity to the specified date if input parameters are valid.
     * Valid parameters: speed ≥ 0, distance ≥ 0, duration ≥ 3 seconds, calories ≥ 0.
     * Repetitions default to 1.
     * 
     * @param date The date for the activity
     * @param speed Running speed (≥0)
     * @param distance Distance covered (≥0)
     * @param time Duration in seconds (≥3)
     * @param calories Calories burned (≥0)
     * @return true if activity added successfully, false otherwise
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findOrCreateDayRecord(date);
        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);

        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(exercise);

        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a planned diet to the specified date if no existing diet is present.
     * 
     * @param date The date for the diet
     * @param diet Diet to add
     * @return true if diet added successfully, false otherwise
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates total calories burned from all running activities.
     * Each activity's calories are multiplied by its exercise repetitions.
     * 
     * @return Total calories burned, 0 if no activities
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                total += ra.getCalories() * ra.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes average repetitions across all exercises (planned and running activities).
     * 
     * @return Average rounded to one decimal place, 0.0 if no exercises
     */
    public double findAverageRepetitions() {
        int totalReps = 0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (Exercise e : day.getPlannedExercises()) {
                totalReps += e.getRepetitions();
                count++;
            }
            for (RunningActivity ra : day.getRunnings()) {
                totalReps += ra.getExercise().getRepetitions();
                count++;
            }
        }
        if (count == 0) return 0.0;
        return Math.round((totalReps * 10.0) / count) / 10.0;
    }

    /**
     * Sums total distance covered by all running activities (distance * repetitions).
     * 
     * @return Total distance, 0.0 if no activities
     */
    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                total += ra.getDistance() * ra.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes average running speed across all activities.
     * 
     * @return Average speed rounded to one decimal place, 0.0 if no activities
     */
    public double findAverageRunningSpeed() {
        double sum = 0.0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                sum += ra.getSpeed();
                count++;
            }
        }
        if (count == 0) return 0.0;
        return Math.round((sum / count) * 10.0) / 10.0;
    }

    private DayRecord findOrCreateDayRecord(Date date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        DayRecord newDay = new DayRecord();
        newDay.setDate(date);
        dayRecords.add(newDay);
        return newDay;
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

class Diet {
    // Placeholder for future attributes
}

class Video {
    // Placeholder for future attributes
}
/*=== COMPILE LOG ===
2025-06-27 14:59:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
