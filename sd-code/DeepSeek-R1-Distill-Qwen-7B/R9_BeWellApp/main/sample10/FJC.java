import java.util.ArrayList;
import java.util.List;

 class User {
    private String name;
    private String email;
    private List<Diet> dietList = new ArrayList<>();
    private List<Exercise> exerciseList = new ArrayList<>();
    private List<Activity> activities = new ArrayList<>();

public User() {
    }
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public boolean addDiet(String name, String date, int calories) {
        if (calories <= 0) {
            return false;
        }
        Diet newDiet = new Diet(name, date, calories);
        if (dietList.add(newDiet)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean addExercise(String name, int repetitions, int duration, int calories) {
        if (repetitions < 1 || duration < 3 || calories < 0) {
            return false;
        }
        Exercise newExercise = new Exercise(name, repetitions, duration, calories);
        if (exerciseList.add(newExercise)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean addRunningActivity(String date, double speed, double distance, int duration, int calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        Activity newActivity = new Activity(date, speed, distance, duration, calories);
        if (activities.add(newActivity)) {
            return true;
        } else {
            return false;
        }
    }

    public int totalCaloriesBurned() {
        int total = 0;
        for (Activity activity : activities) {
            total += activity.getCalories();
        }
        return total;
    }

    public double averageReps() {
        if (activities.isEmpty()) {
            return 0.0;
        }
        double totalReps = 0.0;
        for (Activity activity : activities) {
            totalReps += activity.getRepetitions();
        }
        return Math.round(totalReps / activities.size() * 10) / 10.0;
    }

    public double sumDistance() {
        double total = 0.0;
        for (Activity activity : activities) {
            total += activity.getDistance() * activity.getRepetitions();
        }
        return total;
    }

    public double averageSpeed() {
        if (activities.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        for (Activity activity : activities) {
            totalSpeed += activity.getSpeed();
        }
        return Math.round(totalSpeed / activities.size() * 10) / 10.0;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}

 class Diet {
    private String name;
    private String date;
    private int calories;

public Diet() {
    }
    public Diet(String name, String date, int calories) {
        this.name = name;
        this.date = date;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public int getCalories() {
        return calories;
    }

    public Diet addDietToUser(User user) {
        if (user.dietList.add(this)) {
            return true;
        } else {
            return false;
        }
    }
}

 class Exercise {
    private String name;
    private int repetitions;
    private int duration;
    private int calories;

public Exercise() {
    }
    public Exercise(String name, int repetitions, int duration, int calories) {
        this.name = name;
        this.repetitions = repetitions;
        this.duration = duration;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public int getDuration() {
        return duration;
    }

    public int getCalories() {
        return calories;
    }
}

 class Activity {
    private String date;
    private double speed;
    private double distance;
    private int duration;
    private int repetitions;
    private int calories;

public Activity() {
    }
    public Activity(String date, double speed, double distance, int duration, int repetitions, int calories) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.repetitions = repetitions;
        this.calories = calories;
    }

    public String getDate() {
        return date;
    }

    public double getSpeed() {
        return speed;
    }

    public double getDistance() {
        return distance;
    }

    public int getDuration() {
        return duration;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public int getCalories() {
        return calories;
    }

    public Activity addActivityToUser(User user) {
        if (user.activities.add(this)) {
            return true;
        } else {
            return false;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:08:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample10\src\FJC.java:44: 错误: 无法将类 Activity中的构造器 Activity应用到给定类型;
        Activity newActivity = new Activity(date, speed, distance, duration, calories);
                               ^
  需要: String,double,double,int,int,int
  找到:    String,double,double,int,int
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample10\src\FJC.java:123: 错误: dietList 在 User 中是 private 访问控制
        if (user.dietList.add(this)) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample10\src\FJC.java:124: 错误: 不兼容的类型: boolean无法转换为Diet
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample10\src\FJC.java:126: 错误: 不兼容的类型: boolean无法转换为Diet
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample10\src\FJC.java:203: 错误: activities 在 User 中是 private 访问控制
        if (user.activities.add(this)) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample10\src\FJC.java:204: 错误: 不兼容的类型: boolean无法转换为Activity
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample10\src\FJC.java:206: 错误: 不兼容的类型: boolean无法转换为Activity
            return false;
                   ^
7 个错误
=== END COMPILE LOG ===*/
