import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Enum for application mode
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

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

class Diet {
    // Additional attributes can be added as needed
}

class Video {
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
        this.plannedDiet = null;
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

    public void addRunningActivity(RunningActivity activity) {
        this.runnings.add(activity);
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
     * Adds a new running activity for a specified date.
     * @param date The date for the activity.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param time The duration in seconds.
     * @param calories The calories burned.
     * @return True if the activity was successfully added, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        // Find or create the DayRecord for the given date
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
     * Adds a planned diet for a specified date.
     * @param date The date for the diet.
     * @param diet The diet plan to add.
     * @return True if the diet was successfully added, false if a diet already exists for this date.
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

    private DayRecord findDayRecord(Date date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        return null;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0 if there are no activities.
     */
    public double calculateTotalCalories() {
        double total = 0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                total += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions, rounded to one decimal place, or 0.0 if no exercises exist.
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
     * Sums the total distance covered across all running activities, considering repetitions.
     * @return The total distance in km, or 0.0 if no activities exist.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                totalDistance += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Computes the average running speed across all running activities.
     * @return The average speed in km/h, rounded to one decimal place, or 0.0 if no activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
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
/*=== COMPILE LOG ===
2025-06-28 18:20:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
