import java.util.ArrayList;
import java.util.List;

enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

class Video {
    // Placeholder for video attributes (to be expanded based on future requirements)
}

class Diet {
    // Placeholder for diet attributes (to be expanded based on future requirements)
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

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

    /**
     * Adds a new running activity on the specified date. Validates input parameters and creates
     * associated exercise with default repetitions.
     * @param date Date in yyyy-MM-dd format
     * @param speed Running speed in units per second (must be ≥ 0)
     * @param distance Distance covered in units (must be ≥ 0)
     * @param time Duration in seconds (must be ≥ 3)
     * @param calories Calories burned (must be ≥ 0)
     * @return true if activity was successfully added, false otherwise
     */
    public boolean addRunningActivity(String date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);

        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(exercise);

        DayRecord day = findOrCreateDayRecord(date);
        day.getRunnings().add(activity);
        return true;
    }

    private DayRecord findOrCreateDayRecord(String date) {
        for (DayRecord day : dayRecords) {
            if (date.equals(day.getDate())) {
                return day;
            }
        }
        DayRecord newDay = new DayRecord();
        newDay.setDate(date);
        dayRecords.add(newDay);
        return newDay;
    }

    /**
     * Adds a planned diet to the specified date if none exists
     * @param date Date in yyyy-MM-dd format
     * @param diet Diet object to add
     * @return true if diet was added, false if date already has a diet
     */
    public boolean addDiet(String date, Diet diet) {
        DayRecord day = findOrCreateDayRecord(date);
        if (day.getPlannedDiet() != null) {
            return false;
        }
        day.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates total calories burned across all running activities
     * @return Sum of (calories * repetitions) for all activities
     */
    public double calculateTotalCalories() {
        return dayRecords.stream()
            .flatMap(day -> day.getRunnings().stream())
            .mapToDouble(activity -> activity.getCalories() * activity.getExercise().getRepetitions())
            .sum();
    }

    /**
     * Calculates average repetitions across all exercises (both planned and in activities)
     * @return Average rounded to one decimal place, 0.0 if no exercises exist
     */
    public double findAverageRepetitions() {
        int[] stats = dayRecords.stream()
            .mapToInt(day -> {
                int sum = day.getPlannedExercises().size() + day.getRunnings().size();
                int total = day.getPlannedExercises().stream().mapToInt(Exercise::getRepetitions).sum() +
                           day.getRunnings().stream().mapToInt(ra -> ra.getExercise().getRepetitions()).sum();
                return new int[]{total, sum};
            })
            .reduce(new int[]{0, 0}, (a, b) -> new int[]{a[0] + b[0], a[1] + b[1]});

        if (stats[1] == 0) return 0.0;
        double avg = stats[0] / (double) stats[1];
        return Math.round(avg * 10) / 10.0;
    }

    /**
     * Calculates total distance across all running activities
     * @return Sum of (distance * repetitions) for all activities
     */
    public double calculateTotalDistance() {
        return dayRecords.stream()
            .flatMap(day -> day.getRunnings().stream())
            .mapToDouble(activity -> activity.getDistance() * activity.getExercise().getRepetitions())
            .sum();
    }

    /**
     * Calculates average running speed across all activities
     * @return Average speed rounded to one decimal place, 0.0 if no activities exist
     */
    public double findAverageRunningSpeed() {
        double[] stats = dayRecords.stream()
            .flatMap(day -> day.getRunnings().stream())
            .mapToDouble(RunningActivity::getSpeed)
            .collect(() -> new double[2], 
                    (a, v) -> { a[0] += v; a[1]++; }, 
                    (a, b) -> { a[0] += b[0]; a[1] += b[1]; });

        if (stats[1] == 0) return 0.0;
        return Math.round((stats[0] / stats[1]) * 10) / 10.0;
    }

    // Standard getters and setters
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
}
/*=== COMPILE LOG ===
2025-06-27 14:58:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250627_122202_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R9_BeWellApp_sample3\src\FJC.java:200: 错误: 不兼容的类型: lambda 表达式中的返回类型错误
                return new int[]{total, sum};
                       ^
    int[]无法转换为int
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
1 个错误
=== END COMPILE LOG ===*/
