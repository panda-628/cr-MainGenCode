package bewell;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

 class BeWellModel {

    private Mode _mode;
    private List<DayRecord> _dayRecords;
    private List<Video> _videos;
    private Exercise _currentExercise;
    private Diet _currentDiet;

    public BeWellModel(Mode mode) {
        _mode = mode;
    }

    public Mode getMode() {
        return _mode;
    }

    public void setMode(Mode mode) {
        _mode = mode;
    }

    public List<DayRecord> getDayRecords() {
        return _dayRecords;
    }

    public void setDayRecords(List<DayRecord> dayRecords) {
        _dayRecords = dayRecords;
    }

    public List<Video> getVideos() {
        return _videos;
    }

    public void setVideos(List<Video> videos) {
        _videos = videos;
    }

    public Exercise getCurrentExercise() {
        return _currentExercise;
    }

    public void setCurrentExercise(Exercise exercise) {
        _currentExercise = exercise;
    }

    public Diet getCurrentDiet() {
        return _currentDiet;
    }

    public void setCurrentDiet(Diet diet) {
        _currentDiet = diet;
    }

    @BeforeEach
    public void setup() {
        _dayRecords = List.of();
        _videos = List.of();
        _currentExercise = null;
        _currentDiet = null;
    }

    public boolean addRunningActivity(String date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(_currentExercise);
        _currentExercise = activity;
        _dayRecords.getOrAdd(date, () -> {
            DayRecord dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecord.setRunnings(List.of(activity));
            dayRecord.setPlannedExercises(List.of());
            dayRecord.setPlannedDiet(null);
            _dayRecords.add(dayRecord);
        });
        return true;
    }

    public boolean addDiet(String date, Diet diet) {
        if (date == null) {
            return false;
        }
        DayRecord dayRecord = _dayRecords.getOrAdd(date, () -> {
            DayRecord dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecord.setPlannedExercises(List.of());
            dayRecord.setPlannedDiet(diet);
            dayRecord.setRunnings(List.of());
            _dayRecords.add(dayRecord);
            return dayRecord;
        });
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    public double calculateTotalCalories() {
        double total = 0;
        for (RunningActivity activity : _currentExercise.getRunnings()) {
            total += activity.getCalories() * activity.getRepetitions();
        }
        return total;
    }

    public double findAverageRepetitions() {
        int sum = 0;
        int count = 0;
        for (Exercise exercise : _currentExercise.getPlannedExercises()) {
            sum += exercise.getRepetitions();
            count++;
        }
        return count == 0 ? 0.0 : (double) sum / count;
    }

    public double calculateTotalDistance() {
        double total = 0;
        for (RunningActivity activity : _currentExercise.getRunnings()) {
            total += activity.getDistance();
        }
        return total;
    }

    public double findAverageRunningSpeed() {
        double sum = 0;
        int count = 0;
        for (RunningActivity activity : _currentExercise.getRunnings()) {
            sum += activity.getSpeed();
            count++;
        }
        return count == 0 ? 0.0 : sum / count;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:43
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:8: 错误: 程序包org.junit.jupiter.api不存在
import org.junit.jupiter.api.BeforeEach;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:9: 错误: 程序包org.junit.jupiter.api不存在
import org.junit.jupiter.api.Test;
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:13: 错误: 找不到符号
    private Mode _mode;
            ^
  符号:   类 Mode
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:14: 错误: 找不到符号
    private List<DayRecord> _dayRecords;
                 ^
  符号:   类 DayRecord
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:15: 错误: 找不到符号
    private List<Video> _videos;
                 ^
  符号:   类 Video
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:16: 错误: 找不到符号
    private Exercise _currentExercise;
            ^
  符号:   类 Exercise
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:17: 错误: 找不到符号
    private Diet _currentDiet;
            ^
  符号:   类 Diet
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:19: 错误: 找不到符号
    public BeWellModel(Mode mode) {
                       ^
  符号:   类 Mode
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:23: 错误: 找不到符号
    public Mode getMode() {
           ^
  符号:   类 Mode
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:27: 错误: 找不到符号
    public void setMode(Mode mode) {
                        ^
  符号:   类 Mode
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:31: 错误: 找不到符号
    public List<DayRecord> getDayRecords() {
                ^
  符号:   类 DayRecord
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:35: 错误: 找不到符号
    public void setDayRecords(List<DayRecord> dayRecords) {
                                   ^
  符号:   类 DayRecord
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:39: 错误: 找不到符号
    public List<Video> getVideos() {
                ^
  符号:   类 Video
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:43: 错误: 找不到符号
    public void setVideos(List<Video> videos) {
                               ^
  符号:   类 Video
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:47: 错误: 找不到符号
    public Exercise getCurrentExercise() {
           ^
  符号:   类 Exercise
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:51: 错误: 找不到符号
    public void setCurrentExercise(Exercise exercise) {
                                   ^
  符号:   类 Exercise
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:55: 错误: 找不到符号
    public Diet getCurrentDiet() {
           ^
  符号:   类 Diet
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:59: 错误: 找不到符号
    public void setCurrentDiet(Diet diet) {
                               ^
  符号:   类 Diet
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:93: 错误: 找不到符号
    public boolean addDiet(String date, Diet diet) {
                                        ^
  符号:   类 Diet
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:63: 错误: 找不到符号
    @BeforeEach
     ^
  符号:   类 BeforeEach
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:75: 错误: 找不到符号
        RunningActivity activity = new RunningActivity();
        ^
  符号:   类 RunningActivity
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:75: 错误: 找不到符号
        RunningActivity activity = new RunningActivity();
                                       ^
  符号:   类 RunningActivity
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:83: 错误: 找不到符号
            DayRecord dayRecord = new DayRecord();
            ^
  符号:   类 DayRecord
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:83: 错误: 找不到符号
            DayRecord dayRecord = new DayRecord();
                                      ^
  符号:   类 DayRecord
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:97: 错误: 找不到符号
        DayRecord dayRecord = _dayRecords.getOrAdd(date, () -> {
        ^
  符号:   类 DayRecord
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:98: 错误: 找不到符号
            DayRecord dayRecord = new DayRecord();
            ^
  符号:   类 DayRecord
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:98: 错误: 找不到符号
            DayRecord dayRecord = new DayRecord();
                                      ^
  符号:   类 DayRecord
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:112: 错误: 找不到符号
        for (RunningActivity activity : _currentExercise.getRunnings()) {
             ^
  符号:   类 RunningActivity
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:121: 错误: 找不到符号
        for (Exercise exercise : _currentExercise.getPlannedExercises()) {
             ^
  符号:   类 Exercise
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:130: 错误: 找不到符号
        for (RunningActivity activity : _currentExercise.getRunnings()) {
             ^
  符号:   类 RunningActivity
  位置: 类 BeWellModel
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample5\src\FJC.java:139: 错误: 找不到符号
        for (RunningActivity activity : _currentExercise.getRunnings()) {
             ^
  符号:   类 RunningActivity
  位置: 类 BeWellModel
31 个错误
=== END COMPILE LOG ===*/
