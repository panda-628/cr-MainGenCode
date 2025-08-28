import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enumerates the different modes the application can operate in.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

class Video {
    // Placeholder class for Video; attributes can be added as needed.
}

class Diet {
    // Placeholder class for Diet; attributes can be added as needed.
}

class Exercise {
    private int repetitions;

    public Exercise() {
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

    public RunningActivity() {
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
    private List<DayRecord> dayRecords;
    private List<Video> videos;
    private Mode mode;

    public BeWell() {
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
        this.mode = Mode.NORMAL;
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
     * Adds a new running activity for the specified date.
     * @param date The date of the activity.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param time The duration in seconds.
     * @param calories The calories burned.
     * @return true if the activity was added successfully, false otherwise.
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

        RunningActivity runningActivity = new RunningActivity();
        runningActivity.setSpeed(speed);
        runningActivity.setDistance(distance);
        runningActivity.setTime(time);
        runningActivity.setCalories(calories);
        runningActivity.setExercise(exercise);

        dayRecord.getRunnings().add(runningActivity);
        return true;
    }

    /**
     * Adds a planned diet for the specified date.
     * @param date The date for which to add the diet.
     * @param diet The diet to add.
     * @return true if the diet was added successfully, false if a diet already exists for this date.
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
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                total += runningActivity.getCalories() * runningActivity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions, rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        List<Exercise> allExercises = new ArrayList<>();
        for (DayRecord dayRecord : dayRecords) {
            allExercises.addAll(dayRecord.getPlannedExercises());
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                allExercises.add(runningActivity.getExercise());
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
     * @return The total distance covered.
     */
    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                total += runningActivity.getDistance() * runningActivity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average running speed across all running activities.
     * @return The average speed, rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        List<RunningActivity> allRunnings = new ArrayList<>();
        for (DayRecord dayRecord : dayRecords) {
            allRunnings.addAll(dayRecord.getRunnings());
        }

        if (allRunnings.isEmpty()) {
            return 0.0;
        }

        double totalSpeed = 0.0;
        for (RunningActivity runningActivity : allRunnings) {
            totalSpeed += runningActivity.getSpeed();
        }

        double average = totalSpeed / allRunnings.size();
        return Math.round(average * 10) / 10.0;
    }

    private DayRecord findDayRecord(Date date) {
        for (DayRecord dayRecord : dayRecords) {
            if (dayRecord.getDate().equals(date)) {
                return dayRecord;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:21:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
