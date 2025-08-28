import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the operational modes of the BeWell application.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Main class representing the BeWell application.
 */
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
     * Adds a new running activity on a specified date.
     * @param date The date of the running activity.
     * @param speed The speed of the running activity.
     * @param distance The distance covered in the running activity.
     * @param time The time taken for the running activity.
     * @param calories The calories burned during the running activity.
     * @return true if the activity is recorded successfully, false if any value is invalid.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(speed, distance, time, calories);
        DayRecord record = findOrCreateDayRecord(date);
        record.addRunningActivity(activity);
        return true;
    }

    /**
     * Adds a planned diet to a specified date.
     * @param date The date for the planned diet.
     * @param diet The diet to be added.
     * @return true if the diet is added successfully, false if there is already a diet planned for that date.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord record = findOrCreateDayRecord(date);
        if (record.getPlannedDiet() == null) {
            record.setPlannedDiet(diet);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0 if there are no running activities.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (DayRecord record : dayRecords) {
            totalCalories += record.calculateCaloriesBurned();
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions, or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        double totalRepetitions = 0;
        int exerciseCount = 0;
        for (DayRecord record : dayRecords) {
            for (Exercise exercise : record.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
        }
        return exerciseCount > 0 ? Math.round((totalRepetitions / exerciseCount) * 10.0) / 10.0 : 0.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered, or 0.0 if there are no running activities.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (DayRecord record : dayRecords) {
            totalDistance += record.calculateTotalDistance();
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed, or 0.0 if there are no running activities.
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
        return activityCount > 0 ? Math.round((totalSpeed / activityCount) * 10.0) / 10.0 : 0.0;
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
}

/**
 * Class representing an exercise with its repetitions.
 */
class Exercise {
    private int repetitions;

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Class representing a running activity.
 */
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
        this.exercise = new Exercise(); // Default exercise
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

/**
 * Class representing a diet.
 */
class Diet {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Class representing a record for a specific day.
 */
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
     * Adds a running activity to the day's record.
     * @param activity The running activity to add.
     */
    public void addRunningActivity(RunningActivity activity) {
        runnings.add(activity);
    }

    /**
     * Calculates the total calories burned from running activities.
     * @return The total calories burned for this day.
     */
    public double calculateCaloriesBurned() {
        double totalCalories = 0;
        for (RunningActivity activity : runnings) {
            totalCalories += activity.getCalories();
        }
        return totalCalories;
    }

    /**
     * Calculates the total distance covered by running activities.
     * @return The total distance covered for this day.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (RunningActivity activity : runnings) {
            totalDistance += activity.getDistance();
        }
        return totalDistance;
    }
}

/**
 * Class representing a video.
 */
class Video {
    // Attributes can be added if necessary based on future requirements
}
/*=== COMPILE LOG ===
2025-06-30 16:51:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
