import java.util.ArrayList;
import java.util.List;

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;
    private List<Exercise> plannedExercises;
    private List<RunningActivity> runningActivities;
    private Diet plannedDiet;
    
    public BeWell() {
        this.mode = Mode.NORMAL;
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
        this.plannedExercises = new ArrayList<>();
        this.runningActivities = new ArrayList<>();
        this.plannedDiet = null;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    public void addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        DayRecord dayRecord = findDayByDate(date);
        if (dayRecord == null) {
            return false;
        }
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(new Exercise(repetitions: 1));
        dayRecord.addRunningActivity(activity);
        return true;
    }

    public void addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findDayByDate(date);
        if (dayRecord == null) {
            return false;
        }
        if (diet == null) {
            return false;
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    public List<RunningActivity> getRunningActivities() {
        List<RunningActivity> activities = new ArrayList<>();
        for (DayRecord day : dayRecords) {
            activities.addAll(day.getRunningActivities());
        }
        return activities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }

    public List<Exercise> getPlannedExercises() {
        List<Exercise> exercises = new ArrayList<>();
        for (DayRecord day : dayRecords) {
            exercises.addAll(day.getPlannedExercises());
        }
        return exercises;
    }

    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    public List<Diet> getPlannedDiet() {
        return Arrays.asList(new Diet[]{plannedDiet});
    }

    public void setPlannedDiet(Diet diet) {
        this.plannedDiet = diet;
    }

    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunningActivities()) {
                double calories = activity.getCalories();
                Exercise exercise = activity.getExercise();
                total += calories * exercise.getRepetitions();
            }
        }
        return total;
    }

    public double findAverageRepetitions() {
        int totalReps = 0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (Exercise exercise : day.getPlannedExercises()) {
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
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunningActivities()) {
                total += activity.getDistance();
            }
        }
        return total;
    }

    public double findAverageRunningSpeed() {
        int totalSpeed = 0;
        int count = 0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return (double) totalSpeed / count;
    }

    private DayRecord findDayByDate(Date date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:19:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample6\src\FJC.java:38: 错误: 需要')'或','
        activity.setExercise(new Exercise(repetitions: 1));
                                                     ^
1 个错误
=== END COMPILE LOG ===*/
