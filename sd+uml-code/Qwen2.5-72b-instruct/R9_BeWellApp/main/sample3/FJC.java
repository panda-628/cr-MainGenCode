import java.util.*;

/**
 * Enum representing the mode of the application.
 */
enum Mode {
    NORMAL, LOW_DATA, OFFLINE
}

/**
 * Main class representing the BeWell application.
 */
 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

    // Getters and Setters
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
     * @param date The date of the activity (yyyy-MM-dd).
     * @param speed The running speed (≥ 0).
     * @param distance The distance covered (≥ 0).
     * @param time The duration of the activity in seconds (≥ 3).
     * @param calories The calories burned (≥ 0).
     * @return true if the activity was successfully added, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        DayRecord dayRecord = findOrCreateDayRecord(date);
        RunningActivity activity = new RunningActivity();
        Exercise exercise = new Exercise();
        exercise.setRepetitions(1); // Default repetitions
        activity.setExercise(exercise);
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a planned diet to the specified date.
     * @param date The date for which the diet is planned.
     * @param diet The diet to be added.
     * @return true if the diet was successfully added, false otherwise.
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
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0.0 if no activities exist.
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
     * @return The average repetitions rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((totalRepetitions / (double) count) * 10.0) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance covered, or 0.0 if no activities exist.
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
     * @return The average speed rounded to one decimal place, or 0.0 if no activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((totalSpeed / (double) count) * 10.0) / 10.0;
    }

    // Helper method to find or create a DayRecord for a given date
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
 * Represents a single day's record in the application.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    // Getters and Setters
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

    // Getters and Setters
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
 * Represents an exercise with repetitions.
 */
class Exercise {
    private int repetitions;

    // Getters and Setters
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
 * Represents a video stored in the application.
 */
class Video {
    // Attributes can be added in the future
}
/*=== COMPILE LOG ===
2025-07-02 15:46:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
