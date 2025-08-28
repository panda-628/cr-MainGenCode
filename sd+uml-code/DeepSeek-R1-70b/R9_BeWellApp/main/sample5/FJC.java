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
    }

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
    // Placeholder class; attributes can be added later
}

class Video {
    // Placeholder class; attributes can be added later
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
     * Adds a new running activity for a specified date.
     * @param date The date of the activity
     * @param speed The running speed in km/h
     * @param distance The distance covered in km
     * @param time The duration in seconds
     * @param calories The calories burned
     * @return True if the activity was added successfully, false otherwise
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

        Exercise exercise = new Exercise(1);
        RunningActivity activity = new RunningActivity(speed, distance, time, calories, exercise);
        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a planned diet for a specific date.
     * @param date The date for the diet
     * @param diet The diet plan to add
     * @return True if the diet was added successfully, false if a diet already exists for this date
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
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                totalCalories += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions, rounded to one decimal place
     */
    public double findAverageRepetitions() {
        List<Exercise> allExercises = new ArrayList<>();
        for (DayRecord day : dayRecords) {
            allExercises.addAll(day.getPlannedExercises());
            for (RunningActivity activity : day.getRunnings()) {
                allExercises.add(activity.getExercise());
            }
        }
        if (allExercises.isEmpty()) {
            return 0.0;
        }
        double totalRepetitions = 0.0;
        for (Exercise exercise : allExercises) {
            totalRepetitions += exercise.getRepetitions();
        }
        double average = totalRepetitions / allExercises.size();
        return Math.round(average * 10) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities, considering repetitions.
     * @return The total distance in kilometers
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                totalDistance += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Computes the average running speed across all running activities.
     * @return The average speed in km/h, rounded to one decimal place
     */
    public double findAverageRunningSpeed() {
        List<RunningActivity> allActivities = new ArrayList<>();
        for (DayRecord day : dayRecords) {
            allActivities.addAll(day.getRunnings());
        }
        if (allActivities.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        for (RunningActivity activity : allActivities) {
            totalSpeed += activity.getSpeed();
        }
        double average = totalSpeed / allActivities.size();
        return Math.round(average * 10) / 10.0;
    }

    private DayRecord findDayRecord(Date date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:24:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
