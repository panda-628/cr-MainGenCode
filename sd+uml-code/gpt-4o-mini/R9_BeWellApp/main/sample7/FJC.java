import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the various modes in which the app can operate.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Main class managing the Bewell application state.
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
     * @param date The date of the running activity.
     * @param speed The speed of running in km/h.
     * @param distance The distance run in kilometers.
     * @param time The duration of the running activity in seconds.
     * @param calories The calories burned during the activity.
     * @return true if the activity is recorded successfully; false otherwise.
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
        activity.setExercise(new Exercise());

        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date of the planned diet.
     * @param diet The diet to be planned.
     * @return true if the diet is added successfully; false if already exists.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        if (dayRecord.getPlannedDiet() != null) {
            return false; // Diet already exists for this date
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return Total calories burned; returns 0 if no running activities exist.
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
     * Computes the average number of repetitions across all exercises.
     * @return Average repetitions rounded to one decimal place; returns 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int exerciseCount = 0;

        for (DayRecord record : dayRecords) {
            for (Exercise exercise : record.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
        }
        return exerciseCount > 0 ? Math.round((double) totalRepetitions / exerciseCount * 10) / 10.0 : 0.0;
    }

    /**
     * Sums the total distance covered across all running activities.
     * @return Total distance covered; returns 0.0 if no running activities exist.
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
     * Calculates the average running speed across all running activities.
     * @return Average running speed rounded to one decimal place; returns 0.0 if no running activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;

        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalSpeed += activity.getSpeed();
                activityCount++;
            }
        }
        return activityCount > 0 ? Math.round((totalSpeed / activityCount) * 10) / 10.0 : 0.0;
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
 * Class representing an exercise with a number of repetitions.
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
 * Class representing a diet plan.
 */
class Diet {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Class representing a video.
 */
class Video {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Class representing a record for a specific day.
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
/*=== COMPILE LOG ===
2025-06-30 16:59:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
