import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

 enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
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
     * Adds a new running activity to the specified date if the input parameters are valid.
     * Validates that speed, distance, time (seconds), and calories are non-negative, and time is at least 3 seconds.
     * Creates a new DayRecord for the date if it does not exist. The repetitions for the exercise default to 1.
     * @param date The date in yyyy-MM-dd format
     * @param speed Running speed (must be >=0)
     * @param distance Distance covered (must be >=0)
     * @param time Time in seconds (must be >=3)
     * @param calories Calories burned (must be >=0)
     * @return true if the activity was added successfully, false if any input is invalid
     */
    public boolean addRunningActivity(String date, double speed, double distance, int time, double calories) {
        try {
            LocalDate parsedDate = LocalDate.parse(date);
            if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
                return false;
            }

            DayRecord dayRecord = findOrCreateDayRecord(parsedDate);
            Exercise exercise = new Exercise();
            exercise.setRepetitions(1);

            RunningActivity running = new RunningActivity();
            running.setSpeed(speed);
            running.setDistance(distance);
            running.setTime(time);
            running.setCalories(calories);
            running.setExercise(exercise);

            dayRecord.getRunnings().add(running);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Adds a planned diet to the specified date if no diet is already present for that date.
     * @param date The date in yyyy-MM-dd format
     * @param diet The diet to be added
     * @return true if the diet was added successfully, false if a diet already exists for the date
     */
    public boolean addDiet(String date, Diet diet) {
        try {
            LocalDate parsedDate = LocalDate.parse(date);
            DayRecord dayRecord = findOrCreateDayRecord(parsedDate);
            if (dayRecord.getPlannedDiet() != null) {
                return false;
            }
            dayRecord.setPlannedDiet(diet);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Calculates the total calories burned from all running activities, considering repetitions.
     * @return Total calories burned as a double
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity running : day.getRunnings()) {
                total += running.getCalories() * running.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises (including planned exercises and those from running activities).
     * @return Average repetitions rounded to one decimal place
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;

        for (DayRecord day : dayRecords) {
            for (Exercise exercise : day.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                totalExercises++;
            }
            for (RunningActivity running : day.getRunnings()) {
                totalRepetitions += running.getExercise().getRepetitions();
                totalExercises++;
            }
        }

        if (totalExercises == 0) {
            return 0.0;
        }

        return Math.round((totalRepetitions * 10.0) / totalExercises) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities, multiplying each distance by its repetitions.
     * @return Total distance as a double
     */
    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity running : day.getRunnings()) {
                total += running.getDistance() * running.getExercise().getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average running speed across all running activities, rounded to one decimal place.
     * @return Average speed as a double
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;

        for (DayRecord day : dayRecords) {
            for (RunningActivity running : day.getRunnings()) {
                totalSpeed += running.getSpeed();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return Math.round((totalSpeed / count) * 10) / 10.0;
    }

    private DayRecord findOrCreateDayRecord(LocalDate date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        DayRecord newDay = new DayRecord();
        newDay.setDate(date);
        dayRecords.add(newDay);
        return newDay;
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

class DayRecord {
    private LocalDate date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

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

class Diet {
    // Additional attributes can be added as needed
}

class Video {
    // Additional attributes can be added as needed
}
/*=== COMPILE LOG ===
2025-06-27 14:58:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
