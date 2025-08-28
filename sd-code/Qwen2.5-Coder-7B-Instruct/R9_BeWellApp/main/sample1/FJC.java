import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an Activity on a specific date.
 */
 class Activity {
    private LocalDate date;
    private String type;
    private double speed;
    private double distance;
    private int duration;
    private double caloriesBurned;
    private int repetitions;

    /**
     * Constructs a new Activity with the specified details.
     *
     * @param date            the date of the activity
     * @param type            the type of activity
     * @param speed           the speed of the activity
     * @param distance        the distance covered in the activity
     * @param duration        the duration of the activity
     * @param caloriesBurned  the calories burned during the activity
     * @param repetitions     the repetitions of the activity
     */
public Activity() {
    }
    public Activity(LocalDate date, String type, double speed, double distance, int duration, double caloriesBurned, int repetitions) {
        this.date = date;
        this.type = type;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = repetitions;
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(double caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a Diet on a specific date.
 */
 class Diet {
    private LocalDate date;
    private String description;
    private double calories;

    /**
     * Constructs a new Diet with the specified details.
     *
     * @param date       the date of the diet
     * @param description the description of the diet
     * @param calories   the calories in the diet
     */
public Diet() {
    }
    public Diet(LocalDate date, String description, double calories) {
        this.date = date;
        this.description = description;
        this.calories = calories;
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }
}

/**
 * Represents the Bewell application.
 */
 class BewellApp {
    private List<Activity> activities;
    private List<Diet> diets;

    /**
     * Constructs a new BewellApp instance.
     */
    public BewellApp() {
        this.activities = new ArrayList<>();
        this.diets = new ArrayList<>();
    }

    /**
     * Adds a new running activity on a specified date.
     *
     * @param activity the activity to add
     * @return true if the activity is added successfully, otherwise false
     */
    public boolean addActivity(Activity activity) {
        if (activity.getSpeed() >= 0 && activity.getDistance() >= 0 && activity.getDuration() >= 3 && activity.getCaloriesBurned() >= 0) {
            activities.add(activity);
            return true;
        }
        return false;
    }

    /**
     * Adds a new planned diet on a specified date.
     *
     * @param diet the diet to add
     * @return true if the diet is added successfully, otherwise false
     */
    public boolean addDiet(Diet diet) {
        if (!diets.stream().anyMatch(d -> d.getDate().equals(diet.getDate()))) {
            diets.add(diet);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total calories burned in the app.
     *
     * @return the total calories burned
     */
    public double calculateTotalCaloriesBurned() {
        return activities.stream().mapToDouble(a -> a.getCaloriesBurned() * a.getRepetitions()).sum();
    }

    /**
     * Computes the average number of repetitions across all exercises.
     *
     * @return the average number of repetitions, rounded to one decimal place
     */
    public double computeAverageRepetitions() {
        if (activities.isEmpty()) {
            return 0.0;
        }
        return Math.round(activities.stream().mapToInt(Activity::getRepetitions).average().orElse(0.0) * 10.0) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     *
     * @return the total distance covered, multiplied by repetitions
     */
    public double sumDistanceCovered() {
        return activities.stream().mapToDouble(a -> a.getDistance() * a.getRepetitions()).sum();
    }

    /**
     * Calculates the average running speed across all running activities.
     *
     * @return the average running speed, rounded to one decimal place
     */
    public double calculateAverageSpeed() {
        if (activities.isEmpty()) {
            return 0.0;
        }
        return Math.round(activities.stream().mapToDouble(Activity::getSpeed).average().orElse(0.0) * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:40:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
