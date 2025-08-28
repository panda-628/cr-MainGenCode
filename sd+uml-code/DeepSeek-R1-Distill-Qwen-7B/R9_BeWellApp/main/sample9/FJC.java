// BeWell.java
packagebewellapp;

importjava.util.ArrayList;
importjava.util.List;

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;
    private Exercise exercise;
    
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
    
    public Exercise getExercise() {
        return exercise;
    }
    
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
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
        activity.setExercise(exercise);
        exercise.setRepetitions(exercise.getRepetitions() + 1);
        dayRecords.add(activity);
        return true;
    }
    
    public boolean addDiet(String date, Diet diet) {
        if (date == null) {
            return false;
        }
        DayRecord dayRecord = new DayRecord();
        dayRecord.setPlannedDiet(diet);
        dayRecords.add(dayRecord);
        return true;
    }
    
    public double calculateTotalCalories() {
        double total = 0;
        for (RunningActivity activity : dayRecords.stream()) {
            total += activity.getCalories() * activity.getExercise().getRepetitions();
        }
        return total;
    }
    
    public double findAverageRepetitions() {
        int sum = 0;
        int count = 0;
        for (Exercise exercise : getExercises()) {
            sum += exercise.getRepetitions();
            count++;
        }
        return count == 0 ? 0.0 : (double) sum / count;
    }
    
    public double calculateTotalDistance() {
        double total = 0;
        for (RunningActivity activity : dayRecords.stream()) {
            total += activity.getDistance();
        }
        return total;
    }
    
    public double findAverageRunningSpeed() {
        double sum = 0;
        int count = 0;
        for (RunningActivity activity : dayRecords.stream()) {
            sum += activity.getSpeed();
            count++;
        }
        return count == 0 ? 0.0 : sum / count;
    }
}

// Exercise.java
 class Exercise {
    private int repetitions;
    
    public int getRepetitions() {
        return repetitions;
    }
    
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

// RunningActivity.java
 class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;
    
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
    
    public int getTime() {
        return time;
    }
    
    public void setTime(int time) {
        this.time = time;
    }
    
    public double getDistance() {
        return distance;
    }
    
    public void setDistance(double distance) {
        this.distance = distance;
    }
    
    public Exercise getExercise() {
        return exercise;
    }
    
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}

// DayRecord.java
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
    
    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }
    
    public Diet getPlannedDiet() {
        return plannedDiet;
    }
    
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }
    
    public List<RunningActivity> getRunnings() {
        return runnings;
    }
    
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

// Video.java
 class Video {
    private String title;
    private String category;
    
    public Video(String title, String category) {
        this.title = title;
        this.category = category;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:2: 错误: 需要 class、interface、enum 或 record
packagebewellapp;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:4: 错误: 需要 class、interface、enum 或 record
importjava.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample9\src\FJC.java:5: 错误: 需要 class、interface、enum 或 record
importjava.util.List;
^
3 个错误
=== END COMPILE LOG ===*/
