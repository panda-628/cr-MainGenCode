import java.util.*;

/**
 * Represents the main application class.
 */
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
     * Adds a new running activity on a specified date.
     * @param date The date of the activity (format yyyy-MM-dd).
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param time The duration of the activity in seconds.
     * @param calories The calories burned during the activity.
     * @return True if the activity is successfully added, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        DayRecord dayRecord = findOrCreateDayRecord(date);
        Exercise exercise = new Exercise();
        exercise.setRepetitions(1); // Default repetitions
        RunningActivity activity = new RunningActivity(speed, distance, time, calories, exercise);
        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for which the diet is planned.
     * @param diet The diet to be added.
     * @return True if the diet is successfully added, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        if (dayRecord.getPlannedDiet() != null) {
            return false; // Only one diet allowed per day
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalCalories += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalRepetitions += activity.getExercise().getRepetitions();
                totalExercises++;
            }
        }
        return totalExercises == 0 ? 0.0 : Math.round((totalRepetitions / (double) totalExercises) * 10.0) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance covered.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalDistance += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Finds the average running speed across all running activities.
     * @return The average speed rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((totalSpeed / totalActivities) * 10.0) / 10.0;
    }

    /**
     * Finds or creates a DayRecord for the given date.
     * @param date The date to search for.
     * @return The existing or newly created DayRecord.
     */
    private DayRecord findOrCreateDayRecord(Date date) {
        for (DayRecord dayRecord : dayRecords) {
            if (dayRecord.getDate().equals(date)) {
                return dayRecord;
            }
        }
        DayRecord newDayRecord = new DayRecord();
        newDayRecord.setDate(date);
        dayRecords.add(newDayRecord);
        return newDayRecord;
    }
}

/**
 * Represents a single day's record.
 */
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

/**
 * Represents a running activity.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    public RunningActivity(double speed, double distance, int time, double calories, Exercise exercise) {
        this.speed = speed;
        this.distance = distance;
        this.time = time;
        this.calories = calories;
        this.exercise = exercise;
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
 * Represents an exercise.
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
 * Represents a planned diet.
 */
class Diet {
    // Attributes can be added in the future
}

/**
 * Represents a video resource.
 */
class Video {
    // Attributes can be added in the future
}

/**
 * Enum representing the app's operational modes.
 */
enum Mode {
    NORMAL, LOW_DATA, OFFLINE
}
/*=== COMPILE LOG ===
2025-07-02 15:45:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
