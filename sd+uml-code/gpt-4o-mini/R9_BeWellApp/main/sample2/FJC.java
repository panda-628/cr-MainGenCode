import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the different modes of the Bewell application.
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
     *
     * @param date     The date of the running activity.
     * @param speed    The speed of running in km/h.
     * @param distance The distance ran in km.
     * @param time     The duration of the run in seconds.
     * @param calories The calories burned during the run.
     * @return true if the activity was added successfully, false otherwise.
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
        runningActivity.setExercise(new Exercise(1)); // Default repetitions to 1
        dayRecord.addRunningActivity(runningActivity);
        return true;
    }

    /**
     * Add a planned diet for a specified date.
     *
     * @param date The date of the diet.
     * @param diet The diet to be added.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        if (dayRecord.getPlannedDiet() != null) {
            return false; // Only one planned diet is allowed per day
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculate the total calories burned across all running activities.
     *
     * @return Total calories burned.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord record : dayRecords) {
            totalCalories += record.calculateTotalCalories();
        }
        return totalCalories;
    }

    /**
     * Calculate the average number of repetitions across all exercises.
     *
     * @return Average repetitions rounded to one decimal place.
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
        return count > 0 ? Math.round((double) totalRepetitions / count * 10) / 10.0 : 0.0;
    }

    /**
     * Calculate total distance covered across all running activities.
     *
     * @return Total distance in km.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord record : dayRecords) {
            totalDistance += record.calculateTotalDistance();
        }
        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities.
     *
     * @return Average speed rounded to one decimal place.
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
        return count > 0 ? Math.round((totalSpeed / count) * 10) / 10.0 : 0.0;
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
 * Class representing an exercise with repetitions.
 */
class Exercise {
    private int repetitions;

    public Exercise(int repetitions) {
        this.repetitions = repetitions;
    }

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
    private double speed; // in km/h
    private double calories; // burned
    private int time; // in seconds
    private double distance; // in km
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
 * Class representing a diet.
 */
class Diet {
    // Additional diet attributes can be added here in future.
}

/**
 * Class representing a record of a specific day's activities.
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
     * Add a running activity to the day's records.
     *
     * @param runningActivity The running activity to add.
     */
    public void addRunningActivity(RunningActivity runningActivity) {
        this.runnings.add(runningActivity);
    }

    /**
     * Calculate total calories burned from running activities for this day.
     *
     * @return Total calories burned.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (RunningActivity activity : runnings) {
            totalCalories += activity.getCalories() * activity.getExercise().getRepetitions();
        }
        return totalCalories;
    }

    /**
     * Calculate total distance covered from running activities for this day.
     *
     * @return Total distance in km.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (RunningActivity activity : runnings) {
            totalDistance += activity.getDistance() * activity.getExercise().getRepetitions();
        }
        return totalDistance;
    }
}

/**
 * Class representing a video.
 */
class Video {
    // Additional video attributes can be added here in future.
}
/*=== COMPILE LOG ===
2025-06-30 16:54:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
