import java.util.ArrayList;
import java.util.List;

 class User {
    private String name;
    private int weight;
    private int height;
    private String email;

public User() {
    }
    public User(String name, int weight, int height, String email) {
        this.name = name;
        this.weight = weight;
        this.height = height;
        this.email = email;
    }

    public void addRunningExercise(String date, double speed, double distance, int duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            throw new IllegalArgumentException("Invalid exercise parameters");
        }
        double repetitions = 1;
        addExercise(date, speed * repetitions, distance * repetitions, duration, calories * repetitions);
    }

    public void addDiet(String date, double portions, double calories, int time) {
        if (portions < 0 || calories < 0 || time < 0) {
            throw new IllegalArgumentException("Invalid diet parameters");
        }
        addDiet(date, portions, calories, time, 1);
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public List<Diet> getDiet() {
        return diets;
    }

    public void printRunningActivities() {
        for (Exercise exercise : exercises) {
            System.out.println("Date: " + exercise.getDate() + 
                           "\tCalories: " + exercise.getCalories() + 
                           "\tDuration: " + exercise.getDuration() + 
                           "\tRepetitions: " + exercise.getRepetitions());
        }
    }

    public void printDietActivities() {
        for (Diet diet : diets) {
            System.out.println("Date: " + diet.getDate() + 
                           "\tPortions: " + diet.getPortions() + 
                           "\tCalories: " + diet.getCalories() + 
                           "\tTime: " + diet.getTime());
        }
    }

    @throws IllegalArgumentException
    public double totalCaloriesBurned() {
        double total = 0;
        for (Exercise exercise : exercises) {
            total += exercise.getCalories() * exercise.getRepetitions();
        }
        return total;
    }

    @throws IllegalArgumentException
    public double averageRepetitions() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (Exercise exercise : exercises) {
            sum += exercise.getRepetitions();
        }
        return Math.round((double) sum / exercises.size() * 10) / 10;
    }

    @throws IllegalArgumentException
    public double sumDistance() {
        double total = 0;
        for (Exercise exercise : exercises) {
            total += exercise.getDistance() * exercise.getRepetitions();
        }
        return total;
    }

    @throws IllegalArgumentException
    public double averageSpeed() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0;
        for (Exercise exercise : exercises) {
            totalSpeed += exercise.getSpeed() * exercise.getRepetitions();
        }
        int sumReps = 0;
        for (Exercise exercise : exercises) {
            sumReps += exercise.getRepetitions();
        }
        return sumReps != 0 ? Math.round((totalSpeed / sumReps) * 10) / 10 : 0.0;
    }
}

 class Exercise {
    private String date;
    private double calories;
    private int repetitions;
    private double duration;

public Exercise() {
    }
    public Exercise(String date, double calories, int repetitions, double duration) {
        this.date = date;
        this.calories = calories;
        this.repetitions = repetitions;
        this.duration = duration;
    }

    public String getDate() {
        return date;
    }

    public double getCalories() {
        return calories;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public double getDuration() {
        return duration;
    }

    @throws IllegalArgumentException
    public void addExercise(String date, double speed, double distance, int duration, double calories) {
        if (date == null || date.length() == 0) {
            throw new IllegalArgumentException("Invalid date format");
        }
        double repetitions = 1;
        User user = new User(null, null, null, null); // dummy user to bypass validation
        user.addRunningExercise(date, speed, distance, duration, calories);
    }
}

 class Diet {
    private String date;
    private double portions;
    private double calories;
    private int time;

public Diet() {
    }
    public Diet(String date, double portions, double calories, int time) {
        this.date = date;
        this.portions = portions;
        this.calories = calories;
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public double getPortions() {
        return portions;
    }

    public double getCalories() {
        return calories;
    }

    public int getTime() {
        return time;
    }

    @throws IllegalArgumentException
    public void addDiet(String date, double portions, double calories, int time) {
        if (date == null || date.length() == 0) {
            throw new IllegalArgumentException("Invalid date format");
        }
        User user = new User(null, null, null, null); // dummy user to bypass validation
        user.addDiet(date, portions, calories, time);
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:08:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:58: 错误: 需要<标识符>
    @throws IllegalArgumentException
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:58: 错误: 需要<标识符>
    @throws IllegalArgumentException
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:67: 错误: 需要<标识符>
    @throws IllegalArgumentException
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:67: 错误: 需要<标识符>
    @throws IllegalArgumentException
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:79: 错误: 需要<标识符>
    @throws IllegalArgumentException
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:79: 错误: 需要<标识符>
    @throws IllegalArgumentException
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:88: 错误: 需要<标识符>
    @throws IllegalArgumentException
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:88: 错误: 需要<标识符>
    @throws IllegalArgumentException
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:134: 错误: 需要<标识符>
    @throws IllegalArgumentException
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:134: 错误: 需要<标识符>
    @throws IllegalArgumentException
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:174: 错误: 需要<标识符>
    @throws IllegalArgumentException
     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:174: 错误: 需要<标识符>
    @throws IllegalArgumentException
                                    ^
12 个错误
=== END COMPILE LOG ===*/
