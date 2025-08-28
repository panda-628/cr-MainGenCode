import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the mode of the app.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Main class representing the Bewell application.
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
     * Add a new running activity on a specified date.
     * @param date The date of the running activity.
     * @param speed The speed of running in km/h.
     * @param distance The distance covered in kilometers.
     * @param time The time taken in seconds.
     * @param calories The calories burned during the activity.
     * @return true if the activity is recorded successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        DayRecord dayRecord = getDayRecordForDate(date);
        RunningActivity activity = new RunningActivity(speed, distance, time, calories);
        dayRecord.getRunnings().add(activity);
        return true;
    }

    private DayRecord getDayRecordForDate(Date date) {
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
     * Add a planned diet on a specified date.
     * @param date The date for the diet.
     * @param diet The diet to be planned.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = getDayRecordForDate(date);
        if (dayRecord.getPlannedDiet() != null) {
            return false; // Only one diet can be planned for a day
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculate the total calories burned from all running activities.
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalCalories += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Compute the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;
        for (DayRecord record : dayRecords) {
            for (Exercise exercise : record.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((double) totalRepetitions / count * 10) / 10.0;
    }

    /**
     * Sum the distance covered across all running activities.
     * @return The total distance, multiplied by repetitions, or 0.0 if no running activities exist.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalDistance += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place, or 0.0 if no running activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;
        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((totalSpeed / count) * 10) / 10.0;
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
    // Future attributes can be added here based on future requirements
}

/**
 * Class representing a day's record of activities and diet.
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
}

/**
 * Class representing a video.
 */
class Video {
    // Future attributes can be added here based on future requirements
}
/*=== COMPILE LOG ===
2025-06-30 16:57:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
