import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the mode of the application
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Class representing the BeWell application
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

    // Getters and Setters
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
     * Adds a new running activity for the specified date
     * @param date The date of the activity
     * @param speed The running speed
     * @param distance The distance covered
     * @param time The duration in seconds
     * @param calories The calories burned
     * @return True if added successfully, false otherwise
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

        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);

        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(exercise);

        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a planned diet for the specified date
     * @param date The date for the diet
     * @param diet The diet plan
     * @return True if added successfully, false otherwise
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord(date);
            dayRecords.add(dayRecord);
        }

        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }

        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Finds the DayRecord for the specified date
     * @param date The date to search for
     * @return The DayRecord if found, null otherwise
     */
    private DayRecord findDayRecord(Date date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        return null;
    }

    /**
     * Calculates the total calories burned across all running activities
     * @return The total calories burned
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                total += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises
     * @return The average repetitions, rounded to one decimal place
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int exerciseCount = 0;

        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                totalRepetitions += activity.getExercise().getRepetitions();
                exerciseCount++;
            }
        }

        if (exerciseCount == 0) {
            return 0.0;
        }
        return Math.round((totalRepetitions / (double) exerciseCount) * 10) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities
     * @return The total distance in kilometers
     */
    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                total += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average running speed across all running activities
     * @return The average speed, rounded to one decimal place
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;

        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                totalSpeed += activity.getSpeed();
                activityCount++;
            }
        }

        if (activityCount == 0) {
            return 0.0;
        }
        return Math.round((totalSpeed / activityCount) * 10) / 10.0;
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

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}

class Diet {
    // Additional attributes can be added as needed
}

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

class Video {
    // Additional attributes can be added as needed
}
/*=== COMPILE LOG ===
2025-06-28 18:22:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
