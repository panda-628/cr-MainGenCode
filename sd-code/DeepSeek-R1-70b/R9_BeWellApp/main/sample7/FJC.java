package bewell;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a user of the Bewell application.
 */
class User {
    private Calendar calendar;

    public User() {
        this.calendar = new Calendar();
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }
}

/**
 * Represents the calendar in the Bewell application, which holds schedules for each day.
 */
class Calendar {
    private Map<String, DaySchedule> days;

    public Calendar() {
        this.days = new HashMap<>();
    }

    public Map<String, DaySchedule> getDays() {
        return days;
    }

    public void setDays(Map<String, DaySchedule> days) {
        this.days = days;
    }

    public DaySchedule getDaySchedule(String date) {
        return days.computeIfAbsent(date, k -> new DaySchedule());
    }
}

/**
 * Represents the schedule for a specific day, containing exercises and a planned diet.
 */
class DaySchedule {
    private List<Exercise> exercises;
    private Diet plannedDiet;

    public DaySchedule() {
        this.exercises = new ArrayList<>();
        this.plannedDiet = null;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    public boolean addExercise(Exercise exercise) {
        this.exercises.add(exercise);
        return true;
    }

    public boolean setPlannedDiet(Diet diet) {
        if (this.plannedDiet == null) {
            this.plannedDiet = diet;
            return true;
        }
        return false;
    }
}

/**
 * Abstract base class representing an exercise with common attributes.
 */
abstract class Exercise {
    private double calories;
    private int repetitions;
    private String date;

public Exercise() {
    }
    public Exercise(String date, double calories, int repetitions) {
        this.date = date;
        this.calories = calories;
        this.repetitions = repetitions;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}

/**
 * Represents a running activity, extending Exercise with additional attributes.
 */
class RunningActivity extends Exercise {
    private double speed;
    private double distance;
    private long duration;

public RunningActivity() {
    }
    public RunningActivity(String date, double speed, double distance, long duration, double calories) {
        super(date, calories, 1);
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }
}

/**
 * Represents a diet plan with basic attributes.
 */
class Diet {
    private String name;
    private String description;

public Diet() {
    }
    public Diet(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Service class providing methods to manage exercises, diets, and calculate various metrics.
 */
class BewellService {
    private User user;

public BewellService() {
    }
    public BewellService(User user) {
        this.user = user;
    }

    /**
     * Adds a new running activity on a specified date. The input is valid only if running speed ≥ 0, distance ≥ 0, duration ≥ 3 seconds, and calories burned ≥ 0. If any value is invalid, the call returns false; otherwise, the activity is recorded with repetitions defaulting to 1.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The time taken in seconds.
     * @param calories The calories burned.
     * @param date The date in yyyy-MM-dd format.
     * @return True if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(double speed, double distance, long duration, double calories, String date) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(date, speed, distance, duration, calories);
        DaySchedule day = user.getCalendar().getDaySchedule(date);
        day.addExercise(activity);
        return true;
    }

    /**
     * Calculates the total calories burned across all exercises. Each exercise's calories are multiplied by its repetitions. Returns 0 if there are no running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DaySchedule day : user.getCalendar().getDays().values()) {
            for (Exercise exercise : day.getExercises()) {
                total += exercise.getCalories() * exercise.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises, rounded to one decimal place. Returns 0.0 if no exercises exist.
     * @return The average number of repetitions.
     */
    public double computeAverageRepetitions() {
        double totalRepetitions = 0;
        int count = 0;
        for (DaySchedule day : user.getCalendar().getDays().values()) {
            for (Exercise exercise : day.getExercises()) {
                totalRepetitions += exercise.getRepetitions();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round(totalRepetitions / count * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities, multiplying each activity's distance by its repetitions. Returns 0.0 if there are no running activities.
     * @return The total distance covered.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (DaySchedule day : user.getCalendar().getDays().values()) {
            for (Exercise exercise : day.getExercises()) {
                if (exercise instanceof RunningActivity) {
                    RunningActivity ra = (RunningActivity) exercise;
                    totalDistance += ra.getDistance() * exercise.getRepetitions();
                }
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities, rounded to one decimal place. Returns 0.0 if there are no running activities.
     * @return The average running speed.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;
        for (DaySchedule day : user.getCalendar().getDays().values()) {
            for (Exercise exercise : day.getExercises()) {
                if (exercise instanceof RunningActivity) {
                    RunningActivity ra = (RunningActivity) exercise;
                    totalSpeed += ra.getSpeed();
                    count++;
                }
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return Math.round(totalSpeed / count * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:58:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R9_BeWellApp_sample7\src\FJC.java:83: 错误: 已在类 DaySchedule中定义了方法 setPlannedDiet(Diet)
    public boolean setPlannedDiet(Diet diet) {
                   ^
1 个错误
=== END COMPILE LOG ===*/
