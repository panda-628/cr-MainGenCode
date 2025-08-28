/**
 * Represents an exercise activity.
 */
 class Exercise {
    private String name;
    private int calories;
    private int repetitions;

    /**
     * Constructs an Exercise object with default repetitions.
     * @param name The name of the exercise.
     * @param calories The calories burned per repetition.
     */
public Exercise() {
    }
    public Exercise(String name, int calories) {
        this(name, calories, 1);
    }

    /**
     * Constructs an Exercise object with specified repetitions.
     * @param name The name of the exercise.
     * @param calories The calories burned per repetition.
     * @param repetitions The number of repetitions.
     */
    public Exercise(String name, int calories, int repetitions) {
        this.name = name;
        this.calories = calories;
        this.repetitions = repetitions;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a running activity.
 */
 class RunningActivity {
    private double speed;
    private double distance;
    private long duration;
    private int caloriesBurned;

    /**
     * Constructs a RunningActivity object.
     * @param speed The speed of the running activity in km/h.
     * @param distance The distance of the running activity in km.
     * @param duration The duration of the running activity in seconds.
     * @param caloriesBurned The calories burned in the activity.
     * @throws IllegalArgumentException if any value is invalid.
     */
public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, long duration, int caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            throw new IllegalArgumentException("Invalid running activity parameters.");
        }
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
    }

    // Getters and Setters
    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }
}

/**
 * Represents a diet plan.
 */
 class DietPlan {
    private String name;
    private String description;

    /**
     * Constructs a DietPlan object.
     * @param name The name of the diet plan.
     * @param description The description of the diet plan.
     */
public DietPlan() {
    }
    public DietPlan(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Represents a calendar day with activities, diets, and videos.
 */
 class CalendarDay {
    private List<Exercise> exercises;
    private List<RunningActivity> runningActivities;
    private List<DietPlan> dietPlans;
    private List<String> videoThumbnails;

    /**
     * Constructs a CalendarDay object.
     */
    public CalendarDay() {
        this.exercises = new ArrayList<>();
        this.runningActivities = new ArrayList<>();
        this.dietPlans = new ArrayList<>();
        this.videoThumbnails = new ArrayList<>();
    }

    /**
     * Adds an exercise to the day.
     * @param exercise The exercise to add.
     */
    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
    }

    /**
     * Adds a running activity to the day.
     * @param activity The running activity to add.
     */
    public void addRunningActivity(RunningActivity activity) {
        runningActivities.add(activity);
    }

    /**
     * Adds a diet plan to the day.
     * @param dietPlan The diet plan to add.
     * @return true if the diet plan was added successfully, false otherwise.
     */
    public boolean addDietPlan(DietPlan dietPlan) {
        if (dietPlans.isEmpty()) {
            dietPlans.add(dietPlan);
            return true;
        }
        return false;
    }

    /**
     * Adds a video thumbnail to the day.
     * @param thumbnail The video thumbnail to add.
     */
    public void addVideoThumbnail(String thumbnail) {
        videoThumbnails.add(thumbnail);
    }

    // Getters and Setters
    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
    }

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }

    public List<DietPlan> getDietPlans() {
        return dietPlans;
    }

    public void setDietPlans(List<DietPlan> dietPlans) {
        this.dietPlans = dietPlans;
    }

    public List<String> getVideoThumbnails() {
        return videoThumbnails;
    }

    public void setVideoThumbnails(List<String> videoThumbnails) {
        this.videoThumbnails = videoThumbnails;
    }
}

/**
 * Represents the Bewell application.
 */
 class BewellApp {
    private Map<String, CalendarDay> days;

    /**
     * Constructs a BewellApp object.
     */
    public BewellApp() {
        this.days = new HashMap<>();
    }

    /**
     * Adds a running activity to a specified day.
     * @param date The date of the day in yyyy-MM-dd format.
     * @param activity The running activity to add.
     * @return true if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(String date, RunningActivity activity) {
        CalendarDay day = days.getOrDefault(date, new CalendarDay());
        day.addRunningActivity(activity);
        days.put(date, day);
        return true;
    }

    /**
     * Adds an exercise to a specified day.
     * @param date The date of the day in yyyy-MM-dd format.
     * @param exercise The exercise to add.
     */
    public void addExercise(String date, Exercise exercise) {
        CalendarDay day = days.getOrDefault(date, new CalendarDay());
        day.addExercise(exercise);
        days.put(date, day);
    }

    /**
     * Adds a diet plan to a specified day.
     * @param date The date of the day in yyyy-MM-dd format.
     * @param dietPlan The diet plan to add.
     * @return true if the diet plan was added successfully, false otherwise.
     */
    public boolean addDietPlan(String date, DietPlan dietPlan) {
        CalendarDay day = days.getOrDefault(date, new CalendarDay());
        return day.addDietPlan(dietPlan);
    }

    /**
     * Calculates the total calories burned.
     * @return The total calories burned.
     */
    public int calculateTotalCaloriesBurned() {
        int totalCalories = 0;
        for (CalendarDay day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalCalories += activity.getCaloriesBurned();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions.
     * @return The average number of repetitions, rounded to one decimal place.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;
        for (CalendarDay day : days.values()) {
            for (Exercise exercise : day.getExercises()) {
                totalRepetitions += exercise.getRepetitions();
                totalExercises++;
            }
        }
        return totalExercises > 0 ? Math.round(((double) totalRepetitions / totalExercises) * 10) / 10.0 : 0.0;
    }

    /**
     * Sums the distance covered.
     * @return The total distance covered, multiplied by repetitions.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (CalendarDay day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed.
     * @return The average running speed, rounded to one decimal place.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;
        for (CalendarDay day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities > 0 ? Math.round((totalSpeed / totalActivities) * 10) / 10.0 : 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:25:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:156: 错误: 找不到符号
    private List<Exercise> exercises;
            ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:157: 错误: 找不到符号
    private List<RunningActivity> runningActivities;
            ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:158: 错误: 找不到符号
    private List<DietPlan> dietPlans;
            ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:159: 错误: 找不到符号
    private List<String> videoThumbnails;
            ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:209: 错误: 找不到符号
    public List<Exercise> getExercises() {
           ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:213: 错误: 找不到符号
    public void setExercises(List<Exercise> exercises) {
                             ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:217: 错误: 找不到符号
    public List<RunningActivity> getRunningActivities() {
           ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:221: 错误: 找不到符号
    public void setRunningActivities(List<RunningActivity> runningActivities) {
                                     ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:225: 错误: 找不到符号
    public List<DietPlan> getDietPlans() {
           ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:229: 错误: 找不到符号
    public void setDietPlans(List<DietPlan> dietPlans) {
                             ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:233: 错误: 找不到符号
    public List<String> getVideoThumbnails() {
           ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:237: 错误: 找不到符号
    public void setVideoThumbnails(List<String> videoThumbnails) {
                                   ^
  符号:   类 List
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:246: 错误: 找不到符号
    private Map<String, CalendarDay> days;
            ^
  符号:   类 Map
  位置: 类 BewellApp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:165: 错误: 找不到符号
        this.exercises = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:166: 错误: 找不到符号
        this.runningActivities = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:167: 错误: 找不到符号
        this.dietPlans = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:168: 错误: 找不到符号
        this.videoThumbnails = new ArrayList<>();
                                   ^
  符号:   类 ArrayList
  位置: 类 CalendarDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:252: 错误: 找不到符号
        this.days = new HashMap<>();
                        ^
  符号:   类 HashMap
  位置: 类 BewellApp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:328: 错误: 找不到符号
                totalDistance += activity.getDistance() * activity.getRepetitions();
                                                                  ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 activity
19 个错误
=== END COMPILE LOG ===*/
