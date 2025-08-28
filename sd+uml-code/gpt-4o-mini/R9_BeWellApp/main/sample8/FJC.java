import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the operating modes of the application.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * The main class of the Bewell application that manages users' activities and diet plans.
 */
class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    public BeWell() {
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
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
     * @param date The date for which the running activity is being added.
     * @param speed The speed of the running activity.
     * @param distance The distance covered in the running activity.
     * @param time The duration of the running activity in seconds.
     * @param calories The calories burned during the running activity.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findOrCreateDayRecord(date);
        RunningActivity runningActivity = new RunningActivity();
        runningActivity.setSpeed(speed);
        runningActivity.setDistance(distance);
        runningActivity.setTime(time);
        runningActivity.setCalories(calories);

        dayRecord.addRunningActivity(runningActivity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for which the diet is being added.
     * @param diet The diet to be added.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        return dayRecord.setPlannedDiet(diet);
    }

    /**
     * Calculates the total calories burned from all recorded exercises.
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (DayRecord dayRecord : dayRecords) {
            totalCalories += dayRecord.calculateTotalCalories();
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        double totalReps = 0;
        int count = 0;

        for (DayRecord dayRecord : dayRecords) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalReps += exercise.getRepetitions();
                count++;
            }
        }
        return (count == 0) ? 0.0 : Math.round((totalReps / count) * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered, or 0.0 if no running activities exist.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0;

        for (DayRecord dayRecord : dayRecords) {
            totalDistance += dayRecord.calculateTotalDistance();
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed rounded to one decimal place, or 0.0 if no running activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;

        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }
        return (count == 0) ? 0.0 : Math.round((totalSpeed / count) * 10) / 10.0;
    }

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
 * Represents an exercise with a number of repetitions.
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
 * Represents a running activity including speed, distance, calories, and time.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time; // in seconds
    private double distance;

    public Exercise getExercise() {
        return new Exercise(); // Placeholder, can be linked to actual Exercise if needed
    }

    public void setExercise(Exercise exercise) {
        // Set an exercise if needed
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
 * Represents a diet plan.
 */
class Diet {
    // Future attributes and methods can be added here
}

/**
 * Represents a record for a specific day including planned exercises, diets, and running activities.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    public DayRecord() {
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

    public boolean setPlannedDiet(Diet plannedDiet) {
        if (this.plannedDiet == null) {
            this.plannedDiet = plannedDiet;
            return true;
        }
        return false; // Only one planned diet allowed
    }

    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }

    public void addRunningActivity(RunningActivity runningActivity) {
        runnings.add(runningActivity);
    }

    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (RunningActivity runningActivity : runnings) {
            totalCalories += runningActivity.getCalories();
        }
        return totalCalories;
    }

    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (RunningActivity runningActivity : runnings) {
            totalDistance += runningActivity.getDistance();
        }
        return totalDistance;
    }
}

/**
 * Represents a video that can be linked with exercises or diets.
 */
class Video {
    // Future attributes and methods can be added here
}
/*=== COMPILE LOG ===
2025-06-30 16:57:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
