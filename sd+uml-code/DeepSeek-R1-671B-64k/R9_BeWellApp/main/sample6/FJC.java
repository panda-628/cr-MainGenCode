import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
     * Adds a new running activity on the specified date.
     * Validates input parameters: speed >= 0, distance >=0, time >=3 seconds, calories >=0.
     * If any parameter is invalid, returns false.
     * Creates a new Exercise with repetitions set to 1 and a new RunningActivity linked to this exercise.
     * @param dateStr The date in "yyyy-MM-dd" format
     * @param speed The speed of the running activity (must be >= 0)
     * @param distance The distance covered (must be >= 0)
     * @param time The duration in seconds (must be >= 3)
     * @param calories The calories burned (must be >= 0)
     * @return true if the activity was added successfully, false otherwise
     */
    public boolean addRunningActivity(String dateStr, double speed, double distance, int time, double calories) {
        LocalDate date;
        try {
            date = LocalDate.parse(dateStr);
        } catch (DateTimeParseException e) {
            return false;
        }

        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord day = findDayRecordByDate(date);
        if (day == null) {
            day = new DayRecord();
            day.setDate(date);
            dayRecords.add(day);
        }

        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);

        RunningActivity ra = new RunningActivity();
        ra.setSpeed(speed);
        ra.setDistance(distance);
        ra.setTime(time);
        ra.setCalories(calories);
        ra.setExercise(exercise);

        day.getRunnings().add(ra);
        day.getPlannedExercises().add(exercise);

        return true;
    }

    /**
     * Adds a planned diet to the specified date. Only one diet can be added per date.
     * @param dateStr The date in "yyyy-MM-dd" format
     * @param diet The diet to be added
     * @return true if the diet was added successfully, false if a diet already exists or date is invalid
     */
    public boolean addDiet(String dateStr, Diet diet) {
        LocalDate date;
        try {
            date = LocalDate.parse(dateStr);
        } catch (DateTimeParseException e) {
            return false;
        }

        DayRecord day = findDayRecordByDate(date);
        if (day != null) {
            if (day.getPlannedDiet() != null) {
                return false;
            }
            day.setPlannedDiet(diet);
        } else {
            day = new DayRecord();
            day.setDate(date);
            day.setPlannedDiet(diet);
            dayRecords.add(day);
        }
        return true;
    }

    /**
     * Calculates the total calories burned from all running activities.
     * Each activity's calories are multiplied by the repetitions of its associated Exercise.
     * @return The total calories burned as a double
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
     * Computes the average number of repetitions across all exercises.
     * @return The average rounded to one decimal place, or 0.0 if no exercises exist
     */
    public double findAverageRepetitions() {
        int totalReps = 0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (Exercise ex : day.getPlannedExercises()) {
                totalReps += ex.getRepetitions();
                count++;
            }
        }
        if (count == 0) return 0.0;
        return Math.round((totalReps / (double) count) * 10) / 10.0;
    }

    /**
     * Sums the total distance covered in all running activities, considering repetitions.
     * @return The total distance as a double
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
     * Calculates the average running speed across all running activities.
     * @return The average speed rounded to one decimal place, or 0.0 if no activities exist
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                totalSpeed += ra.getSpeed();
                count++;
            }
        }
        if (count == 0) return 0.0;
        return Math.round((totalSpeed / count) * 10) / 10.0;
    }

    private DayRecord findDayRecordByDate(LocalDate date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        return null;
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
    // Placeholder for future attributes
}

class Video {
    // Placeholder for future attributes
}
/*=== COMPILE LOG ===
2025-06-27 14:59:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
