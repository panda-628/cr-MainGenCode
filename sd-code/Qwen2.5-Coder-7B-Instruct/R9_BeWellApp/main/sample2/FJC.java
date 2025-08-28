import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a user of the Bewell app.
 */
 class User {
    private String name;
    private Map<String, List<CalendarEvent>> calendarEvents;

    /**
     * Creates a new user.
     * @param name The name of the user.
     */
public User() {
        this.calendarEvents = new HashMap<>();
    }
    public User(String name) {
        this.name = name;
        this.calendarEvents = new HashMap<>();
    }

    /**
     * Adds a new calendar event on a specified date.
     * @param date The date of the event.
     * @param event The calendar event to add.
     * @return true if the event is added successfully, false otherwise.
     */
    public boolean addCalendarEvent(String date, CalendarEvent event) {
        if (!calendarEvents.containsKey(date)) {
            calendarEvents.put(date, new ArrayList<>());
        }
        calendarEvents.get(date).add(event);
        return true;
    }

    /**
     * Returns the calendar events for a specified date.
     * @param date The date to retrieve events for.
     * @return A list of calendar events for the specified date.
     */
    public List<CalendarEvent> getCalendarEvents(String date) {
        return calendarEvents.getOrDefault(date, new ArrayList<>());
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a calendar event.
 */
 class CalendarEvent {
    private List<Exercise> exercises;
    private List<Diet> diets;
    private List<RunningActivity> runningActivities;

    public CalendarEvent() {
        this.exercises = new ArrayList<>();
        this.diets = new ArrayList<>();
        this.runningActivities = new ArrayList<>();
    }

    /**
     * Adds a new exercise to the event.
     * @param exercise The exercise to add.
     * @return true if the exercise is added successfully, false otherwise.
     */
    public boolean addExercise(Exercise exercise) {
        exercises.add(exercise);
        return true;
    }

    /**
     * Adds a new diet to the event.
     * @param diet The diet to add.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Diet diet) {
        diets.add(diet);
        return true;
    }

    /**
     * Adds a new running activity to the event.
     * @param runningActivity The running activity to add.
     * @return true if the running activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(RunningActivity runningActivity) {
        runningActivities.add(runningActivity);
        return true;
    }

    // Getters and setters
    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
    }

    public List<Diet> getDiets() {
        return diets;
    }

    public void setDiets(List<Diet> diets) {
        this.diets = diets;
    }

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }
}

/**
 * Represents an exercise.
 */
 class Exercise {
    private String name;
    private int calories;
    private int repetitions;

    /**
     * Creates a new exercise.
     * @param name The name of the exercise.
     * @param calories The calories burned per repetition.
     * @param repetitions The number of repetitions.
     */
public Exercise() {
    }
    public Exercise(String name, int calories, int repetitions) {
        this.name = name;
        this.calories = calories;
        this.repetitions = repetitions;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a diet.
 */
 class Diet {
    private String name;
    private int calories;

    /**
     * Creates a new diet.
     * @param name The name of the diet.
     * @param calories The calories of the diet.
     */
public Diet() {
    }
    public Diet(String name, int calories) {
        this.name = name;
        this.calories = calories;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }
}

/**
 * Represents a running activity.
 */
 class RunningActivity {
    private double runningSpeed;
    private double distance;
    private double duration;
    private double caloriesBurned;

    /**
     * Creates a new running activity.
     * @param runningSpeed The running speed in km/h.
     * @param distance The distance in km.
     * @param duration The duration in seconds.
     * @param caloriesBurned The calories burned.
     * @return true if the activity is valid, false otherwise.
     */
public RunningActivity() {
    }
    public boolean addRunningActivity(double runningSpeed, double distance, double duration, double caloriesBurned) {
        if (runningSpeed >= 0 && distance >= 0 && duration >= 3 && caloriesBurned >= 0) {
            this.runningSpeed = runningSpeed;
            this.distance = distance;
            this.duration = duration;
            this.caloriesBurned = caloriesBurned;
            return true;
        }
        return false;
    }

    // Getters and setters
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

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(double caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:46:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
