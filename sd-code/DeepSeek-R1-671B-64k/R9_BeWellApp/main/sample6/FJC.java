import java.util.*;

 class Exercise {
    private String date;
    private int repetitions;
    private double caloriesBurned;

public Exercise() {
    }
    public Exercise(String date, int repetitions, double caloriesBurned) {
        this.date = date;
        this.repetitions = repetitions;
        this.caloriesBurned = caloriesBurned;
    }

    // Getters and setters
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

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(double caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }
}

 class RunningExercise extends Exercise {
    private double runningSpeed;
    private double distance;
    private int duration; // in seconds

    public RunningExercise(String date, double runningSpeed, double distance, 
                          int duration, double caloriesBurned) {
        super(date, 1, caloriesBurned);
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
    }

    // Getters and setters
public RunningExercise() {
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

 class DietEvent {
    private String date;
    private String description;

public DietEvent() {
    }
    public DietEvent(String date, String description) {
        this.date = date;
        this.description = description;
    }

    // Getters and setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

 class Calendar {
    private Map<String, List<Exercise>> exercisesByDate = new HashMap<>();
    private Map<String, DietEvent> dietByDate = new HashMap<>();

public Calendar() {
    }
    public void addExercise(Exercise exercise) {
        String date = exercise.getDate();
        exercisesByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(exercise);
    }

    public boolean addDiet(DietEvent diet) {
        String date = diet.getDate();
        if (dietByDate.containsKey(date)) {
            return false;
        }
        dietByDate.put(date, diet);
        return true;
    }

    public List<Exercise> getAllExercises() {
        List<Exercise> allExercises = new ArrayList<>();
        for (List<Exercise> exercises : exercisesByDate.values()) {
            allExercises.addAll(exercises);
        }
        return allExercises;
    }
}

 class BewellApp {
    private Calendar calendar = new Calendar();

    /**
     * Add a new running activity on the specified date.
     * Validates input parameters and creates a new running activity if valid.
     * 
     * @param date Date of the activity (yyyy-MM-dd format)
     * @param runningSpeed Running speed (must be ≥ 0)
     * @param distance Distance covered (must be ≥ 0)
     * @param duration Duration in seconds (must be ≥ 3)
     * @param caloriesBurned Calories burned (must be ≥ 0)
     * @return true if activity was added, false if input was invalid
     */
    public boolean addRunningActivity(String date, double runningSpeed, 
                                     double distance, int duration, 
                                     double caloriesBurned) {
public BewellApp() {
        }
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningExercise runningExercise = new RunningExercise(date, runningSpeed, 
                                                            distance, duration, 
                                                            caloriesBurned);
        calendar.addExercise(runningExercise);
        return true;
    }

    /**
     * Add a planned diet on the specified date.
     * Only one diet can be added per date.
     * 
     * @param date Date for the diet (yyyy-MM-dd format)
     * @param description Description of the diet
     * @return true if diet was added, false if date already has a diet
     */
    public boolean addDiet(String date, String description) {
        DietEvent diet = new DietEvent(date, description);
        return calendar.addDiet(diet);
    }

    /**
     * Calculate total calories burned across all exercises.
     * Each exercise's calories are multiplied by its repetitions.
     * 
     * @return Total calories burned (0 if no exercises exist)
     */
    public double calculateTotalCaloriesBurned() {
        double total = 0.0;
        for (Exercise exercise : calendar.getAllExercises()) {
            total += exercise.getCaloriesBurned() * exercise.getRepetitions();
        }
        return total;
    }

    /**
     * Compute average repetitions across all exercises.
     * 
     * @return Average repetitions rounded to one decimal place (0.0 if no exercises)
     */
    public double computeAverageRepetitions() {
        List<Exercise> exercises = calendar.getAllExercises();
        if (exercises.isEmpty()) return 0.0;
        
        double total = 0;
        for (Exercise exercise : exercises) {
            total += exercise.getRepetitions();
        }
        double average = total / exercises.size();
        return Math.round(average * 10) / 10.0;
    }

    /**
     * Sum distance covered across all running activities.
     * Each activity's distance is multiplied by its repetitions.
     * 
     * @return Total distance covered (0.0 if no running activities)
     */
    public double sumDistanceCovered() {
        double total = 0.0;
        for (Exercise exercise : calendar.getAllExercises()) {
            if (exercise instanceof RunningExercise) {
                RunningExercise re = (RunningExercise) exercise;
                total += re.getDistance() * re.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Calculate average running speed across all running activities.
     * 
     * @return Average speed rounded to one decimal place (0.0 if no running activities)
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;
        for (Exercise exercise : calendar.getAllExercises()) {
            if (exercise instanceof RunningExercise) {
                RunningExercise re = (RunningExercise) exercise;
                totalSpeed += re.getRunningSpeed();
                count++;
            }
        }
        if (count == 0) return 0.0;
        double average = totalSpeed / count;
        return Math.round(average * 10) / 10.0;
    }
    
    // Getter for calendar (for testing purposes)
    public Calendar getCalendar() {
        return calendar;
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:15:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
