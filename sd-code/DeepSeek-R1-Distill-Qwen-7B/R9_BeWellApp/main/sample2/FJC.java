import java.util.ArrayList;
import java.util.List;

 class User {
    private String name;
    private String email;
    private List<DietPlan> dietPlans;

public User() {
        this.dietPlans = new ArrayList<>();
    }
    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.dietPlans = new ArrayList<>();
    }

    public void addDietPlan(String date, List<Video> images) {
        DietPlan plan = new DietPlan(date, images);
        dietPlans.add(plan);
    }

    public List<DietPlan> getAvailableDietPlans() {
        return dietPlans;
    }

    /**
     * Adds a new running activity to the user's list.
     * @param date The date of the activity.
     * @param speed The speed in km/h or similar units.
     * @param distance The distance covered in km or similar units.
     * @param duration The duration in seconds.
     * @param calories The calories burned.
     * @pre speed >= 0
     * @pre distance >= 0
     * @pre duration >= 3
     * @pre calories >= 0
     * @return true if added successfully, false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double calories) {
        if (duration < 3) {
            return false;
        }
        RunningActivity activity = new RunningActivity(speed, distance, duration, calories, date);
        addToUser(activity);
        return true;
    }

    private void addToUser(RunningActivity activity) {
        userRunningActivities.add(activity);
    }

    public List<RunningActivity> getRunningActivities() {
        return userRunningActivities;
    }

    public double getTotalCaloriesBurned() {
        double total = 0;
        for (RunningActivity activity : getRunningActivities()) {
            total += activity.getCalories() * activity.getRepetitions();
        }
        return total;
    }

    public double computeAverageRepetitions() {
        if (getRunningActivities().isEmpty()) {
            return 0.0;
        }
        double totalReps = 0;
        for (RunningActivity activity : getRunningActivities()) {
            totalReps += activity.getRepetitions();
        }
        return Math.round(totalReps * 10) / 10.0;
    }

    public double sumDistance() {
        double total = 0;
        for (RunningActivity activity : getRunningActivities()) {
            total += activity.getDistance() * activity.getRepetitions();
        }
        return total;
    }

    public double computeAverageSpeed() {
        if (getRunningActivities().isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0;
        for (RunningActivity activity : getRunningActivities()) {
            totalSpeed += activity.getSpeed();
        }
        return Math.round(totalSpeed * 10) / 10.0;
    }
}

 class RunningActivity {
    private double speed;
    private double distance;
    private int duration;
    private double calories;
    private int repetitions;
    private String date;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, int duration, double calories, String date) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.calories = calories;
        this.date = date;
        this.repetitions = 1; // Default to 1 repetition
        this.date = date;
    }

    public void setRepetitions(int reps) {
        this.repetitions = reps;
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

    public double getCalories() {
        return calories;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}

 class DietPlan {
    private String date;
    private List<Video> images;

public DietPlan() {
    }
    public DietPlan(String date, List<Video> images) {
        this.date = date;
        this.images = images;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<Video> getImages() {
        return images;
    }

    public void setImages(List<Video> images) {
        this.images = images;
    }
}

 class Video {
    private int id;
    private String source;
    private int duration;
    private int resolution;
    private int quality;

public Video() {
    }
    public Video(int id, String source, int duration, int resolution, int quality) {
        this.id = id;
        this.source = source;
        this.duration = duration;
        this.resolution = resolution;
        this.quality = quality;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getResolution() {
        return resolution;
    }

    public void setResolution(int resolution) {
        this.resolutions = resolution;
    }

    public int getQuality() {
        return quality;
    }

    public void setQuality(int quality) {
        this.quality = quality;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:08:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:47: 错误: 找不到符号
        userRunningActivities.add(activity);
        ^
  符号:   变量 userRunningActivities
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:51: 错误: 找不到符号
        return userRunningActivities;
               ^
  符号:   变量 userRunningActivities
  位置: 类 User
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:57: 错误: 找不到符号
            total += activity.getCalories() * activity.getRepetitions();
                                                      ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:68: 错误: 找不到符号
            totalReps += activity.getRepetitions();
                                 ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:76: 错误: 找不到符号
            total += activity.getDistance() * activity.getRepetitions();
                                                      ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:210: 错误: 找不到符号
        this.resolutions = resolution;
            ^
  符号: 变量 resolutions
6 个错误
=== END COMPILE LOG ===*/
