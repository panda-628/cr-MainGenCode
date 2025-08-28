import java.time.LocalDate;
import java.util.*;

 class Exercise {
    private double caloriesPerRepetition;
    private int repetitions;

public Exercise() {
    }
    public Exercise(double caloriesPerRepetition, int repetitions) {
        this.caloriesPerRepetition = caloriesPerRepetition;
        this.repetitions = repetitions;
    }

    public double getCaloriesPerRepetition() {
        return caloriesPerRepetition;
    }

    public void setCaloriesPerRepetition(double caloriesPerRepetition) {
        this.caloriesPerRepetition = caloriesPerRepetition;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

 class RunningActivity extends Exercise {
    private double speed;
    private double distance;
    private int duration;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, int duration, double calories) {
        super(calories, 1); // Repetitions default to 1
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

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}

 class Diet {
    // Can be extended with diet-specific properties later
public Diet() {
    }
}

 class CalendarManager {
    private Map<LocalDate, List<Exercise>> exercisesByDate;
    private Map<LocalDate, Diet> dietsByDate;

    public CalendarManager() {
        exercisesByDate = new HashMap<>();
        dietsByDate = new HashMap<>();
    }

    public Map<LocalDate, List<Exercise>> getExercisesByDate() {
        return exercisesByDate;
    }

    public void setExercisesByDate(Map<LocalDate, List<Exercise>> exercisesByDate) {
        this.exercisesByDate = exercisesByDate;
    }

    public Map<LocalDate, Diet> getDietsByDate() {
        return dietsByDate;
    }

    public void setDietsByDate(Map<LocalDate, Diet> dietsByDate) {
        this.dietsByDate = dietsByDate;
    }

    public void addExercise(LocalDate date, Exercise exercise) {
        exercisesByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(exercise);
    }

    public boolean addDiet(LocalDate date, Diet diet) {
        if (dietsByDate.containsKey(date)) {
            return false;
        }
        dietsByDate.put(date, diet);
        return true;
    }
}

 class BewellApp {
    private CalendarManager calendarManager;

    public BewellApp() {
        calendarManager = new CalendarManager();
    }

    public CalendarManager getCalendarManager() {
        return calendarManager;
    }

    public void setCalendarManager(CalendarManager calendarManager) {
        this.calendarManager = calendarManager;
    }

    /**
     * Adds a new running activity on the specified date.
     * Validates input parameters: speed ≥ 0, distance ≥ 0, duration ≥ 3s, calories ≥ 0.
     * 
     * @param date Activity date (yyyy-MM-dd)
     * @param speed Running speed (units agnostic)
     * @param distance Distance covered (units agnostic)
     * @param duration Duration in seconds (must be ≥3)
     * @param calories Calories burned
     * @return true if activity added, false if invalid input
     */
    public boolean addRunningActivity(LocalDate date, double speed, double distance, int duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(speed, distance, duration, calories);
        calendarManager.addExercise(date, activity);
        return true;
    }

    /**
     * Adds a planned diet to a specific date. Only one diet allowed per date.
     * 
     * @param date Target date (yyyy-MM-dd)
     * @param diet Diet plan to add
     * @return true if diet added, false if date already has a diet
     */
    public boolean addDiet(LocalDate date, Diet diet) {
        return calendarManager.addDiet(date, diet);
    }

    /**
     * Calculates total calories burned from all exercises.
     * Formula: Sum(caloriesPerRepetition × repetitions) for every exercise.
     * 
     * @return Total calories burned (0 if no exercises exist)
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0.0;
        for (List<Exercise> exercises : calendarManager.getExercisesByDate().values()) {
            for (Exercise exercise : exercises) {
                totalCalories += exercise.getCaloriesPerRepetition() * exercise.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes average repetitions across all exercises (rounded to 1 decimal).
     * 
     * @return Average repetitions (0.0 if no exercises exist)
     */
    public double computeAverageRepetitions() {
        double totalRepetitions = 0;
        int exerciseCount = 0;
        for (List<Exercise> exercises : calendarManager.getExercisesByDate().values()) {
            for (Exercise exercise : exercises) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
        }
        if (exerciseCount == 0) return 0.0;
        double avg = totalRepetitions / exerciseCount;
        return Math.round(avg * 10) / 10.0; // Round to 1 decimal
    }

    /**
     * Sums distance covered in all running activities.
     * Formula: Sum(distance × repetitions) for each running activity.
     * 
     * @return Total distance (0.0 if no running activities)
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (List<Exercise> exercises : calendarManager.getExercisesByDate().values()) {
            for (Exercise exercise : exercises) {
                if (exercise instanceof RunningActivity) {
                    RunningActivity ra = (RunningActivity) exercise;
                    totalDistance += ra.getDistance() * ra.getRepetitions();
                }
            }
        }
        return totalDistance;
    }

    /**
     * Calculates average speed across all running activities (rounded to 1 decimal).
     * 
     * @return Average speed (0.0 if no running activities)
     */
    public double averageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;
        for (List<Exercise> exercises : calendarManager.getExercisesByDate().values()) {
            for (Exercise exercise : exercises) {
                if (exercise instanceof RunningActivity) {
                    RunningActivity ra = (RunningActivity) exercise;
                    totalSpeed += ra.getSpeed();
                    activityCount++;
                }
            }
        }
        if (activityCount == 0) return 0.0;
        double avg = totalSpeed / activityCount;
        return Math.round(avg * 10) / 10.0; // Round to 1 decimal
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:07:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
