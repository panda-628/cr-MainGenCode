<<<<<<< SEARCH
=======
package bewellapp;

import java.util.ArrayList;
import java.util.List;

 class User {
    private String userId;
    private String username;
    private String email;
    private List PlannedActivity plannedActivities;

public User() {
        this.plannedActivities = new ArrayList<>();
    }
    public User(String userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.plannedActivities = new ArrayList<>();
    }

    // Getters and Setters
    public String getUserId() {
        return userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<?>getPlannedActivities() {
        return plannedActivities;
    }

    public voidsetPlannedActivities(List PlannedActivity plannedActivity) {
        this.plannedActivities = plannedActivity;
    }
}

 class Diary {
    private String date;
    private List Activity dailyActivities;

public Diary() {
        this.dailyActivities = new ArrayList<>();
    }
    public Diary(String date) {
        this.date = date;
        this.dailyActivities = new ArrayList<>();
    }

    // Getters and Setters
    public StringgetDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<?>getDailyActivities() {
        return dailyActivities;
    }

    public voidsetDailyActivities(List Activity dailyActivity) {
        this.dailyActivities = dailyActivity;
    }
}

 class Video {
    private String id;
    private String title;
    private String channel;
    private String publishedDate;
    private String thumbnail;

public Video() {
    }
    public Video(String id, String title, String channel, String publishedDate, String thumbnail) {
        this.id = id;
        this.title = title;
        this.channel = channel;
        this.publishedDate = publishedDate;
        this.thumbnail = thumbnail;
    }

    // Getters and Setters
    public StringgetId() {
        return id;
    }

    public voidsetId(String id) {
        this.id = id;
    }

    public StringgetTitle() {
        return title;
    }

    public voidsetTitle(String title) {
        this.title = title;
    }

    public StringgetChannel() {
        return channel;
    }

    public voidsetChannel(String channel) {
        this.channel = channel;
    }

    public StringgetPublishedDate() {
        return publishedDate;
    }

    public voidsetPublishedDate(String publishedDate) {
        this.publishedDate = publishedDate;
    }

    public StringgetThumbnail() {
        return thumbnail;
    }

    public voidsetThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }
}

 class Activity {
    private String type;
    private double duration;
    private int repetitions;
    private double calories;

public Activity() {
    }
    public Activity(String type, double duration, int repetitions, double calories) {
        this.type = type;
        this.duration = duration;
        this.repetitions = repetitions;
        this.calories = calories;
    }

    // Getters and Setters
    public StringgetType() {
        return type;
    }

    public voidsetType(String type) {
        this.type = type;
    }

    public Double getDuration() {
        return duration;
    }

    public voidsetDuration(double duration) {
        this.duration = duration;
    }

    public intgetRepetitions() {
        return repetitions;
    }

    public voidsetRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public Double getCalories() {
        return calories;
    }

    public voidsetCalories(double calories) {
        this.calories = calories;
    }
}

 class PlannedActivity extends Activity {
    private boolean completed;

public PlannedActivity() {
    }
    public PlannedActivity(String type, double duration, int repetitions, double calories, boolean completed) {
        super(type, duration, repetitions, calories);
        this.completed = completed;
    }

    // Getters and Setters
    public Boolean isCompleted() {
        return completed;
    }

    public voidsetCompleted(boolean completed) {
        this.completed = completed;
    }
}
>>>>>>> REPLACE
/*=== COMPILE LOG ===
2025-06-29 18:07:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
<<<<<<< SEARCH
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:5: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:6: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:12: 错误: 需要';'
    private List PlannedActivity plannedActivities;
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:12: 错误: 需要<标识符>
    private List PlannedActivity plannedActivities;
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:38: 错误: 方法声明无效; 需要返回类型
    public voidsetPlannedActivities(List PlannedActivity plannedActivity) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:38: 错误: 需要',', ')'或'['
    public voidsetPlannedActivities(List PlannedActivity plannedActivity) {
                                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:45: 错误: 需要';'
    private List Activity dailyActivities;
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:45: 错误: 需要<标识符>
    private List Activity dailyActivities;
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:53: 错误: 方法声明无效; 需要返回类型
    public StringgetDate() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:65: 错误: 方法声明无效; 需要返回类型
    public voidsetDailyActivities(List Activity dailyActivity) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:65: 错误: 需要',', ')'或'['
    public voidsetDailyActivities(List Activity dailyActivity) {
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:86: 错误: 方法声明无效; 需要返回类型
    public StringgetId() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:90: 错误: 方法声明无效; 需要返回类型
    public voidsetId(String id) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:94: 错误: 方法声明无效; 需要返回类型
    public StringgetTitle() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:98: 错误: 方法声明无效; 需要返回类型
    public voidsetTitle(String title) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:102: 错误: 方法声明无效; 需要返回类型
    public StringgetChannel() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:106: 错误: 方法声明无效; 需要返回类型
    public voidsetChannel(String channel) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:110: 错误: 方法声明无效; 需要返回类型
    public StringgetPublishedDate() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:114: 错误: 方法声明无效; 需要返回类型
    public voidsetPublishedDate(String publishedDate) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:118: 错误: 方法声明无效; 需要返回类型
    public StringgetThumbnail() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:122: 错误: 方法声明无效; 需要返回类型
    public voidsetThumbnail(String thumbnail) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:141: 错误: 方法声明无效; 需要返回类型
    public StringgetType() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:145: 错误: 方法声明无效; 需要返回类型
    public voidsetType(String type) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:153: 错误: 方法声明无效; 需要返回类型
    public voidsetDuration(double duration) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:157: 错误: 方法声明无效; 需要返回类型
    public intgetRepetitions() {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:161: 错误: 方法声明无效; 需要返回类型
    public voidsetRepetitions(int repetitions) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:169: 错误: 方法声明无效; 需要返回类型
    public voidsetCalories(double calories) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:187: 错误: 方法声明无效; 需要返回类型
    public voidsetCompleted(boolean completed) {
           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:191: 错误: 需要 class、interface、enum 或 record
>>>>>>> REPLACE
^
30 个错误
=== END COMPILE LOG ===*/
