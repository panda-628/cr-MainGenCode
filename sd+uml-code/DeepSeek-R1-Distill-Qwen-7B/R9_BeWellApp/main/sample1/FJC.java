package bewellapp;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.TimeZone;
import java.util DateFormat;

 class BeWell {
    private enum Mode {
        NORMAL,
        LOW_DATA,
        OFFLINE
    }

    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;
    private List<RunningActivity> runningsPerDay;

    public Mode getMode() {
        return mode;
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

    public boolean addRunningActivity(String dateStr, double speed, double distance, int time, double calories) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = sdf.parse(dateStr);
            RunningActivity activity = new RunningActivity();
            activity.setSpeed(speed);
            activity.setDistance(distance);
            activity.setTime(time);
            activity.setCalories(calories);
            activity.setExercise(new Exercise(1)); // Default repetitions
            DayRecord dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecord.setRunnings(runningsPerDay);
            dayRecord.setPlannedExercises(new ArrayList<Exercise>());
            dayRecord.setPlannedDiet(new Video());
            dayRecord.set videos(videos);
            this.dayRecords.add(dayRecord);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean addDiet(String dateStr, Diet diet) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = sdf.parse(dateStr);
            Diet newDiet = new Diet();
            newDiet.setDiet(diet);
            DayRecord dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecord.setPlannedExercises(new ArrayList<Exercise>());
            dayRecord.setPlannedDiet(newDiet);
            dayRecord.set videos(videos);
            this.dayRecords.add(dayRecord);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (RunningActivity activity : getDayRecords().stream().flatMap(dayRecord -> dayRecord.getRunnings())) {
            Exercise exercise = activity.getExercise();
            totalCalories += activity.getCalories() * exercise.getRepetitions();
        }
        return totalCalories;
    }

    public double findAverageRepetitions() {
        int totalReps = 0;
        int count = 0;
        for (DayRecord dayRecord : getDayRecords()) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalReps += exercise.getRepetitions();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return (double) totalReps / count;
    }

    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (RunningActivity activity : getDayRecords().stream().flatMap(dayRecord -> dayRecord.getRunnings())) {
            totalDistance += activity.getDistance();
        }
        return totalDistance;
    }

    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;
        for (RunningActivity activity : getDayRecords().stream().flatMap(dayRecord -> dayRecord.getRunnings())) {
            totalSpeed += activity.getSpeed();
            count++;
        }
        if (count == 0) {
            return 0.0;
        }
        return totalSpeed / count;
    }
}

interface Exercise {
    int getRepetitions();
    void setRepetitions(int repetitions);
}

class RunningActivity extends Exercise {
    double speed;
    double calories;
    int time;
    double distance;
    Exercise exercise;

    public RunningActivity() {
        super();
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getSpeed() {
        return speed;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public double getCalories() {
        return calories;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public int getTime() {
        return time;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    public Exercise getExercise() {
        return exercise;
    }
}

class Video {
    private String title;
    private String category;
    private String duration;
    private String views;

    public Video() {
        this.title = "";
        this.category = "";
        this.duration = "";
        this.views = "";
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDuration() {
        return duration;
    }

    public void setViews(String views) {
        this.views = views;
    }

    public String getViews() {
        return views;
    }
}

class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<Exercise> getPlannedExercises() {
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
}

interface Diet {
    void setDiet(Diet diet);
    Diet getDiet();
}
/*=== COMPILE LOG ===
2025-06-29 03:18:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample1\src\FJC.java:8: 错误: 需要';'
import java.util DateFormat;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample1\src\FJC.java:61: 错误: 需要';'
            dayRecord.set videos(videos);
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample1\src\FJC.java:61: 错误: 不是语句
            dayRecord.set videos(videos);
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample1\src\FJC.java:61: 错误: 需要';'
            dayRecord.set videos(videos);
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample1\src\FJC.java:79: 错误: 需要';'
            dayRecord.set videos(videos);
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample1\src\FJC.java:79: 错误: 不是语句
            dayRecord.set videos(videos);
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample1\src\FJC.java:79: 错误: 需要';'
            dayRecord.set videos(videos);
                                       ^
7 个错误
=== END COMPILE LOG ===*/
