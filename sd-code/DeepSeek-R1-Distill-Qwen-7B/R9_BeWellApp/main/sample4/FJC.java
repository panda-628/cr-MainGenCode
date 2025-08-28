import java.util.*;

/**
 * Represents a user profile including weight, height, and activities.
 */
class User {
    private final Profile profile;
    private final List<Activity> activities;

public User() {
    }
    public User(Profile profile, List<Activity> activities) {
        this.profile = profile;
        this_activities = activities;
    }

    /**
     * Gets the profile of the user.
     * @return the profile object
     */
    public Profile getProfile() {
        return profile;
    }

    /**
     * Sets the profile of the user.
     * @param profile the profile object
     */
    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    /**
     * Gets the list of activities for the user.
     * @return the list of activities
     */
    public List<Activity> getActivities() {
        return activities;
    }

    /**
     * Sets the list of activities for the user.
     * @param activities the list of activities
     */
    public void setActivities(List<Activity> activities) {
        this_activities = activities;
    }
}

/**
 * Represents an activity (running or diet) with details.
 */
class Activity {
    private final String date;
    private final int repetitions;
    private final int duration;
    private final double calories;
    private final double speed;
    private final String type;

public Activity() {
    }
    public Activity(String date, int repetitions, int duration, double calories, double speed, String type) {
        this.date = date;
        this.repetitions = repetitions;
        this.duration = duration;
        this.calories = calories;
        this.speed = speed;
        this.type = type;
    }

    /**
     * Gets the date of the activity.
     * @return the date string
     */
    public String getDate() {
        return date;
    }

    /**
     * Sets the date of the activity.
     * @param date the date string
     */
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Gets the repetitions count.
     * @return the repetitions count
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Sets the repetitions count.
     * @param repetitions the count
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    /**
     * Gets the duration in seconds.
     * @return the duration
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Sets the duration in seconds.
     * @param duration the value
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    /**
     * Gets the calories burned.
     * @return the calories
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Sets the calories burned.
     * @param calories the value
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Gets the speed (only for running activities).
     * @return the speed
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed (only for running activities).
     * @param speed the value
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Gets the type of activity (running or diet).
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of activity.
     * @param type the type
     */
    public void setType(String type) {
        this.type = type;
    }
}

/**
 * Manages activities for a specific date.
 */
class ActivityMap {
    private final Map<String, Activity> activityMap;

    public ActivityMap() {
        this.activityMap = new HashMap<>();
    }

    /**
     * Adds an activity for a specific date.
     * @param date the date string
     * @param activity the activity object
     */
    public void addActivity(String date, Activity activity) {
        activityMap.put(date, activity);
    }

    /**
     * Retrieves an activity by date.
     * @param date the date string
     * @return the activity or null if not found
     */
    public Activity getActivity(String date) {
        return activityMap.get(date);
    }

    /**
     * Removes an activity by date.
     * @param date the date string
     */
    public void removeActivity(String date) {
        activityMap.remove(date);
    }
}

/**
 * Represents a profile of a user.
 */
class Profile {
    private final String weight;
    private final String height;

public Profile() {
    }
    public Profile(String weight, String height) {
        this.weight = weight;
        this.height = height;
    }

    /**
     * Gets the weight.
     * @return the weight
     */
    public String getWeight() {
        return weight;
    }

    /**
     * Sets the weight.
     * @param weight the new value
     */
    public void setWeight(String weight) {
        this.weight = weight;
    }

    /**
     * Gets the height.
     * @return the height
     */
    public String getHeight() {
        return height;
    }

    /**
     * Sets the height.
     * @param height the new value
     */
    public void setHeight(String height) {
        this.height = height;
    }
}

 /**
 * Computes total calories burned.
 * @param user the user
 * @return total calories
 */
 class BewellApp {
    private final ActivityMap activityMap = new ActivityMap();

    /**
     * Adds a running activity on a specified date.
     * @param user the user
     * @param date the date string
     * @param speed the running speed
     * @param distance the distance covered
     * @param duration the duration in seconds
     * @param calories the calories burned
     * @return true if added successfully, false otherwise
     */
public BewellApp() {
    }
    public boolean addRunningActivity(User user, String date, double speed, double distance, int duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        Activity activity = new Activity(date, 1, duration, calories, speed, "running");
        return activityMap.addActivity(date, activity);
    }

    /**
     * Computes total calories burned.
     * @param user the user
     * @return total calories
     */
    public double getTotalCaloriesBurned(User user) {
        double total = 0;
        for (Activity activity : user.getActivities()) {
            if (activity.getType().equals("running")) {
                total += activity.getCalories() * activity.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes average number of repetitions.
     * @param user the user
     * @return average repetitions
     */
    public double computeAverageRepetitions(User user) {
        if (user.getActivities().isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Activity activity : user.getActivities()) {
            if (activity.getType().equals("running")) {
                sum += activity.getRepetitions();
            }
        }
        return Math.round(sum / user.getActivities().size() * 10) / 10.0;
    }

    /**
     * Computes total distance covered.
     * @param user the user
     * @return total distance
     */
    public double getTotalDistance(User user) {
        double total = 0;
        for (Activity activity : user.getActivities()) {
            if (activity.getType().equals("running")) {
                total += activity.getDistance();
            }
        }
        return total;
    }

    /**
     * Computes average running speed.
     * @param user the user
     * @return average speed
     */
    public double computeAverageSpeed(User user) {
        if (user.getActivities().isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Activity activity : user.getActivities()) {
            if (activity.getType().equals("running")) {
                sum += activity.getSpeed();
            }
        }
        return Math.round(sum / user.getActivities().size() * 10) / 10.0;
    }
}

/**
 * Example usage of the classes.
 */
 class Example {
public Example() {
    }
    public static void main(String[] args) {
        // Create a user
        User user = new User(new Profile("70 kg", "170 cm"), 
                            Collections.singletonList(
                                    new Activity("2024-02-21", 1, 5, 200, 300, "running")));

        // Add activity
        boolean added = BewellApp.addRunningActivity(user, "2024-02-21", 5, 10, 60, 500);
        System.out.println("Added activity: " + added);

        // Compute calories
        double calories = BewellApp.getTotalCaloriesBurned(user);
        System.out.println("Total calories burned: " + calories);

        // Compute average repetitions
        double reps = BewellApp.computeAverageRepetitions(user);
        System.out.println("Average repetitions: " + reps);

        // Compute total distance
        double distance = BewellApp.getTotalDistance(user);
        System.out.println("Total distance: " + distance);

        // Compute average speed
        double speed = BewellApp.computeAverageSpeed(user);
        System.out.println("Average speed: " + speed);
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:07:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:12: 错误: 找不到符号
        this_activities = activities;
        ^
  符号:   变量 this_activities
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:28: 错误: 无法为 final 变量 profile 分配值
        this.profile = profile;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:44: 错误: 找不到符号
        this_activities = activities;
        ^
  符号:   变量 this_activities
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:227: 错误: 无法为 final 变量 weight 分配值
        this.weight = weight;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:243: 错误: 无法为 final 变量 height 分配值
        this.height = height;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:81: 错误: 无法为 final 变量 date 分配值
        this.date = date;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:97: 错误: 无法为 final 变量 repetitions 分配值
        this.repetitions = repetitions;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:113: 错误: 无法为 final 变量 duration 分配值
        this.duration = duration;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:129: 错误: 无法为 final 变量 calories 分配值
        this.calories = calories;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:145: 错误: 无法为 final 变量 speed 分配值
        this.speed = speed;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:161: 错误: 无法为 final 变量 type 分配值
        this.type = type;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:270: 错误: 不兼容的类型: void无法转换为boolean
        return activityMap.addActivity(date, activity);
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:315: 错误: 找不到符号
                total += activity.getDistance();
                                 ^
  符号:   方法 getDistance()
  位置: 类型为Activity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:351: 错误: 无法从静态上下文中引用非静态 方法 addRunningActivity(User,String,double,double,int,double)
        boolean added = BewellApp.addRunningActivity(user, "2024-02-21", 5, 10, 60, 500);
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:355: 错误: 无法从静态上下文中引用非静态 方法 getTotalCaloriesBurned(User)
        double calories = BewellApp.getTotalCaloriesBurned(user);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:359: 错误: 无法从静态上下文中引用非静态 方法 computeAverageRepetitions(User)
        double reps = BewellApp.computeAverageRepetitions(user);
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:363: 错误: 无法从静态上下文中引用非静态 方法 getTotalDistance(User)
        double distance = BewellApp.getTotalDistance(user);
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:367: 错误: 无法从静态上下文中引用非静态 方法 computeAverageSpeed(User)
        double speed = BewellApp.computeAverageSpeed(user);
                                ^
18 个错误
=== END COMPILE LOG ===*/
