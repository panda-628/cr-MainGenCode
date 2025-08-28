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
        if (this.dayRecords != null) {
            for (DayRecord day : this.dayRecords) {
                day.setBeWell(null);
            }
        }
        this.dayRecords = dayRecords;
        if (dayRecords != null) {
            for (DayRecord day : dayRecords) {
                day.setBeWell(this);
            }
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
     * Adds a new running activity to the specified date.
     * @param date The date in yyyy-MM-dd format.
     * @param speed Running speed (>=0).
     * @param distance Distance covered (>=0).
     * @param time Time taken in seconds (>=3).
     * @param calories Calories burned (>=0).
     * @return true if valid and added, false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) return false;

        DayRecord day = findOrCreateDayRecord(date);
        RunningActivity ra = new RunningActivity();
        ra.setSpeed(speed);
        ra.setDistance(distance);
        ra.setTime(time);
        ra.setCalories(calories);

        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);
        ra.setExercise(exercise);
        exercise.setRunningActivity(ra);

        day.addRunning(ra);
        return true;
    }

    /**
     * Adds a diet to the specified date if none exists.
     * @param date The date in yyyy-MM-dd format.
     * @param diet The diet to add.
     * @return true if added, false if already exists.
     */
    public boolean addDiet(String date, Diet diet) {
        DayRecord day = findOrCreateDayRecord(date);
        if (day.getPlannedDiet() != null) return false;
        day.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates total calories from all running activities.
     * @return Total calories or 0 if no activities.
     */
    public double calculateTotalCalories() {
        double total = 0;
        boolean hasRunning = false;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                total += ra.getCalories() * ra.getExercise().getRepetitions();
                hasRunning = true;
            }
        }
        return hasRunning ? total : 0.0;
    }

    /**
     * Computes average repetitions across all exercises.
     * @return Average rounded to one decimal, or 0.0.
     */
    public double findAverageRepetitions() {
        int total = 0, count = 0;
        for (DayRecord day : dayRecords) {
            for (Exercise e : day.getPlannedExercises()) {
                total += e.getRepetitions();
                count++;
            }
            for (RunningActivity ra : day.getRunnings()) {
                total += ra.getExercise().getRepetitions();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((total * 10.0) / count) / 10.0;
    }

    /**
     * Sums total distance multiplied by repetitions.
     * @return Total distance or 0.0 if none.
     */
    public double calculateTotalDistance() {
        double total = 0;
        boolean hasRunning = false;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                total += ra.getDistance() * ra.getExercise().getRepetitions();
                hasRunning = true;
            }
        }
        return hasRunning ? total : 0.0;
    }

    /**
     * Computes average running speed across all activities.
     * @return Average speed rounded to one decimal, or 0.0.
     */
    public double findAverageRunningSpeed() {
        double sum = 0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity ra : day.getRunnings()) {
                sum += ra.getSpeed();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((sum / count) * 10) / 10.0;
    }

    private DayRecord findOrCreateDayRecord(String date) {
        DayRecord day = dayRecords.stream()
            .filter(d -> date.equals(d.getDate()))
            .findFirst()
            .orElseGet(() -> {
                DayRecord newDay = new DayRecord();
                newDay.setDate(date);
                newDay.setBeWell(this);
                dayRecords.add(newDay);
                return newDay;
            });
        return day;
    }
}

class DayRecord {
    private String date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();
    private BeWell beWell;

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public List<Exercise> getPlannedExercises() { return plannedExercises; }
    public void setPlannedExercises(List<Exercise> exercises) {
        plannedExercises.forEach(e -> e.setDayRecord(null));
        plannedExercises.clear();
        exercises.forEach(this::addPlannedExercise);
    }
    public void addPlannedExercise(Exercise e) {
        plannedExercises.add(e);
        e.setDayRecord(this);
    }

    public Diet getPlannedDiet() { return plannedDiet; }
    public void setPlannedDiet(Diet diet) {
        if (plannedDiet != null) plannedDiet.setDayRecord(null);
        plannedDiet = diet;
        if (diet != null) diet.setDayRecord(this);
    }

    public List<RunningActivity> getRunnings() { return runnings; }
    public void setRunnings(List<RunningActivity> activities) {
        runnings.forEach(ra -> ra.setDayRecord(null));
        runnings.clear();
        activities.forEach(this::addRunning);
    }
    public void addRunning(RunningActivity ra) {
        runnings.add(ra);
        ra.setDayRecord(this);
    }

    public BeWell getBeWell() { return beWell; }
    public void setBeWell(BeWell beWell) { this.beWell = beWell; }
}

class Exercise {
    private int repetitions;
    private DayRecord dayRecord;
    private RunningActivity runningActivity;

    public int getRepetitions() { return repetitions; }
    public void setRepetitions(int reps) { repetitions = reps; }

    public DayRecord getDayRecord() { return dayRecord; }
    public void setDayRecord(DayRecord day) { dayRecord = day; }

    public RunningActivity getRunningActivity() { return runningActivity; }
    public void setRunningActivity(RunningActivity ra) { runningActivity = ra; }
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
    public void setExercise(Exercise e) {
        if (exercise != null) exercise.setRunningActivity(null);
        exercise = e;
        if (e != null) e.setRunningActivity(this);
    }

    public DayRecord getDayRecord() { return dayRecord; }
    public void setDayRecord(DayRecord day) { dayRecord = day; }
}

class Diet {
    private DayRecord dayRecord;

    public DayRecord getDayRecord() { return dayRecord; }
    public void setDayRecord(DayRecord day) { dayRecord = day; }
}

class Video {
    // Placeholder for future attributes
}
/*=== COMPILE LOG ===
2025-06-27 15:04:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
