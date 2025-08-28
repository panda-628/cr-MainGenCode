import java.util.*;
import java.util.stream.Collectors;

/**
 * Enum representing the mode of the application.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Represents a diet plan.
 */
class Diet {
    // Additional attributes can be added as needed
}

/**
 * Represents a video, potentially from YouTube.
 */
class Video {
    // Additional attributes can be added as needed
}

/**
 * Represents an exercise with repetitions.
 */
class Exercise {
    private int repetitions;

    public Exercise() {
        this.repetitions = 1;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a running activity with associated metrics.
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
        this.exercise = new Exercise();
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
 * Represents a day's record containing exercises, diet, and running activities.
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
        this.plannedDiet = null;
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

    public void addRunningActivity(RunningActivity activity) {
        this.runnings.add(activity);
    }
}

/**
 * Main application class managing user's fitness data.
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

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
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

    /**
     * Adds a new running activity for the specified date.
     * @param date The date of the activity.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param time The duration in seconds.
     * @param calories The calories burned.
     * @return True if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord(date);
            dayRecords.add(dayRecord);
        }

        RunningActivity activity = new RunningActivity(speed, distance, time, calories);
        dayRecord.addRunningActivity(activity);
        return true;
    }

    /**
     * Adds a planned diet for the specified date.
     * @param date The date for the diet plan.
     * @param diet The diet plan to add.
     * @return True if the diet was added successfully, false if a diet already exists for that date.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord(date);
            dayRecords.add(dayRecord);
        }

        if (dayRecord.getPlannedDiet() == null) {
            dayRecord.setPlannedDiet(diet);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        return dayRecords.stream()
                .flatMap(day -> day.getRunnings().stream())
                .mapToDouble(activity -> activity.getCalories() * activity.getExercise().getRepetitions())
                .sum();
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions, rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        List<Exercise> allExercises = dayRecords.stream()
                .flatMap(day -> day.getRunnings().stream())
                .map(RunningActivity::getExercise)
                .collect(Collectors.toList());

        if (allExercises.isEmpty()) {
            return 0.0;
        }

        double totalRepetitions = allExercises.stream()
                .mapToInt(Exercise::getRepetitions)
                .sum();

        return Math.round(totalRepetitions / allExercises.size() * 10.0) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities, considering repetitions.
     * @return The total distance in kilometers.
     */
    public double calculateTotalDistance() {
        return dayRecords.stream()
                .flatMap(day -> day.getRunnings().stream())
                .mapToDouble(activity -> activity.getDistance() * activity.getExercise().getRepetitions())
                .sum();
    }

    /**
     * Calculates the average running speed across all activities.
     * @return The average speed in km/h, rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        List<RunningActivity> allActivities = dayRecords.stream()
                .flatMap(day -> day.getRunnings().stream())
                .collect(Collectors.toList());

        if (allActivities.isEmpty()) {
            return 0.0;
        }

        double totalDistance = allActivities.stream()
                .mapToDouble(RunningActivity::getDistance)
                .sum();

        int totalTime = allActivities.stream()
                .mapToInt(RunningActivity::getTime)
                .sum();

        if (totalTime == 0) {
            return 0.0;
        }

        double averageSpeed = (totalDistance / totalTime) * 3.6; // Convert m/s to km/h
        return Math.round(averageSpeed * 10.0) / 10.0;
    }

    private DayRecord findDayRecord(Date date) {
        return dayRecords.stream()
                .filter(day -> day.getDate().equals(date))
                .findFirst()
                .orElse(null);
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:22:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
