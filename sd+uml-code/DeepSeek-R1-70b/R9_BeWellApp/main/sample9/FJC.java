import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Enum for application modes
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

class Exercise {
    private int repetitions;

    public Exercise() {}

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

class Diet {
    // Placeholder for future attributes
}

class Video {
    // Placeholder for future attributes
}

class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    public RunningActivity() {}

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

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    public BeWell() {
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
     * Adds a new running activity on the specified date.
     * @param date The date when the activity occurred.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param time The duration in seconds.
     * @param calories The total calories burned.
     * @return True if the activity was successfully added, false if any input was invalid.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        // Validate input parameters
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        // Find the existing DayRecord or create a new one
        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            this.dayRecords.add(dayRecord);
        }

        // Create a new Exercise with default repetitions = 1
        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);

        // Create and configure the RunningActivity
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(exercise);

        // Add the activity to the day's running activities
        dayRecord.getRunnings().add(activity);

        return true;
    }

    /**
     * Adds a planned diet for the specified date.
     * @param date The date for which the diet is planned.
     * @param diet The diet plan to add.
     * @return True if the diet was successfully added, false if a diet already exists for this date.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            this.dayRecords.add(dayRecord);
        }

        // Check if a diet is already planned for this day
        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }

        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0.0 if no activities are recorded.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord day : this.dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                totalCalories += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions, rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        int count = 0;
        double totalRepetitions = 0.0;

        for (DayRecord day : this.dayRecords) {
            // Add planned exercises
            for (Exercise exercise : day.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                count++;
            }
            // Add exercises from running activities
            for (RunningActivity activity : day.getRunnings()) {
                Exercise exercise = activity.getExercise();
                totalRepetitions += exercise.getRepetitions();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        double average = totalRepetitions / count;
        return Math.round(average * 10.0) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance in kilometers, or 0.0 if no activities are recorded.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord day : this.dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                totalDistance += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Computes the average running speed across all running activities.
     * @return The average speed in km/h, rounded to one decimal place, or 0.0 if no activities are recorded.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;

        for (DayRecord day : this.dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        double average = totalSpeed / count;
        return Math.round(average * 10.0) / 10.0;
    }

    // Helper method to find a DayRecord by date
    private DayRecord findDayRecord(Date date) {
        for (DayRecord day : this.dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:23:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
