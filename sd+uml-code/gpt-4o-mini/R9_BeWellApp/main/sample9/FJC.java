import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents the mode of the application.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Main class for the Bewell application.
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
     * @param speed The running speed in km/h (must be >= 0).
     * @param distance The distance ran in kilometers (must be >= 0).
     * @param time The time taken in seconds (must be >= 3).
     * @param calories The calories burnt (must be >= 0).
     * @return true if the activity is successfully added, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        
        DayRecord dayRecord = findOrCreateDayRecord(date);
        RunningActivity runningActivity = new RunningActivity(speed, distance, time, calories, new Exercise());
        dayRecord.addRunningActivity(runningActivity);
        return true;
    }

    /**
     * Adds a planned diet for a specified date.
     * @param date The date of the planned diet.
     * @param diet The diet to be added.
     * @return true if the diet is successfully added, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        return dayRecord.setPlannedDiet(diet);
    }

    /**
     * Calculates the total calories burnt based on running activities.
     * @return The total calories burnt.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (DayRecord record : dayRecords) {
            totalCalories += record.calculateTotalCalories();
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        int totalReps = 0;
        int count = 0;
        for (DayRecord record : dayRecords) {
            totalReps += record.getTotalRepetitions();
            count += record.getPlannedExercises().size();
        }
        return count == 0 ? 0.0 : Math.round((double) totalReps / count * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered.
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
     * @return The average running speed rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;
        for (DayRecord record : dayRecords) {
            totalSpeed += record.getTotalRunningSpeed();
            count += record.getRunnings().size();
        }
        return count == 0 ? 0.0 : Math.round((totalSpeed / count) * 10) / 10.0;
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
 * Represents a running activity with speed, calories, time, and distance.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time; // in seconds
    private double distance; // in kilometers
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
 * Represents a diet plan (can be extended with attributes as necessary).
 */
class Diet {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Represents a record for a specific day with planned exercises, diet, and running activities.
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

    public boolean setPlannedDiet(Diet plannedDiet) {
        if (this.plannedDiet == null) {
            this.plannedDiet = plannedDiet;
            return true;
        }
        return false; // Cannot set more than one diet per day
    }

    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    public void addRunningActivity(RunningActivity runningActivity) {
        this.runnings.add(runningActivity);
    }

    /**
     * Calculates the total calories burnt from running activities.
     * @return The total calories burnt.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (RunningActivity activity : runnings) {
            totalCalories += activity.getCalories();
        }
        return totalCalories;
    }

    /**
     * Calculates the total distance covered in running activities.
     * @return The total distance in kilometers.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (RunningActivity activity : runnings) {
            totalDistance += activity.getDistance();
        }
        return totalDistance;
    }

    /**
     * Gets the total repetitions of planned exercises.
     * @return The total repetitions.
     */
    public int getTotalRepetitions() {
        int totalReps = 0;
        for (Exercise exercise : plannedExercises) {
            totalReps += exercise.getRepetitions();
        }
        return totalReps;
    }

    /**
     * Gets the average running speed of all running activities.
     * @return The average speed.
     */
    public double getTotalRunningSpeed() {
        double totalSpeed = 0;
        for (RunningActivity activity : runnings) {
            totalSpeed += activity.getSpeed();
        }
        return totalSpeed;
    }
}

/**
 * Represents a video (can be extended with attributes as necessary).
 */
class Video {
    // Attributes can be added if necessary based on future requirements
}
/*=== COMPILE LOG ===
2025-06-30 16:55:21
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
