import java.util.ArrayList;
import java.util.Date;
import java.util.List;

enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    public BeWell() {
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
        this.mode = Mode.NORMAL; // Default mode
    }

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
     * Add a new running activity on a specified date.
     * @param date The date of the running activity.
     * @param speed The speed of the run (must be >= 0).
     * @param distance The distance run (must be >= 0).
     * @param time The duration of the run in seconds (must be >= 3).
     * @param calories The calories burned (must be >= 0).
     * @return true if the activity was added successfully, false if any value is invalid.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        
        DayRecord dayRecord = findOrCreateDayRecord(date);
        RunningActivity runningActivity = new RunningActivity(speed, distance, time, calories);
        dayRecord.addRunning(runningActivity);
        return true;
    }

    /**
     * Add a planned diet on a specified date.
     * @param date The date for the planned diet.
     * @param diet The Diet object to be added.
     * @return true if the diet was added successfully, false if a diet already exists for that date.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        if (dayRecord.getPlannedDiet() != null) {
            return false; // A diet already exists for this date.
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    private DayRecord findOrCreateDayRecord(Date date) {
        for (DayRecord record : dayRecords) {
            if (record.getDate().equals(date)) {
                return record;
            }
        }
        DayRecord newRecord = new DayRecord(date);
        dayRecords.add(newRecord);
        return newRecord;
    }

    /**
     * Calculate the total calories burned across all running activities.
     * @return Total calories burned, or 0 if no running activities exist.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (DayRecord record : dayRecords) {
            totalCalories += record.calculateTotalCalories();
        }
        return totalCalories;
    }

    /**
     * Compute the average number of repetitions across all exercises.
     * @return Average repetitions rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int exerciseCount = 0;

        for (DayRecord record : dayRecords) {
            for (Exercise exercise : record.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
        }

        return exerciseCount == 0 ? 0.0 : Math.round((double) totalRepetitions / exerciseCount * 10) / 10.0;
    }

    /**
     * Calculate the total distance covered across all running activities.
     * @return Total distance covered, or 0.0 if no running activities exist.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (DayRecord record : dayRecords) {
            totalDistance += record.calculateTotalDistance();
        }
        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities.
     * @return Average speed rounded to one decimal place, or 0.0 if no running activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
        int activityCount = 0;

        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalSpeed += activity.getSpeed();
                activityCount++;
            }
        }

        return activityCount == 0 ? 0.0 : Math.round((totalSpeed / activityCount) * 10) / 10.0;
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
    private int time; // in seconds
    private double distance;
    private Exercise exercise;

    public RunningActivity(double speed, double distance, int time, double calories) {
        this.speed = speed;
        this.distance = distance;
        this.time = time;
        this.calories = calories;
        this.exercise = new Exercise(); // Default exercise, can be set later.
        this.exercise.setRepetitions(1); // Default repetitions
    }

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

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
}

class Diet {
    // Attributes can be added if necessary based on future requirements
}

class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    public DayRecord(Date date) {
        this.date = date;
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
    }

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

    /**
     * Add a running activity to this day's records.
     * @param runningActivity The running activity to add.
     */
    public void addRunning(RunningActivity runningActivity) {
        this.runnings.add(runningActivity);
    }

    /**
     * Calculate the total calories burned from all running activities for this day.
     * @return Total calories burned, or 0.0 if no running activities exist.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (RunningActivity activity : runnings) {
            totalCalories += activity.getCalories();
        }
        return totalCalories;
    }

    /**
     * Calculate the total distance covered from all running activities for this day.
     * @return Total distance covered, or 0.0 if no running activities exist.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (RunningActivity activity : runnings) {
            totalDistance += activity.getDistance();
        }
        return totalDistance;
    }
}

class Video {
    // Attributes can be added if necessary based on future requirements
}
/*=== COMPILE LOG ===
2025-06-30 16:57:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
