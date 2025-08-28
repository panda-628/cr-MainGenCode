import java.util.*;

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

    /**
     * Retrieves the list of day records.
     * @return The list of day records.
     */
    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    /**
     * Sets the list of day records.
     * @param dayRecords The list of day records to set.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Retrieves the list of videos.
     * @return The list of videos.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Sets the list of videos.
     * @param videos The list of videos to set.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Retrieves the current mode of the application.
     * @return The current mode.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Sets the mode of the application.
     * @param mode The mode to set.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Adds a new running activity to the specified date.
     * @param date The date of the activity (format yyyy-MM-dd).
     * @param speed The running speed in km/h.
     * @param distance The distance covered in kilometers.
     * @param time The duration of the activity in seconds.
     * @param calories The calories burned during the activity.
     * @return True if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int time, double calories) {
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
     * @param date The date of the diet (format yyyy-MM-dd).
     * @param diet The diet to be added.
     * @return True if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(String date, Diet diet) {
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
     * Finds the average number of repetitions across all exercises.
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
        return totalExercises == 0 ? 0.0 : Math.round((double) totalRepetitions / totalExercises * 10.0) / 10.0;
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
     * Finds the average running speed across all activities.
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
        return totalActivities == 0 ? 0.0 : Math.round(totalSpeed / totalActivities * 10.0) / 10.0;
    }

    private DayRecord findOrCreateDayRecord(String date) {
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
    // Attributes can be added as needed
}

class DayRecord {
    private String date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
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

class Video {
    // Attributes can be added as needed
}

enum Mode {
    NORMAL, LOW_DATA, OFFLINE
}
/*=== COMPILE LOG ===
2025-07-02 15:46:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
