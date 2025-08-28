// Javadoc comments are included in the method annotations below.

/**
 * Manages the database of planned activities and exercises for the user.
 */
 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;
    private List<Exercise> plannedExercises;
    private List<RunningActivity> runnings;
    
    /**
     * Gets the current mode of the application.
     * @return the current mode (NORMAL, LOW_DATA, OFFLINE)
     */
    public Mode getMode() {
        return mode;
    }
    
    /**
     * Sets the mode of the application.
     * @param mode the new mode
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }
    
    /**
     * Gets the list of day records.
     * @return the list of day records
     */
    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }
    
    /**
     * Sets the list of day records.
     * @param dayRecords the new list of day records
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }
    
    /**
     * Gets the list of videos.
     * @return the list of videos
     */
    public List<Video> getVideos() {
        return videos;
    }
    
    /**
     * Sets the list of videos.
     * @param videos the new list of videos
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }
    
    /**
     * Adds a new running activity to a specified day.
     * @param date the date of the activity
     * @param speed the running speed in m/s
     * @param distance the running distance in meters
     * @param time the duration in seconds
     * @param calories the calories burned
     * @return true if added successfully, false otherwise
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(exercise);
        activity.addToDay(date);
        dayRecords.get(date).add(activity);
        return true;
    }
    
    /**
     * Adds a new diet to a specified day.
     * @param date the date of the diet
     * @param diet the diet object
     * @return true if added successfully
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord day = dayRecords.getOrCreateDay(date);
        if (day != null) {
            day.setPlannedDiet(diet);
        }
        return true;
    }
    
    /**
     * Calculates the total calories burned across all activities.
     * @param activities the list of activities
     * @return the total calories burned
     */
    public double calculateTotalCalories(List<RunningActivity> activities) {
        double total = 0.0;
        for (RunningActivity activity : activities) {
            total += activity.getCalories() * activity.getRepetitions();
        }
        return total;
    }
    
    /**
     * Computes the average number of repetitions across all exercises.
     * @param exercises the list of exercises
     * @return the average repetitions
     */
    public double findAverageRepetitions(List<Exercise> exercises) {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        int totalReps = 0;
        for (Exercise exercise : exercises) {
            totalReps += exercise.getRepetitions();
        }
        return (double) totalReps / exercises.size();
    }
    
    /**
     * Calculates the total distance covered across all activities.
     * @param activities the list of activities
     * @return the total distance
     */
    public double calculateTotalDistance(List<RunningActivity> activities) {
        double total = 0.0;
        for (RunningActivity activity : activities) {
            total += activity.getDistance() * activity.getRepetitions();
        }
        return total;
    }
    
    /**
     * Computes the average running speed across all activities.
     * @param activities the list of activities
     * @return the average speed
     */
    public double findAverageRunningSpeed(List<RunningActivity> activities) {
        if (activities.isEmpty()) {
            return 0.0;
        }
        int totalTime = 0;
        for (RunningActivity activity : activities) {
            totalTime += activity.getTime();
        }
        return (double) totalDistance / totalTime;
    }
}

/**
 * Represents a day record containing planned exercises, diet, and running activities.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;
    
    /**
     * Gets the date of the day record.
     * @return the date
     */
    public Date getDate() {
        return date;
    }
    
    /**
     * Sets the date of the day record.
     * @param date the new date
     */
    public void setDate(Date date) {
        this.date = date;
    }
    
    /**
     * Gets the list of planned exercises.
     * @return the list of exercises
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }
    
    /**
     * Sets the list of planned exercises.
     * @param exercises the new list of exercises
     */
    public void setPlannedExercises(List<Exercise> exercises) {
        this.plannedExercises = exercises;
    }
    
    /**
     * Gets the planned diet for the day.
     * @return the planned diet
     */
    public Diet getPlannedDiet() {
        return plannedDiet;
    }
    
    /**
     * Sets the planned diet for the day.
     * @param diet the new diet
     */
    public void setPlannedDiet(Diet diet) {
        this.plannedDiet = diet;
    }
    
    /**
     * Gets the list of running activities for the day.
     * @return the list of running activities
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }
    
    /**
     * Sets the list of running activities for the day.
     * @param activities the new list of running activities
     */
    public void setRunnings(List<RunningActivity> activities) {
        this.runnings = activities;
    }
}

/**
 * Represents a running activity with details like speed, distance, time, calories, and associated exercise.
 */
class RunningActivity {
    private Speed speed;
    private double calories;
    private int time;
    private Distance distance;
    private Exercise exercise;
    
    /**
     * Gets the speed of the activity.
     * @return the speed
     */
    public double getSpeed() {
        return speed;
    }
    
    /**
     * Sets the speed of the activity.
     * @param speed the new speed
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }
    
    /**
     * Gets the calories burned in the activity.
     * @return the calories
     */
    public double getCalories() {
        return calories;
    }
    
    /**
     * Sets the calories burned in the activity.
     * @param calories the new calories
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }
    
    /**
     * Gets the time taken for the activity.
     * @return the time in seconds
     */
    public int getTime() {
        return time;
    }
    
    /**
     * Sets the time taken for the activity.
     * @param time the new time in seconds
     */
    public void setTime(int time) {
        this.time = time;
    }
    
    /**
     * Gets the distance covered in the activity.
     * @return the distance in meters
     */
    public double getDistance() {
        return distance;
    }
    
    /**
     * Sets the distance covered in the activity.
     * @param distance the new distance in meters
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
    
    /**
     * Gets the exercise associated with the activity.
     * @return the exercise
     */
    public Exercise getExercise() {
        return exercise;
    }
    
    /**
     * Sets the exercise associated with the activity.
     * @param exercise the new exercise
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}

/**
 * Represents an exercise with a specified number of repetitions.
 */
class Exercise {
    private int repetitions;
    
    /**
     * Gets the number of repetitions.
     * @return the repetitions
     */
    public int getRepetitions() {
        return repetitions;
    }
    
    /**
     * Sets the number of repetitions.
     * @param repetitions the new number of repetitions
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a video that can be stored in low data mode.
 */
class Video {
    private String title;
    private String description;
    
    /**
     * Gets the title of the video.
     * @return the title
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * Sets the title of the video.
     * @param title the new title
     */
    public void setTitle(String title) {
        this.title = title;
    }
    
    /**
     * Gets the description of the video.
     * @return the description
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Sets the description of the video.
     * @param description the new description
     */
    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Represents a diet plan with name, daily calories, protein, and fat content.
 */
class Diet {
    private String name;
    private double dailyCalories;
    private double proteinContent;
    private double fatContent;
    
    /**
     * Gets the name of the diet.
     * @return the name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Sets the name of the diet.
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Gets the daily calories of the diet.
     * @return the daily calories
     */
    public double getDailyCalories() {
        return dailyCalories;
    }
    
    /**
     * Sets the daily calories of the diet.
     * @param dailyCalories the new daily calories
     */
    public void setDailyCalories(double dailyCalories) {
        this.dailyCalories = dailyCalories;
    }
    
    /**
     * Gets the protein content of the diet.
     * @return the protein content
     */
    public double getProteinContent() {
        return proteinContent;
    }
    
    /**
     * Sets the protein content of the diet.
     * @param proteinContent the new protein content
     */
    public void setProteinContent(double proteinContent) {
        this.proteinContent = proteinContent;
    }
    
    /**
     * Gets the fat content of the diet.
     * @return the fat content
     */
    public double getFatContent() {
        return fatContent;
    }
    
    /**
     * Sets the fat content of the diet.
     * @param fatContent the new fat content
     */
    public void setFatContent(double fatContent) {
        this.fatContent = fatContent;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:19:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:7: 错误: 找不到符号
    private Mode mode;
            ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:8: 错误: 找不到符号
    private List<DayRecord> dayRecords;
            ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:9: 错误: 找不到符号
    private List<Video> videos;
            ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:10: 错误: 找不到符号
    private List<Exercise> plannedExercises;
            ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:11: 错误: 找不到符号
    private List<RunningActivity> runnings;
            ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:17: 错误: 找不到符号
    public Mode getMode() {
           ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:25: 错误: 找不到符号
    public void setMode(Mode mode) {
                        ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:33: 错误: 找不到符号
    public List<DayRecord> getDayRecords() {
           ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:41: 错误: 找不到符号
    public void setDayRecords(List<DayRecord> dayRecords) {
                              ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:49: 错误: 找不到符号
    public List<Video> getVideos() {
           ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:57: 错误: 找不到符号
    public void setVideos(List<Video> videos) {
                          ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:70: 错误: 找不到符号
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
                                      ^
  符号:   类 Date
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:91: 错误: 找不到符号
    public boolean addDiet(Date date, Diet diet) {
                           ^
  符号:   类 Date
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:104: 错误: 找不到符号
    public double calculateTotalCalories(List<RunningActivity> activities) {
                                         ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:117: 错误: 找不到符号
    public double findAverageRepetitions(List<Exercise> exercises) {
                                         ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:133: 错误: 找不到符号
    public double calculateTotalDistance(List<RunningActivity> activities) {
                                         ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:146: 错误: 找不到符号
    public double findAverageRunningSpeed(List<RunningActivity> activities) {
                                          ^
  符号:   类 List
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:236: 错误: 找不到符号
    private Speed speed;
            ^
  符号:   类 Speed
  位置: 类 RunningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:239: 错误: 找不到符号
    private Distance distance;
            ^
  符号:   类 Distance
  位置: 类 RunningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:162: 错误: 找不到符号
    private Date date;
            ^
  符号:   类 Date
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:163: 错误: 找不到符号
    private List<Exercise> plannedExercises;
            ^
  符号:   类 List
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:165: 错误: 找不到符号
    private List<RunningActivity> runnings;
            ^
  符号:   类 List
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:171: 错误: 找不到符号
    public Date getDate() {
           ^
  符号:   类 Date
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:179: 错误: 找不到符号
    public void setDate(Date date) {
                        ^
  符号:   类 Date
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:187: 错误: 找不到符号
    public List<Exercise> getPlannedExercises() {
           ^
  符号:   类 List
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:195: 错误: 找不到符号
    public void setPlannedExercises(List<Exercise> exercises) {
                                    ^
  符号:   类 List
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:219: 错误: 找不到符号
    public List<RunningActivity> getRunnings() {
           ^
  符号:   类 List
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:227: 错误: 找不到符号
    public void setRunnings(List<RunningActivity> activities) {
                            ^
  符号:   类 List
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:79: 错误: 找不到符号
        activity.setExercise(exercise);
                             ^
  符号:   变量 exercise
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:107: 错误: 找不到符号
            total += activity.getCalories() * activity.getRepetitions();
                                                      ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:136: 错误: 找不到符号
            total += activity.getDistance() * activity.getRepetitions();
                                                      ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample2\src\FJC.java:154: 错误: 找不到符号
        return (double) totalDistance / totalTime;
                        ^
  符号:   变量 totalDistance
  位置: 类 BeWell
32 个错误
=== END COMPILE LOG ===*/
