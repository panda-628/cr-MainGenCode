import java.util.*;

/**
 * Represents the main application class for managing weight loss/gain activities.
 */
 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    public BeWell() {
        this.mode = Mode.NORMAL;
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
     * @param date The date of the running activity.
     * @param speed The running speed (in km/h).
     * @param distance The distance covered (in km).
     * @param time The duration of the activity (in seconds).
     * @param calories The calories burned during the activity.
     * @return True if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findOrCreateDayRecord(date);
        Exercise exercise = new Exercise();
        RunningActivity runningActivity = new RunningActivity(speed, distance, time, calories, exercise);

        dayRecord.getRunnings().add(runningActivity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for which the diet is planned.
     * @param diet The planned diet.
     * @return True if the diet is added successfully, false if a diet already exists for the date.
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
     * @return The total calories burned, or 0 if no running activities exist.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity running : dayRecord.getRunnings()) {
                totalCalories += running.getCalories() * running.getExercise().getRepetitions();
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
            for (RunningActivity running : dayRecord.getRunnings()) {
                totalRepetitions += running.getExercise().getRepetitions();
                count++;
            }
        }

        return count == 0 ? 0.0 : Math.round((double) totalRepetitions / count * 10.0) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance covered, or 0.0 if no running activities exist.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity running : dayRecord.getRunnings()) {
                totalDistance += running.getDistance() * running.getExercise().getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average speed rounded to one decimal place, or 0.0 if no running activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;

        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity running : dayRecord.getRunnings()) {
                totalSpeed += running.getSpeed();
                count++;
            }
        }

        return count == 0 ? 0.0 : Math.round(totalSpeed / count * 10.0) / 10.0;
    }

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
 * Represents a single day in the calendar.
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
 * Represents an exercise with repetitions.
 */
class Exercise {
    private int repetitions;

    public Exercise() {
        this.repetitions = 1; // Default value
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a running activity, which is a type of exercise.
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
 * Represents a planned diet for a specific day.
 */
class Diet {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Represents a video resource.
 */
class Video {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Enum representing the app's operating mode.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}
/*=== COMPILE LOG ===
2025-07-02 15:45:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
