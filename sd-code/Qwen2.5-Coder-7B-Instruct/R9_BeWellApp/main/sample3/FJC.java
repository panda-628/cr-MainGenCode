import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a user of the Bewell app.
 */
 class User {
    private List<Exercise> exercises;
    private List<Diet> diets;

    public User() {
        this.exercises = new ArrayList<>();
        this.diets = new ArrayList<>();
    }

    /**
     * Adds an exercise to the user's list of exercises.
     * @param exercise The exercise to add.
     * @return true if the exercise was added successfully, false otherwise.
     */
    public boolean addExercise(Exercise exercise) {
        if (exercise.getCalories() < 0 || exercise.getDuration() < 3) {
            return false;
        }
        exercises.add(exercise);
        return true;
    }

    /**
     * Adds a diet to the user's list of diets.
     * @param diet The diet to add.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Diet diet) {
        if (diet.getCalories() < 0) {
            return false;
        }
        diets.add(diet);
        return true;
    }

    /**
     * Gets the list of exercises.
     * @return The list of exercises.
     */
    public List<Exercise> getExercises() {
        return exercises;
    }

    /**
     * Gets the list of diets.
     * @return The list of diets.
     */
    public List<Diet> getDiets() {
        return diets;
    }
}

/**
 * Represents an exercise with properties for name, calories, repetitions, and duration.
 */
 class Exercise {
    private String name;
    private double calories;
    private int repetitions;
    private int duration;

public Exercise() {
        this.repetitions = 1;
    }
    public Exercise(String name, double calories, int duration) {
        this.name = name;
        this.calories = calories;
        this.duration = duration;
        this.repetitions = 1;
    }

    /**
     * Gets the name of the exercise.
     * @return The name of the exercise.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the calories for the exercise.
     * @return The calories for the exercise.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Gets the duration of the exercise.
     * @return The duration of the exercise.
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Gets the repetitions of the exercise.
     * @return The repetitions of the exercise.
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Sets the repetitions of the exercise.
     * @param repetitions The repetitions of the exercise.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a diet with properties for name, calories, and date.
 */
 class Diet {
    private String name;
    private double calories;
    private Date date;

public Diet() {
    }
    public Diet(String name, double calories, Date date) {
        this.name = name;
        this.calories = calories;
        this.date = date;
    }

    /**
     * Gets the name of the diet.
     * @return The name of the diet.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the calories for the diet.
     * @return The calories for the diet.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Gets the date of the diet.
     * @return The date of the diet.
     */
    public Date getDate() {
        return date;
    }
}

/**
 * Represents a running activity with properties for date, speed, distance, duration, and calories burned.
 */
 class RunningActivity {
    private Date date;
    private double speed;
    private double distance;
    private int duration;
    private double caloriesBurned;

public RunningActivity() {
    }
    public RunningActivity(Date date, double speed, double distance, int duration, double caloriesBurned) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
    }

    /**
     * Gets the date of the running activity.
     * @return The date of the running activity.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Gets the speed of the running activity.
     * @return The speed of the running activity.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Gets the distance of the running activity.
     * @return The distance of the running activity.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Gets the duration of the running activity.
     * @return The duration of the running activity.
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Gets the calories burned during the running activity.
     * @return The calories burned during the running activity.
     */
    public double getCaloriesBurned() {
        return caloriesBurned;
    }
}

/**
 * Manages the calendar and provides methods to add activities and diets, and retrieve events for a specific day.
 */
 class CalendarManager {
    private Map<Date, List<Exercise>> exercisesByDate;
    private Map<Date, List<Diet>> dietsByDate;
    private Map<Date, List<RunningActivity>> runningActivitiesByDate;

    public CalendarManager() {
        this.exercisesByDate = new HashMap<>();
        this.dietsByDate = new HashMap<>();
        this.runningActivitiesByDate = new HashMap<>();
    }

    /**
     * Adds an exercise to the calendar for a specific date.
     * @param date The date of the exercise.
     * @param exercise The exercise to add.
     */
    public void addExercise(Date date, Exercise exercise) {
        exercisesByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(exercise);
    }

    /**
     * Adds a diet to the calendar for a specific date.
     * @param date The date of the diet.
     * @param diet The diet to add.
     */
    public void addDiet(Date date, Diet diet) {
        dietsByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(diet);
    }

    /**
     * Adds a running activity to the calendar for a specific date.
     * @param date The date of the running activity.
     * @param runningActivity The running activity to add.
     */
    public void addRunningActivity(Date date, RunningActivity runningActivity) {
        runningActivitiesByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(runningActivity);
    }

    /**
     * Retrieves all events for a specific date.
     * @param date The date to retrieve events for.
     * @return A list of events for the specified date.
     */
    public List<Object> getEventsForDate(Date date) {
        List<Object> events = new ArrayList<>();
        events.addAll(exercisesByDate.getOrDefault(date, new ArrayList<>()));
        events.addAll(dietsByDate.getOrDefault(date, new ArrayList<>()));
        events.addAll(runningActivitiesByDate.getOrDefault(date, new ArrayList<>()));
        return events;
    }

    /**
     * Calculates the total calories burned in the app.
     * @param user The user to calculate calories for.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned(User user) {
        return user.getExercises().stream()
                .mapToDouble(exercise -> exercise.getCalories() * exercise.getRepetitions())
                .sum();
    }

    /**
     * Computes the average number of repetitions across all exercises, rounded to one decimal place.
     * @param user The user to calculate the average repetitions for.
     * @return The average number of repetitions.
     */
    public double calculateAverageRepetitions(User user) {
        double totalRepetitions = user.getExercises().stream()
                .mapToDouble(Exercise::getRepetitions)
                .sum();
        return user.getExercises().isEmpty() ? 0.0 : Math.round(totalRepetitions / user.getExercises().size() * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities, multiplying each activity’s distance by its repetitions.
     * @param user The user to calculate the total distance for.
     * @return The total distance covered.
     */
    public double calculateTotalDistanceCovered(User user) {
        return user.getExercises().stream()
                .mapToDouble(exercise -> exercise.getDistance() * exercise.getRepetitions())
                .sum();
    }

    /**
     * Calculates the average running speed across all running activities, rounded to one decimal place.
     * @param user The user to calculate the average speed for.
     * @return The average running speed.
     */
    public double calculateAverageSpeed(User user) {
        double totalSpeed = user.getExercises().stream()
                .mapToDouble(Exercise::getSpeed)
                .sum();
        return user.getExercises().isEmpty() ? 0.0 : Math.round(totalSpeed / user.getExercises().size() * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:25:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:302: 错误: 找不到符号
                .mapToDouble(exercise -> exercise.getDistance() * exercise.getRepetitions())
                                                 ^
  符号:   方法 getDistance()
  位置: 类型为Exercise的变量 exercise
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:313: 错误: 方法引用无效
                .mapToDouble(Exercise::getSpeed)
                             ^
  找不到符号
    符号:   方法 getSpeed(T)
    位置: 类 Exercise
  其中, T是类型变量:
    T扩展已在接口 Stream中声明的Object
2 个错误
=== END COMPILE LOG ===*/
