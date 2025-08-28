import java.util.ArrayList;
import java.util.List;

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
     * Adds a new running activity to the specified date after validating input parameters.
     * @param date The date in yyyy-MM-dd format
     * @param speed Running speed in units per second (must be ≥ 0)
     * @param distance Distance covered in units (must be ≥ 0)
     * @param time Duration in seconds (must be ≥ 3)
     * @param calories Calories burned (must be ≥ 0)
     * @return true if activity was successfully added, false for invalid inputs
     */
    public boolean addRunningActivity(String date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) return false;
        
        DayRecord targetDay = dayRecords.stream()
            .filter(d -> d.getDate().equals(date))
            .findFirst()
            .orElseGet(() -> {
                DayRecord newDay = new DayRecord();
                newDay.setDate(date);
                dayRecords.add(newDay);
                return newDay;
            });
        
        Exercise newExercise = new Exercise();
        newExercise.setRepetitions(1);
        
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(newExercise);
        
        targetDay.getRunnings().add(activity);
        return true;
    }

    /**
     * Adds a diet plan to a specific date if no existing diet exists
     * @param date The date in yyyy-MM-dd format
     * @param diet Diet plan to add
     * @return true if diet was added successfully, false if diet already exists
     */
    public boolean addDiet(String date, Diet diet) {
        DayRecord targetDay = dayRecords.stream()
            .filter(d -> d.getDate().equals(date))
            .findFirst()
            .orElseGet(() -> {
                DayRecord newDay = new DayRecord();
                newDay.setDate(date);
                dayRecords.add(newDay);
                return newDay;
            });
        
        if (targetDay.getPlannedDiet() != null) return false;
        targetDay.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates total calories burned across all running activities
     * @return Total calories burned accounting for exercise repetitions
     */
    public double calculateTotalCalories() {
        return dayRecords.stream()
            .flatMap(d -> d.getRunnings().stream())
            .mapToDouble(r -> r.getCalories() * r.getExercise().getRepetitions())
            .sum();
    }

    /**
     * Computes average repetitions across all exercises (both planned and running activities)
     * @return Average repetitions rounded to one decimal place
     */
    public double findAverageRepetitions() {
        long totalExercises = dayRecords.stream()
            .mapToLong(d -> 
                d.getPlannedExercises().size() + 
                d.getRunnings().stream().filter(r -> r.getExercise() != null).count()
            ).sum();
        
        if (totalExercises == 0) return 0.0;
        
        int totalReps = dayRecords.stream()
            .mapToInt(d -> 
                d.getPlannedExercises().stream().mapToInt(Exercise::getRepetitions).sum() +
                d.getRunnings().stream().mapToInt(r -> r.getExercise().getRepetitions()).sum()
            ).sum();
        
        return Math.round((totalReps * 10.0) / totalExercises) / 10.0;
    }

    /**
     * Calculates total distance covered across all running activities
     * @return Total distance accounting for exercise repetitions
     */
    public double calculateTotalDistance() {
        return dayRecords.stream()
            .flatMap(d -> d.getRunnings().stream())
            .mapToDouble(r -> r.getDistance() * r.getExercise().getRepetitions())
            .sum();
    }

    /**
     * Computes average running speed across all activities
     * @return Average speed rounded to one decimal place
     */
    public double findAverageRunningSpeed() {
        var speeds = dayRecords.stream()
            .flatMap(d -> d.getRunnings().stream())
            .mapToDouble(RunningActivity::getSpeed)
            .toArray();
        
        if (speeds.length == 0) return 0.0;
        return Math.round(10.0 * (Arrays.stream(speeds).sum() / speeds.length)) / 10.0;
    }
}

enum Mode { NORMAL, LOW_DATA, OFFLINE }

class DayRecord {
    private String date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public List<Exercise> getPlannedExercises() { return plannedExercises; }
    public void setPlannedExercises(List<Exercise> plannedExercises) { this.plannedExercises = plannedExercises; }
    public Diet getPlannedDiet() { return plannedDiet; }
    public void setPlannedDiet(Diet plannedDiet) { this.plannedDiet = plannedDiet; }
    public List<RunningActivity> getRunnings() { return runnings; }
    public void setRunnings(List<RunningActivity> runnings) { this.runnings = runnings; }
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
}

class Diet {}
class Video {}
/*=== COMPILE LOG ===
2025-06-27 14:58:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R9_BeWellApp_sample7\src\FJC.java:146: 错误: 找不到符号
        return Math.round(10.0 * (Arrays.stream(speeds).sum() / speeds.length)) / 10.0;
                                  ^
  符号:   变量 Arrays
  位置: 类 BeWell
1 个错误
=== END COMPILE LOG ===*/
