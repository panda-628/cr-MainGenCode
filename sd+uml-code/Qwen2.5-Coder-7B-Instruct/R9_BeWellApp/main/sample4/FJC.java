import java.util.ArrayList;
import java.util.Date;
import java.util.List;

enum Mode {
    NORMAL, LOW_DATA, OFFLINE
}

class BeWell {
    private Mode mode = Mode.NORMAL;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

    /**
     * Get the current mode of the application.
     * @return The mode of the application.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Set the mode of the application.
     * @param mode The mode to set.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Get the list of day records.
     * @return The list of day records.
     */
    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    /**
     * Set the list of day records.
     * @param dayRecords The list of day records to set.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Get the list of stored videos.
     * @return The list of stored videos.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Set the list of stored videos.
     * @param videos The list of stored videos to set.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Add a running activity to a specific date.
     * @param date The date of the activity.
     * @param speed The speed of the running.
     * @param distance The distance covered.
     * @param time The time taken in seconds.
     * @param calories The calories burned.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        DayRecord dayRecord = dayRecords.stream()
                .filter(r -> r.getDate().equals(date))
                .findFirst()
                .orElseGet(() -> {
                    DayRecord newRecord = new DayRecord();
                    newRecord.setDate(date);
                    dayRecords.add(newRecord);
                    return newRecord;
                });
        dayRecord.getRunnings().add(activity);
        return true;
    }

    /**
     * Add a planned diet to a specific date.
     * @param date The date of the diet.
     * @param diet The planned diet.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = dayRecords.stream()
                .filter(r -> r.getDate().equals(date))
                .findFirst()
                .orElseGet(() -> {
                    DayRecord newRecord = new DayRecord();
                    newRecord.setDate(date);
                    dayRecords.add(newRecord);
                    return newRecord;
                });
        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculate the total calories burned from all running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        return dayRecords.stream()
                .flatMap(r -> r.getRunnings().stream())
                .mapToDouble(r -> r.getCalories())
                .sum();
    }

    /**
     * Find the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        List<Exercise> exercises = dayRecords.stream()
                .flatMap(r -> r.getPlannedExercises().stream())
                .collect(Collectors.toList());
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double totalRepetitions = exercises.stream()
                .mapToDouble(Exercise::getRepetitions)
                .sum();
        return Math.round((totalRepetitions / exercises.size()) * 10.0) / 10.0;
    }

    /**
     * Calculate the total distance covered across all running activities.
     * @return The total distance covered.
     */
    public double calculateTotalDistance() {
        return dayRecords.stream()
                .flatMap(r -> r.getRunnings().stream())
                .mapToDouble(RunningActivity::getDistance)
                .sum();
    }

    /**
     * Find the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        List<RunningActivity> activities = dayRecords.stream()
                .flatMap(r -> r.getRunnings().stream())
                .collect(Collectors.toList());
        if (activities.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = activities.stream()
                .mapToDouble(RunningActivity::getSpeed)
                .sum();
        return Math.round((totalSpeed / activities.size()) * 10.0) / 10.0;
    }
}

class Exercise {
    private int repetitions = 1;

    /**
     * Set the number of repetitions.
     * @param repetitions The number of repetitions to set.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    /**
     * Get the number of repetitions.
     * @return The number of repetitions.
     */
    public int getRepetitions() {
        return repetitions;
    }
}

class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    /**
     * Set the speed of the running.
     * @param speed The speed to set.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Get the speed of the running.
     * @return The speed.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Set the calories burned.
     * @param calories The calories to set.
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Get the calories burned.
     * @return The calories.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Set the time taken in seconds.
     * @param time The time to set.
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * Get the time taken in seconds.
     * @return The time.
     */
    public int getTime() {
        return time;
    }

    /**
     * Set the distance covered.
     * @param distance The distance to set.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }

    /**
     * Get the distance covered.
     * @return The distance.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Set the exercise.
     * @param exercise The exercise to set.
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    /**
     * Get the exercise.
     * @return The exercise.
     */
    public Exercise getExercise() {
        return exercise;
    }
}

class Diet {
    // Attributes can be added if necessary based on future requirements
}

class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    /**
     * Set the date of the day record.
     * @param date The date to set.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Get the date of the day record.
     * @return The date.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Set the planned exercises.
     * @param plannedExercises The planned exercises to set.
     */
    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    /**
     * Get the planned exercises.
     * @return The planned exercises.
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    /**
     * Set the planned diet.
     * @param plannedDiet The planned diet to set.
     */
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    /**
     * Get the planned diet.
     * @return The planned diet.
     */
    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    /**
     * Set the running activities.
     * @param runnings The running activities to set.
     */
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }

    /**
     * Get the running activities.
     * @return The running activities.
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }
}

class Video {
    // Attributes can be added if necessary based on future requirements
}
/*=== COMPILE LOG ===
2025-06-28 22:17:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample4\src\FJC.java:134: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample4\src\FJC.java:162: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 BeWell
2 个错误
=== END COMPILE LOG ===*/
