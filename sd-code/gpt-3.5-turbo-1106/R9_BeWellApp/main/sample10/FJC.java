import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The Bewell app to track exercises, diet, and running activities.
 */
 class BewellApp {
    private List<PlannedDiet> plannedDiets;
    private List<RunningActivity> runningActivities;
    private List<Video> videos;

public BewellApp() {
    }
    public List<PlannedDiet> getPlannedDiets() {
        return plannedDiets;
    }

    public void setPlannedDiets(List<PlannedDiet> plannedDiets) {
        this.plannedDiets = plannedDiets;
    }

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Add a new running activity on a specified date.
     *
     * @param date           The date of the running activity.
     * @param runningSpeed   The speed of the running activity.
     * @param distance       The distance covered in the running activity.
     * @param duration       The duration of the running activity in seconds.
     * @param caloriesBurned The calories burned in the running activity.
     * @return True if the activity is recorded successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double runningSpeed, double distance, int duration, int caloriesBurned) {
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity newActivity = new RunningActivity(date, runningSpeed, distance, duration, caloriesBurned);
        runningActivities.add(newActivity);
        return true;
    }

    /**
     * Add a planned diet on a specified date.
     *
     * @param date The date of the planned diet.
     * @param diet The planned diet.
     * @return True if the planned diet is added successfully, false otherwise.
     */
    public boolean addPlannedDiet(Date date, Diet diet) {
        if (plannedDiets.stream().anyMatch(plannedDiet -> plannedDiet.getDate().equals(date))) {
            return false;
        }
        PlannedDiet newPlannedDiet = new PlannedDiet(date, diet);
        plannedDiets.add(newPlannedDiet);
        return true;
    }

    /**
     * Calculate the total calories burned in the app.
     *
     * @return The total calories burned in the app.
     */
    public int calculateTotalCaloriesBurned() {
        int totalCalories = 0;
        for (RunningActivity activity : runningActivities) {
            totalCalories += activity.getCaloriesBurned();
        }
        return totalCalories;
    }

    /**
     * Compute the average number of repetitions across all exercises.
     *
     * @return The average number of repetitions rounded to one decimal place.
     */
    public double computeAverageRepetitions() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        int totalRepetitions = runningActivities.stream().mapToInt(RunningActivity::getRepetitions).sum();
        return (double) totalRepetitions / runningActivities.size();
    }

    /**
     * Sum the distance covered across all running activities.
     *
     * @return The total distance covered across all running activities.
     */
    public double sumDistanceCovered() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        return runningActivities.stream().mapToDouble(activity -> activity.getDistance() * activity.getRepetitions()).sum();
    }

    /**
     * Calculate the average running speed across all running activities.
     *
     * @return The average running speed rounded to one decimal place.
     */
    public double calculateAverageRunningSpeed() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = runningActivities.stream().mapToDouble(RunningActivity::getRunningSpeed).sum();
        return totalSpeed / runningActivities.size();
    }
}

/**
 * Represents a planned diet for a specific date.
 */
class PlannedDiet {
    private Date date;
    private Diet diet;

public PlannedDiet() {
    }
    public PlannedDiet(Date date, Diet diet) {
        this.date = date;
        this.diet = diet;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Diet getDiet() {
        return diet;
    }

    public void setDiet(Diet diet) {
        this.diet = diet;
    }
}

/**
 * Represents a running activity with details such as speed, distance, duration, and calories burned.
 */
class RunningActivity {
    private Date date;
    private double runningSpeed;
    private double distance;
    private int duration;
    private int caloriesBurned;
    private int repetitions;

public RunningActivity() {
        this.repetitions = 1;
    }
    public RunningActivity(Date date, double runningSpeed, double distance, int duration, int caloriesBurned) {
        this.date = date;
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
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

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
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
 * Represents a diet plan with details such as meal plan and calorie intake.
 */
class Diet {
    private String mealPlan;
    private int calorieIntake;

public Diet() {
    }
    public Diet(String mealPlan, int calorieIntake) {
        this.mealPlan = mealPlan;
        this.calorieIntake = calorieIntake;
    }

    public String getMealPlan() {
        return mealPlan;
    }

    public void setMealPlan(String mealPlan) {
        this.mealPlan = mealPlan;
    }

    public int getCalorieIntake() {
        return calorieIntake;
    }

    public void setCalorieIntake(int calorieIntake) {
        this.calorieIntake = calorieIntake;
    }
}

/**
 * Represents a video with details such as title, link, and thumbnails.
 */
class Video {
    private String title;
    private String link;
    private List<String> thumbnails;

public Video() {
    }
    public Video(String title, String link, List<String> thumbnails) {
        this.title = title;
        this.link = link;
        this.thumbnails = thumbnails;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public List<String> getThumbnails() {
        return thumbnails;
    }

    public void setThumbnails(List<String> thumbnails) {
        this.thumbnails = thumbnails;
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:25:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
