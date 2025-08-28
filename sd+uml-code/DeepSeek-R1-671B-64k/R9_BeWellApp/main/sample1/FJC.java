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
        if (dayRecords == null) {
            this.dayRecords = new ArrayList<>();
            return;
        }

        for (DayRecord dr : this.dayRecords) {
            dr.setBeWell(null);
        }
        this.dayRecords = new ArrayList<>(dayRecords);
        for (DayRecord dr : this.dayRecords) {
            dr.setBeWell(this);
        }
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
     * Adds a new running activity on the specified date if valid.
     * @param date Date in "yyyy-MM-dd" format
     * @param speed Non-negative speed
     * @param distance Non-negative distance
     * @param time Duration in seconds (≥3)
     * @param calories Non-negative calories
     * @return true if added successfully
     */
    public boolean addRunningActivity(String date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) return false;

        LocalDate localDate;
        try {
            localDate = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeParseException e) {
            return false;
        }

        DayRecord dayRecord = findOrCreateDayRecord(localDate);

        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);

        RunningActivity ra = new RunningActivity();
        ra.setSpeed(speed);
        ra.setDistance(distance);
        ra.setTime(time);
        ra.setCalories(calories);
        ra.setExercise(exercise);
        ra.setDayRecord(dayRecord);

        dayRecord.getRunnings().add(ra);
        return true;
    }

    /**
     * Adds a diet to a date if none exists.
     * @param date Date in "yyyy-MM-dd" format
     * @param diet Diet to add
     * @return true if added
     */
    public boolean addDiet(String date, Diet diet) {
        if (diet == null) return false;

        LocalDate localDate;
        try {
            localDate = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeParseException e) {
            return false;
        }

        DayRecord dr = findOrCreateDayRecord(localDate);
        if (dr.getPlannedDiet() != null) return false;

        dr.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates total calories burned from all running activities.
     * @return Total calories
     */
    public double calculateTotalCalories() {
        return dayRecords.stream()
            .flatMap(dr -> dr.getRunnings().stream())
            .mapToDouble(ra -> ra.getCalories() * ra.getExercise().getRepetitions())
            .sum();
    }

    /**
     * Averages repetitions across all exercises.
     * @return Average rounded to one decimal
     */
    public double findAverageRepetitions() {
        List<Exercise> exercises = new ArrayList<>();
        dayRecords.forEach(dr -> {
            exercises.addAll(dr.getPlannedExercises());
            dr.getRunnings().forEach(ra -> exercises.add(ra.getExercise()));
        });
        if (exercises.isEmpty()) return 0.0;
        double avg = exercises.stream().mapToInt(Exercise::getRepetitions).average().orElse(0.0);
        return Math.round(avg * 10) / 10.0;
    }

    /**
     * Sums total distance from running activities.
     * @return Total distance
     */
    public double calculateTotalDistance() {
        return dayRecords.stream()
            .flatMap(dr -> dr.getRunnings().stream())
            .mapToDouble(ra -> ra.getDistance() * ra.getExercise().getRepetitions())
            .sum();
    }

    /**
     * Averages running speed across all activities.
     * @return Average rounded to one decimal
     */
    public double findAverageRunningSpeed() {
        List<RunningActivity> ras = dayRecords.stream()
            .flatMap(dr -> dr.getRunnings().stream())
            .toList();
        if (ras.isEmpty()) return 0.0;
        double avg = ras.stream().mapToDouble(RunningActivity::getSpeed).average().orElse(0.0);
        return Math.round(avg * 10) / 10.0;
    }

    private DayRecord findOrCreateDayRecord(LocalDate date) {
        for (DayRecord dr : dayRecords) {
            if (dr.getDate().equals(date)) return dr;
        }
        DayRecord newDr = new DayRecord();
        newDr.setDate(date);
        newDr.setBeWell(this);
        dayRecords.add(newDr);
        return newDr;
    }
}

class DayRecord {
    private LocalDate date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();
    private BeWell beWell;

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public List<Exercise> getPlannedExercises() { return plannedExercises; }
    public void setPlannedExercises(List<Exercise> plannedExercises) { this.plannedExercises = plannedExercises; }

    public Diet getPlannedDiet() { return plannedDiet; }
    public void setPlannedDiet(Diet plannedDiet) { this.plannedDiet = plannedDiet; }

    public List<RunningActivity> getRunnings() { return runnings; }
    public void setRunnings(List<RunningActivity> runnings) {
        if (runnings == null) {
            this.runnings = new ArrayList<>();
            return;
        }
        for (RunningActivity ra : this.runnings) {
            ra.setDayRecord(null);
        }
        this.runnings = new ArrayList<>(runnings);
        this.runnings.forEach(ra -> ra.setDayRecord(this));
    }

    public BeWell getBeWell() { return beWell; }
    public void setBeWell(BeWell beWell) { this.beWell = beWell; }
}

class Exercise {
    private int repetitions;

    public int getRepetitions() { return repetitions; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }
}

class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;
    private DayRecord dayRecord;

    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }

    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }

    public int getTime() { return time; }
    public void setTime(int time) { this.time = time; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public Exercise getExercise() { return exercise; }
    public void setExercise(Exercise exercise) { this.exercise = exercise; }

    public DayRecord getDayRecord() { return dayRecord; }
    public void setDayRecord(DayRecord dayRecord) {
        if (this.dayRecord != null) this.dayRecord.getRunnings().remove(this);
        this.dayRecord = dayRecord;
        if (dayRecord != null && !dayRecord.getRunnings().contains(this)) dayRecord.getRunnings().add(this);
    }
}

class Diet {}
class Video {}
/*=== COMPILE LOG ===
2025-06-27 15:04:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
