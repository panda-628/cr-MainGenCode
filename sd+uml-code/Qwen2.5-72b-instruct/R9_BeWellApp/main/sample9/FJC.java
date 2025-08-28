import java.util.*;

/**
 * Enum representing the operational mode of the BeWell app.
 */
enum Mode {
    NORMAL, LOW_DATA, OFFLINE
}

/**
 * Class representing an exercise with repetitions.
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
    private int time;
    private double distance;
    private Exercise exercise;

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
 * Class representing a planned diet.
 */
class Diet {
    // Attributes can be added in the future
}

/**
 * Class representing a day's record in the calendar.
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
 * Main class representing the BeWell app.
 */
class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Object> videos = new ArrayList<>(); // Placeholder for videos

    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    public List<Object> getVideos() {
        return videos;
    }

    public void setVideos(List<Object> videos) {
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
     * 
     * @param date     The date of the running activity.
     * @param speed    The running speed (≥ 0).
     * @param distance The distance covered (≥ 0).
     * @param time     The duration of the activity (≥ 3 seconds).
     * @param calories The calories burned (≥ 0).
     * @return True if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findDayRecordByDate(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecords.add(dayRecord);
        }

        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);

        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);
        activity.setExercise(exercise);

        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Add a planned diet on a specified date.
     * 
     * @param date The date of the planned diet.
     * @param diet The diet to be added.
     * @return True if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findDayRecordByDate(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecords.add(dayRecord);
        }

        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }

        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculate the total calories burned across all running activities.
     * 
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
     * Find the average number of repetitions across all exercises.
     * 
     * @return The average repetitions, rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;

        for (DayRecord dayRecord : dayRecords) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                totalExercises++;
            }
        }

        return totalExercises > 0 ? Math.round((totalRepetitions / (double) totalExercises) * 10.0) / 10.0 : 0.0;
    }

    /**
     * Calculate the total distance covered across all running activities.
     * 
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
     * Find the average running speed across all running activities.
     * 
     * @return The average running speed, rounded to one decimal place.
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

        return totalActivities > 0 ? Math.round((totalSpeed / totalActivities) * 10.0) / 10.0 : 0.0;
    }

    /**
     * Helper method to find a DayRecord by date.
     * 
     * @param date The date to search for.
     * @return The DayRecord if found, null otherwise.
     */
    public DayRecord findDayRecordByDate(Date date) {
        for (DayRecord dayRecord : dayRecords) {
            if (dayRecord.getDate().equals(date)) {
                return dayRecord;
            }
        }
        return null;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 04:21:30
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:45:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
