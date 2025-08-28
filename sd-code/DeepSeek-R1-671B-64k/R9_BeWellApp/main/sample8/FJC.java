import java.util.*;

/**
 * Represents a general exercise with calories and repetitions.
 */
 class Exercise {
    private String date;
    private int repetitions;
    private double caloriesPerRepetition;

    public Exercise() {}

    public Exercise(String date, int repetitions, double caloriesPerRepetition) {
        this.date = date;
        this.repetitions = repetitions;
        this.caloriesPerRepetition = caloriesPerRepetition;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public double getCaloriesPerRepetition() {
        return caloriesPerRepetition;
    }

    public void setCaloriesPerRepetition(double caloriesPerRepetition) {
        this.caloriesPerRepetition = caloriesPerRepetition;
    }
}

/**
 * Represents a running-specific exercise with additional metrics.
 */
 class RunningExercise extends Exercise {
    private double speed;
    private double distance;
    private int duration;

    public RunningExercise() {}

    public RunningExercise(String date, double calories, double speed, double distance, int duration) {
        super(date, 1, calories);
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

/**
 * Represents a dietary plan for a specific day.
 */
 class Diet {
    private String description;

    public Diet() {}

    public Diet(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Manages all activities and diet for a specific date.
 */
 class Day {
    private String date;
    private List<Exercise> exercises = new ArrayList<>();
    private Diet diet;

    public Day() {}

    public Day(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
    }

    public Diet getDiet() {
        return diet;
    }

    public void setDiet(Diet diet) {
        this.diet = diet;
    }

    /**
     * Adds an exercise to this day.
     * @param exercise The exercise to add
     */
    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
    }

    /**
     * Removes an exercise from this day.
     * @param exercise The exercise to remove
     */
    public void removeExercise(Exercise exercise) {
        exercises.remove(exercise);
    }
}

/**
 * Main application class implementing business logic.
 */
 class BewellApp {
    private Map<String, Day> days = new HashMap<>();

public BewellApp() {
    }
    public Map<String, Day> getDays() {
        return days;
    }

    public void setDays(Map<String, Day> days) {
        this.days = days;
    }

    /**
     * Adds a new running activity on a specified date.
     * Validates input: speed ≥ 0, distance ≥ 0, duration ≥ 3, calories ≥ 0.
     * 
     * @param date The date in yyyy-MM-dd format
     * @param calories Total calories burned in this activity
     * @param speed Running speed (must be ≥ 0)
     * @param distance Distance covered (must be ≥ 0)
     * @param duration Duration in seconds (must be ≥ 3)
     * @return true if successfully added, false for invalid input
     */
    public boolean addRunningActivity(String date, double calories, double speed, double distance, int duration) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        
        Day day = days.computeIfAbsent(date, k -> new Day(date));
        RunningExercise running = new RunningExercise(date, calories, speed, distance, duration);
        day.addExercise(running);
        return true;
    }

    /**
     * Adds a planned diet to a specific date.
     * Only one diet allowed per date.
     * 
     * @param date The date in yyyy-MM-dd format
     * @param diet Diet to be added
     * @return true if added successfully, false if date already has a diet
     */
    public boolean addPlannedDiet(String date, Diet diet) {
        Day day = days.computeIfAbsent(date, k -> new Day(date));
        if (day.getDiet() != null) {
            return false;
        }
        day.setDiet(diet);
        return true;
    }

    /**
     * Calculates total calories burned from all exercises.
     * Formula: (calories per repetition) * repetitions for each exercise.
     * 
     * @return Total calories burned (0 if no running activities)
     */
    public double totalCaloriesBurned() {
        double total = 0.0;
        for (Day day : days.values()) {
            for (Exercise exercise : day.getExercises()) {
                if (exercise instanceof RunningExercise) {
                    total += exercise.getCaloriesPerRepetition() * exercise.getRepetitions();
                }
            }
        }
        return total;
    }

    /**
     * Computes average repetitions across all exercises.
     * 
     * @return Average repetitions rounded to one decimal (0.0 if no exercises)
     */
    public double averageRepetitions() {
        int totalExercises = 0;
        double totalRepetitions = 0.0;
        
        for (Day day : days.values()) {
            List<Exercise> exercises = day.getExercises();
            totalExercises += exercises.size();
            for (Exercise exercise : exercises) {
                totalRepetitions += exercise.getRepetitions();
            }
        }
        
        if (totalExercises == 0) {
            return 0.0;
        }
        return Math.round(totalRepetitions / totalExercises * 10) / 10.0;
    }

    /**
     * Sums distance covered across all running activities.
     * Formula: distance * repetitions for each running activity.
     * 
     * @return Total distance (0.0 if no running activities)
     */
    public double totalDistance() {
        double total = 0.0;
        for (Day day : days.values()) {
            for (Exercise exercise : day.getExercises()) {
                if (exercise instanceof RunningExercise) {
                    RunningExercise running = (RunningExercise) exercise;
                    total += running.getDistance() * running.getRepetitions();
                }
            }
        }
        return total;
    }

    /**
     * Computes average speed across all running activities.
     * 
     * @return Average speed rounded to one decimal (0.0 if no running activities)
     */
    public double averageRunningSpeed() {
        int count = 0;
        double totalSpeed = 0.0;
        
        for (Day day : days.values()) {
            for (Exercise exercise : day.getExercises()) {
                if (exercise instanceof RunningExercise) {
                    RunningExercise running = (RunningExercise) exercise;
                    totalSpeed += running.getSpeed();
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
2025-07-01 20:08:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
