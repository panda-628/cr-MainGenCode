import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents a user's exercise activity.
 */
 class Exercise {
    private String name;
    private double calories;
    private int repetitions;
    private double runningSpeed;
    private double distance;
    private int duration;

    /**
     * Constructs an Exercise with default repetitions set to 1.
     * @param name The name of the exercise.
     * @param calories The number of calories burned per repetition.
     * @param runningSpeed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration of the activity in seconds.
     * @return true if the activity is valid and added successfully, false otherwise.
     */
public Exercise() {
    }
    public boolean add(String name, double calories, double runningSpeed, double distance, int duration) {
        if (name == null || calories < 0 || runningSpeed < 0 || distance < 0 || duration < 3) {
            return false;
        }
        this.name = name;
        this.calories = calories;
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
        this.repetitions = 1;
        return true;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public double getRunningSpeed() {
        return runningSpeed;
    }

    public void setRunningSpeed(double runningSpeed) {
        this.runningSpeed = runningSpeed;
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
 * Represents a user's diet.
 */
 class Diet {
    private String name;
    private String description;

    /**
     * Constructs a Diet with a name and description.
     * @param name The name of the diet.
     * @param description The description of the diet.
     * @return true if the diet is added successfully, false otherwise.
     */
public Diet() {
    }
    public boolean add(String name, String description) {
        if (name == null || description == null) {
            return false;
        }
        this.name = name;
        this.description = description;
        return true;
    }

    // Getters and Setters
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
 * Represents a user's planned activity schedule for a specific date.
 */
 class ActivitySchedule {
    private LocalDate date;
    private Exercise exercise;
    private Diet diet;

    /**
     * Constructs an ActivitySchedule for a specific date.
     * @param date The date of the activity.
     * @param exercise The exercise activity.
     * @param diet The planned diet.
     * @return true if the activity schedule is added successfully, false otherwise.
     */
public ActivitySchedule() {
    }
    public boolean add(LocalDate date, Exercise exercise, Diet diet) {
        if (date == null || exercise == null || diet == null) {
            return false;
        }
        this.date = date;
        this.exercise = exercise;
        this.diet = diet;
        return true;
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    public Diet getDiet() {
        return diet;
    }

    public void setDiet(Diet diet) {
        this.diet = diet;
    }
}

/**
 * Represents the Bewell app.
 */
 class BewellApp {
    private List<ActivitySchedule> schedules;

    /**
     * Constructs a BewellApp with an empty activity schedule list.
     */
    public BewellApp() {
        schedules = new ArrayList<>();
    }

    /**
     * Adds a new running activity to the schedule on a specified date.
     * @param date The date of the activity.
     * @param exercise The exercise activity.
     * @param calories The number of calories burned per repetition.
     * @param runningSpeed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration of the activity in seconds.
     * @return true if the activity is valid and added successfully, false otherwise.
     */
    public boolean addRunningActivity(LocalDate date, Exercise exercise, double calories, double runningSpeed, double distance, int duration) {
        if (exercise == null || calories < 0 || runningSpeed < 0 || distance < 0 || duration < 3) {
            return false;
        }
        Exercise runningExercise = new Exercise();
        runningExercise.add("Running", calories, runningSpeed, distance, duration);
        return addActivity(date, runningExercise, null);
    }

    /**
     * Adds a planned diet to the schedule on a specified date.
     * @param date The date of the diet.
     * @param diet The planned diet.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addPlannedDiet(LocalDate date, Diet diet) {
        if (diet == null) {
            return false;
        }
        return addActivity(date, null, diet);
    }

    /**
     * Adds an activity to the schedule on a specified date.
     * @param date The date of the activity.
     * @param exercise The exercise activity.
     * @param diet The planned diet.
     * @return true if the activity is added successfully, false otherwise.
     */
    private boolean addActivity(LocalDate date, Exercise exercise, Diet diet) {
        for (ActivitySchedule schedule : schedules) {
            if (schedule.getDate().equals(date)) {
                if (exercise != null) {
                    schedule.setExercise(exercise);
                }
                if (diet != null) {
                    schedule.setDiet(diet);
                }
                return true;
            }
        }
        ActivitySchedule newSchedule = new ActivitySchedule();
        if (date != null) {
            newSchedule.setDate(date);
        }
        if (exercise != null) {
            newSchedule.setExercise(exercise);
        }
        if (diet != null) {
            newSchedule.setDiet(diet);
        }
        schedules.add(newSchedule);
        return true;
    }

    /**
     * Calculates the total calories burned in the app.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        return schedules.stream()
                .filter(schedule -> schedule.getExercise() != null)
                .mapToDouble(schedule -> schedule.getExercise().getCalories() * schedule.getExercise().getRepetitions())
                .sum();
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place.
     */
    public double calculateAverageRepetitions() {
        return schedules.stream()
                .filter(schedule -> schedule.getExercise() != null)
                .mapToDouble(schedule -> schedule.getExercise().getRepetitions())
                .average()
                .orElse(0.0);
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered, multiplied by repetitions.
     */
    public double calculateTotalDistanceCovered() {
        return schedules.stream()
                .filter(schedule -> schedule.getExercise() != null)
                .mapToDouble(schedule -> schedule.getExercise().getDistance() * schedule.getExercise().getRepetitions())
                .sum();
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place.
     */
    public double calculateAverageRunningSpeed() {
        return schedules.stream()
                .filter(schedule -> schedule.getExercise() != null)
                .mapToDouble(schedule -> schedule.getExercise().getRunningSpeed())
                .average()
                .orElse(0.0);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:51:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
