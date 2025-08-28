package bewell;

import java.util.ArrayList;
import java.util.List;

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

 enum Mode {
        NORMAL,
        LOW_DATA,
        OFFLINE
    }

    public BeWell(Mode mode) {
        this.mode = mode;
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

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    public void addRunningActivity(int date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(Exercise.getRepetitions(1)); // Default repetitions to 1
        activity.setDate(date);
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        dayRecords.add(activity);
        return true;
    }

    public Diet addDiet(int date, Diet diet) {
        DayRecord dayRecord = getDayRecordByDate(date);
        if (dayRecord != null) {
            dayRecord.setPlannedDiet(diet);
        } else {
            return false;
        }
        return true;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(Diet diet) {
        plannedDiet = diet;
    }

    private DayRecord getDayRecordByDate(int date) {
        for (DayRecord dayRecord : dayRecords) {
            if (dayRecord.getDate().getTime() == date.getTime()) {
                return dayRecord;
            }
        }
        return null;
    }

    public double calculateTotalCalories() {
        double total = 0.0;
        for (RunningActivity activity : getRunnings()) {
            total += activity.getCalories() * activity.getRepetitions();
        }
        return total;
    }

    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;
        for (Exercise exercise : getPlannedExercises()) {
            totalRepetitions += exercise.getRepetitions();
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round((double) totalRepetitions / count * 10) / 10.0;
    }

    public double calculateTotalDistance() {
        double total = 0.0;
        for (RunningActivity activity : getRunnings()) {
            total += activity.getDistance();
        }
        return total;
    }

    public double findAverageRunningSpeed() {
        int totalSpeed = 0;
        int count = 0;
        for (RunningActivity activity : getRunnings()) {
            totalSpeed += activity.getSpeed();
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round((double) totalSpeed / count * 10) / 10.0;
    }

    private static <T> T average(T[] values) {
        if (values.length == 0) {
            return (T) 0;
        }
        double sum = 0;
        for (T value : values) {
            sum += value.doubleValue();
        }
        return (T) Math.round(sum / values.length * 10) / 10;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(Diet diet) {
        plannedDiet = diet;
    }

    public DayRecord getDate() {
        return dayRecords.get(0).getDate();
    }

    public void setDate(Date date) {
        dayRecords.set(0, new DayRecord(date));
    }
}

interface Exercise {
    int getRepetitions();
    void setRepetitions(int repetitions);
}

class RunningActivity extends Exercise {
    double speed;
    double calories;
    double time;
    double distance;
    Exercise exercise;

    public RunningActivity() {
        super();
    }

    public RunningActivity(int repetitions) {
        setRepetitions(repetitions);
    }

    public void setRepetitions(int repetitions) {
        super.setRepetitions(repetitions);
    }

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

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setExercise(Exercise exercise) {
        super.setRepetitions(1);
        this.exercise = exercise;
    }

    public void toString() {
        return String.format("Running activity: Date=%s, Speed=%f, Calories=%f, Time=%d, Repetitions=%d", 
                getDate(), getSpeed(), getCalories(), getTime(), getRepetitions());
    }
}

class Video {
    // Fields and methods can be added if necessary based on future requirements
}

class DayRecord {
    Date date;
    List<Exercise> plannedExercises;
    Diet plannedDiet;
    List<RunningActivity> runnings;

    public DayRecord(Date date) {
        this.date = date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Date getDate() {
        return date;
    }

    public void getPlannedExercises() {
        return plannedExercises;
    }

    public void setPlannedExercises(List<Exercise> exercises) {
        this.plannedExercises = exercises;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(Diet diet) {
        this.plannedDiet = diet;
    }

    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }

    public void toString() {
        return String.format("Day record: Date=%s, Planned exercises=%d, Planned diet=%s, Runnings=%d", 
                getDate(), getPlannedExercises().size(), getPlannedDiet() != null ? "Yes" : "No", 
                getRunnings().size());
    }
}

 interface Video {
    // Methods can be added if necessary based on future requirements
}

 enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

 class VideoController {
    // This class is for handling video storage and retrieval, but since the model doesn't specify, it's not implemented here
}

// Example usage:
// BeWell beWell = new BeWell(Mode.NORMAL);
// beWell.addRunningActivity(new Date(2024, 2, 21), 3.5, 5.0, 5, 150.0);
// RunningActivity activity = beWell.getRunningActivity();
// System.out.println(activity.toString());
// DayRecord dayRecord = new DayRecord(new Date(2024, 2, 21));
// dayRecord.setPlannedDiet(new Diet(1000, 2.5));
// DayRecord recordedDay = beWell.getDayRecord();
// System.out.println(recordedDay.toString());
/*=== COMPILE LOG ===
2025-06-29 03:19:14
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:288: 错误: 类重复: bewell.Video
 interface Video {
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:11: 错误: 找不到符号
    private Diet plannedDiet;
            ^
  符号:   类 Diet
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:173: 错误: 此处不需要接口
class RunningActivity extends Exercise {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:48: 错误: 已在类 BeWell中定义了方法 setMode(Mode)
    public void setMode(Mode mode) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:71: 错误: 找不到符号
    public Diet addDiet(int date, Diet diet) {
                                  ^
  符号:   类 Diet
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:71: 错误: 找不到符号
    public Diet addDiet(int date, Diet diet) {
           ^
  符号:   类 Diet
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:81: 错误: 找不到符号
    public Diet getPlannedDiet() {
           ^
  符号:   类 Diet
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:85: 错误: 找不到符号
    public void setPlannedDiet(Diet diet) {
                               ^
  符号:   类 Diet
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:151: 错误: 找不到符号
    public Diet getPlannedDiet() {
           ^
  符号:   类 Diet
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:155: 错误: 找不到符号
    public void setPlannedDiet(Diet diet) {
                               ^
  符号:   类 Diet
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:163: 错误: 找不到符号
    public void setDate(Date date) {
                        ^
  符号:   类 Date
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:240: 错误: 找不到符号
    Date date;
    ^
  符号:   类 Date
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:242: 错误: 找不到符号
    Diet plannedDiet;
    ^
  符号:   类 Diet
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:245: 错误: 找不到符号
    public DayRecord(Date date) {
                     ^
  符号:   类 Date
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:249: 错误: 找不到符号
    public void setDate(Date date) {
                        ^
  符号:   类 Date
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:253: 错误: 找不到符号
    public Date getDate() {
           ^
  符号:   类 Date
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:265: 错误: 找不到符号
    public Diet getPlannedDiet() {
           ^
  符号:   类 Diet
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:269: 错误: 找不到符号
    public void setPlannedDiet(Diet diet) {
                               ^
  符号:   类 Diet
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:54: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:61: 错误: 无法将接口 Exercise中的方法 getRepetitions应用到给定类型;
        activity.setExercise(Exercise.getRepetitions(1)); // Default repetitions to 1
                                     ^
  需要: 没有参数
  找到:    int
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:62: 错误: 找不到符号
        activity.setDate(date);
                ^
  符号:   方法 setDate(int)
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:67: 错误: 不兼容的类型: RunningActivity无法转换为DayRecord
        dayRecords.add(activity);
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:68: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:91: 错误: 无法取消引用int
            if (dayRecord.getDate().getTime() == date.getTime()) {
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:100: 错误: 找不到符号
        for (RunningActivity activity : getRunnings()) {
                                        ^
  符号:   方法 getRunnings()
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:101: 错误: 找不到符号
            total += activity.getCalories() * activity.getRepetitions();
                                                      ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:109: 错误: 找不到符号
        for (Exercise exercise : getPlannedExercises()) {
                                 ^
  符号:   方法 getPlannedExercises()
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:121: 错误: 找不到符号
        for (RunningActivity activity : getRunnings()) {
                                        ^
  符号:   方法 getRunnings()
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:130: 错误: 找不到符号
        for (RunningActivity activity : getRunnings()) {
                                        ^
  符号:   方法 getRunnings()
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:142: 错误: 不兼容的类型: int无法转换为T
            return (T) 0;
                       ^
  其中, T是类型变量:
    T扩展已在方法 <T>average(T[])中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:146: 错误: 找不到符号
            sum += value.doubleValue();
                        ^
  符号:   方法 doubleValue()
  位置: 类型为T的变量 value
  其中, T是类型变量:
    T扩展已在方法 <T>average(T[])中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:148: 错误: 不兼容的类型: long无法转换为T
        return (T) Math.round(sum / values.length * 10) / 10;
                             ^
  其中, T是类型变量:
    T扩展已在方法 <T>average(T[])中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:258: 错误: 不兼容的类型: 意外的返回值
        return plannedExercises;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:281: 错误: DayRecord中的toString()无法覆盖Object中的toString()
    public void toString() {
                ^
  返回类型void与String不兼容
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:282: 错误: 不兼容的类型: 意外的返回值
        return String.format("Day record: Date=%s, Planned exercises=%d, Planned diet=%s, Runnings=%d", 
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:283: 错误: 无法取消引用void
                getDate(), getPlannedExercises().size(), getPlannedDiet() != null ? "Yes" : "No", 
                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:189: 错误: 找不到符号
        super.setRepetitions(repetitions);
        ^
  符号:   变量 super
  位置: 类 RunningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:225: 错误: 找不到符号
        super.setRepetitions(1);
        ^
  符号:   变量 super
  位置: 类 RunningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:230: 错误: 不兼容的类型: 意外的返回值
        return String.format("Running activity: Date=%s, Speed=%f, Calories=%f, Time=%d, Repetitions=%d", 
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:231: 错误: 找不到符号
                getDate(), getSpeed(), getCalories(), getTime(), getRepetitions());
                ^
  符号:   方法 getDate()
  位置: 类 RunningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample8\src\FJC.java:231: 错误: 找不到符号
                getDate(), getSpeed(), getCalories(), getTime(), getRepetitions());
                                                                 ^
  符号:   方法 getRepetitions()
  位置: 类 RunningActivity
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
41 个错误
=== END COMPILE LOG ===*/
