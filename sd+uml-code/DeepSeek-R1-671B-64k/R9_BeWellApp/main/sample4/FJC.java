import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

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
     * Adds a new running activity on the specified date if all input values are valid. Valid inputs require speed ≥ 0, distance ≥ 0, duration ≥ 3 seconds, and calories burned ≥ 0. The repetitions for the associated exercise default to 1.
     * @param dateStr The date of the activity in "yyyy-MM-dd" format.
     * @param speed The speed of the running activity (must be ≥ 0).
     * @param distance The distance covered in the activity (must be ≥ 0).
     * @param time The duration of the activity in seconds (must be ≥ 3).
     * @param calories The calories burned during the activity (must be ≥ 0).
     * @return true if the activity was successfully added, false otherwise.
     */
    public boolean addRunningActivity(String dateStr, double speed, double distance, int time, double calories) {
        try {
            // Validate date format
            java.time.LocalDate.parse(dateStr);
        } catch (DateTimeParseException e) {
            return false;
        }

        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findOrCreateDayRecord(dateStr);
        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);

        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(exercise);

        dayRecord.getRunnings().add(activity);
        dayRecord.getPlannedExercises().add(exercise);
        return true;
    }

    /**
     * Adds a planned diet to the specified date. Only one diet can be added per date.
     * @param dateStr The date in "yyyy-MM-dd" format.
     * @param diet The diet to be added.
     * @return true if the diet was added successfully, false if a diet already exists for the date or the date is invalid.
     */
    public boolean addDiet(String dateStr, Diet diet) {
        try {
            java.time.LocalDate.parse(dateStr);
        } catch (DateTimeParseException e) {
            return false;
        }

        DayRecord dayRecord = findOrCreateDayRecord(dateStr);
        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }

        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities. Each activity's calories are multiplied by its exercise repetitions.
     * @return The total calories burned as a double. Returns 0.0 if there are no running activities.
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                total += ra.getCalories() * ra.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises. The average is rounded to one decimal place.
     * @return The average repetitions as a double. Returns 0.0 if there are no exercises.
     */
    public double findAverageRepetitions() {
        int total = 0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (Exercise ex : day.getPlannedExercises()) {
                total += ex.getRepetitions();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((total * 10.0) / count) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities, with each activity's distance multiplied by its repetitions.
     * @return The total distance as a double. Returns 0.0 if there are no running activities.
     */
    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                total += ra.getDistance() * ra.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Calculates the average running speed across all running activities. The average is rounded to one decimal place.
     * @return The average speed as a double. Returns 0.0 if there are no running activities.
     */
    public double findAverageRunningSpeed() {
        double total = 0.0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                total += ra.getSpeed();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((total / count) * 10) / 10.0;
    }

    private DayRecord findOrCreateDayRecord(String dateStr) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(dateStr)) {
                return day;
            }
        }
        DayRecord newDay = new DayRecord();
        newDay.setDate(dateStr);
        dayRecords.add(newDay);
        return newDay;
    }
}

class DayRecord {
    private String date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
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

class Diet {}

class Video {}

enum Mode {
    NORMAL, LOW_DATA, OFFLINE
}
/*=== COMPILE LOG ===
2025-06-27 15:00:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
