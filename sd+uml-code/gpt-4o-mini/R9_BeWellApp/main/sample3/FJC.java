import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing modes of the application.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Class representing the BeWell application.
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
     * @param date The date of the running activity.
     * @param speed The speed of running in km/h.
     * @param distance The distance covered in km.
     * @param time The duration of the run in seconds.
     * @param calories The calories burned during the run.
     * @return true if the activity is recorded successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        DayRecord dayRecord = findOrCreateDayRecord(date);
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for the planned diet.
     * @param diet The diet to be planned.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        if (dayRecord.getPlannedDiet() == null) {
            dayRecord.setPlannedDiet(diet);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total calories burned in the app.
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalCalories += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions, or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;

        for (DayRecord record : dayRecords) {
            for (Exercise exercise : record.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                totalExercises++;
            }
        }

        return totalExercises == 0 ? 0.0 : (double) totalRepetitions / totalExercises;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered, or 0.0 if no running activities exist.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalDistance += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed, or 0.0 if no running activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;

        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalSpeed / count;
    }

    /**
     * Helper method to find or create a DayRecord for a specific date.
     * @param date The date to find or create a DayRecord for.
     * @return The DayRecord for the specified date.
     */
    private DayRecord findOrCreateDayRecord(Date date) {
        for (DayRecord record : dayRecords) {
            if (record.getDate().equals(date)) {
                return record;
            }
        }
        DayRecord newRecord = new DayRecord();
        newRecord.setDate(date);
        dayRecords.add(newRecord);
        return newRecord;
    }
}

/**
 * Class representing an exercise.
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
    // Future attributes can be added based on requirements.
}

/**
 * Class representing a day's records of workouts and diet.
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
 * Class representing a video.
 */
class Video {
    // Future attributes can be added based on requirements.
}
/*=== COMPILE LOG ===
2025-06-30 16:57:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
