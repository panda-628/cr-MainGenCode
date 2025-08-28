import java.util.*;

 class BeWellApp {

    public static void main(String[] args) {
        // Example usage
        BeWell app = new BeWell();
        app.setMode(Mode.NORMAL);

        Calendar calendar = Calendar.getInstance();
        calendar.set(2024, Calendar.FEBRUARY, 21);
        Date date = calendar.getTime();

        boolean added = app.addRunningActivity(date, 5.0, 3.0, 600, 300);
        System.out.println("Added running activity: " + added);

        double totalCalories = app.calculateTotalCalories();
        System.out.println("Total calories burned: " + totalCalories);
    }
}

class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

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
     * Adds a new running activity to the specified date.
     * @param date The date of the activity.
     * @param speed The running speed (≥ 0).
     * @param distance The distance covered (≥ 0).
     * @param time The duration in seconds (≥ 3).
     * @param calories The calories burned (≥ 0).
     * @return True if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findOrCreateDayRecord(date);
        RunningActivity activity = new RunningActivity(speed, distance, time, calories);
        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a planned diet to the specified date.
     * @param date The date of the diet.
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
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                total += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalRepetitions += activity.getExercise().getRepetitions();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((double) totalRepetitions / count * 10.0) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance, or 0.0 if no activities exist.
     */
    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                total += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average running speed across all activities.
     * @return The average speed rounded to one decimal place, or 0.0 if no activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity activity : dayRecord.getRunnings()) {
                totalSpeed += activity.getSpeed();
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
        DayRecord newDayRecord = new DayRecord(date);
        dayRecords.add(newDayRecord);
        return newDayRecord;
    }
}

enum Mode {
    NORMAL, LOW_DATA, OFFLINE
}

class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    public DayRecord(Date date) {
        this.date = date;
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
        this.exercise = new Exercise(1); // Default repetitions = 1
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

class Diet {
    // Attributes can be added later
}

class Video {
    // Attributes can be added later
}
/*=== COMPILE LOG ===
2025-07-02 15:45:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
