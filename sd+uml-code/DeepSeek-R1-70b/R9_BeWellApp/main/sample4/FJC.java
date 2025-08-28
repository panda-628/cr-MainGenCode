import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Enum for application modes
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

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

class RunningActivity extends Exercise {
    private double speed;
    private double calories;
    private int time;
    private double distance;

    public RunningActivity(double speed, double calories, int time, double distance, int repetitions) {
        super(repetitions);
        this.speed = speed;
        this.calories = calories;
        this.time = time;
        this.distance = distance;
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
    // Additional attributes can be added as needed
}

class Video {
    // Additional attributes can be added as needed
}

class DayRecord {
    private LocalDate date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    public DayRecord(LocalDate date) {
        this.date = date;
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
        this.plannedDiet = null;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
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
    public boolean addRunningActivity(LocalDate date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord(date);
            dayRecords.add(dayRecord);
        }

        Exercise exercise = new Exercise(1);
        RunningActivity runningActivity = new RunningActivity(speed, calories, time, distance, 1);
        dayRecord.getRunnings().add(runningActivity);
        return true;
    }

    /**
     * Adds a planned diet for the specified date.
     * @param date The date for the diet.
     * @param diet The diet plan to add.
     * @return True if the diet was added successfully, false if a diet already exists for this date.
     */
    public boolean addDiet(LocalDate date, Diet diet) {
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
     * Calculates the total calories burned from all running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalCalories += activity.getCalories() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Finds the average number of repetitions across all exercises.
     * @return The average repetitions, rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int exerciseCount = 0;

        for (DayRecord dayRecord : dayRecords) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalRepetitions += activity.getRepetitions();
                exerciseCount++;
            }
        }

        if (exerciseCount == 0) {
            return 0.0;
        }
        return Math.round((totalRepetitions / (double) exerciseCount) * 10.0) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance in kilometers.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Computes the average running speed across all running activities.
     * @return The average speed in km/h, rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;

        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalSpeed += activity.getSpeed();
                activityCount++;
            }
        }

        if (activityCount == 0) {
            return 0.0;
        }
        return Math.round((totalSpeed / activityCount) * 10.0) / 10.0;
    }

    private DayRecord findDayRecord(LocalDate date) {
        for (DayRecord dayRecord : dayRecords) {
            if (dayRecord.getDate().equals(date)) {
                return dayRecord;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:18:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
