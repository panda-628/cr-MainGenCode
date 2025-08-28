import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class Activity {
    private String date;
    private double speed;
    private double distance;
    private int repetitions;
    private double calories;

public Activity() {
    }
    public Activity(String date, double speed, double distance, int repetitions, double calories) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.repetitions = repetitions;
        this.calories = calories;
    }

    @Override
    public String getDate() {
        return date;
    }

    @Override
    public double getSpeed() {
        return speed;
    }

    @Override
    public double getDistance() {
        return distance;
    }

    @Override
    public int getRepetitions() {
        return repetitions;
    }

    @Override
    public double getCalories() {
        return calories;
    }
}

 class Diet {
    private String date;
    private double calories;

public Diet() {
    }
    public Diet(String date, double calories) {
        this.date = date;
        this.calories = calories;
    }

    @Override
    public String getDate() {
        return date;
    }

    @Override
    public double getCalories() {
        return calories;
    }
}

 class App {
    private List<Activity> activities = new ArrayList<>();
    private Map<String, Diet> diets = new HashMap<>();

    /**
     * Adds a new running activity on the specified date.
     * 
     * @param date The date of the activity
     * @param speed The running speed
     * @param distance The distance covered
     * @param repetitions The number of repetitions (>=1)
     * @param calories The calories burned
     * @return true if the activity was added successfully, false otherwise
     * @throws IllegalArgumentException if any parameter is invalid
     */
public App() {
    }
    public boolean addActivity(String date, double speed, double distance, int repetitions, double calories) throws IllegalArgumentException {
        if (speed < 0 || distance < 0 || repetitions < 1 || calories < 0) {
            throw new IllegalArgumentException("Invalid input parameters");
        }
        Activity activity = new Activity(date, speed, distance, repetitions, calories);
        activities.add(activity);
        return true;
    }

    /**
     * Adds a new diet on the specified date.
     * 
     * @param date The date of the diet
     * @param calories The calories consumed
     * @return true if the diet was added successfully, false otherwise
     * @throws IllegalArgumentException if calories is negative
     */
    public boolean addDiet(String date, double calories) throws IllegalArgumentException {
        if (calories < 0) {
            throw new IllegalArgumentException("Calories cannot be negative");
        }
        Diet diet = new Diet(date, calories);
        if (diets.containsKey(date)) {
            return false;
        }
        diets.put(date, diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all activities.
     * 
     * @return The total calories burned
     */
    public double getTotalCalories() {
        double total = 0;
        for (Activity activity : activities) {
            total += activity.getCalories() * activity.getRepetitions();
        }
        return total;
    }

    /**
     * Calculates the average number of repetitions across all activities.
     * 
     * @return The average repetitions rounded to one decimal place
     */
    public double getAverageRepetitions() {
        if (activities.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Activity activity : activities) {
            sum += activity.getRepetitions();
        }
        return Math.round(sum * 10) / 10.0;
    }

    /**
     * Calculates the total distance covered across all activities.
     * 
     * @return The total distance covered
     */
    public double getTotalDistance() {
        double total = 0;
        for (Activity activity : activities) {
            total += activity.getDistance() * activity.getRepetitions();
        }
        return total;
    }

    /**
     * Calculates the average speed across all activities.
     * 
     * @return The average speed rounded to one decimal place
     */
    public double getAverageSpeed() {
        if (activities.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Activity activity : activities) {
            sum += activity.getSpeed();
        }
        return Math.round(sum * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:08:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:21: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:26: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:31: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:36: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:41: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:56: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:61: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
7 个错误
=== END COMPILE LOG ===*/
