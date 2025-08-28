import java.util.ArrayList;
import java.util.List;

 class BewellApp {
    private List<RunningActivity> runningActivities;
    private List<PlannedDiet> plannedDiets;
    private List<Video> videos;

public BewellApp() {
    }
    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }

    public List<PlannedDiet> getPlannedDiets() {
        return plannedDiets;
    }

    public void setPlannedDiets(List<PlannedDiet> plannedDiets) {
        this.plannedDiets = plannedDiets;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Add a new running activity on a specified date.
     * @param date The date of the running activity
     * @param runningSpeed The speed of the running activity
     * @param distance The distance covered in the running activity
     * @param duration The duration of the running activity in seconds
     * @param caloriesBurned The calories burned in the running activity
     * @return true if the running activity is recorded successfully, false if input is invalid
     */
    public boolean addRunningActivity(String date, double runningSpeed, double distance, int duration, double caloriesBurned) {
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        } else {
            RunningActivity runningActivity = new RunningActivity(date, runningSpeed, distance, duration, caloriesBurned);
            runningActivities.add(runningActivity);
            return true;
        }
    }

    /**
     * Add a planned diet on a specified date.
     * @param date The date of the planned diet
     * @param diet The planned diet
     * @return true if the planned diet is added successfully, false if there is already a planned diet on the specified date
     */
    public boolean addPlannedDiet(String date, String diet) {
        for (PlannedDiet plannedDiet : plannedDiets) {
            if (plannedDiet.getDate().equals(date)) {
                return false;
            }
        }
        PlannedDiet newPlannedDiet = new PlannedDiet(date, diet);
        plannedDiets.add(newPlannedDiet);
        return true;
    }

    /**
     * Calculate the total calories burned in the app.
     * @return The total calories burned from all running activities
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (RunningActivity runningActivity : runningActivities) {
            totalCalories += runningActivity.getCaloriesBurned();
        }
        return totalCalories;
    }

    /**
     * Compute the average number of repetitions across all exercises.
     * @return The average number of repetitions rounded to one decimal place
     */
    public double computeAverageRepetitions() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        double totalRepetitions = 0;
        for (RunningActivity runningActivity : runningActivities) {
            totalRepetitions += runningActivity.getRepetitions();
        }
        return Math.round((totalRepetitions / runningActivities.size()) * 10.0) / 10.0;
    }

    /**
     * Sum the distance covered across all running activities.
     * @return The total distance covered from all running activities
     */
    public double sumDistanceCovered() {
        double totalDistance = 0;
        for (RunningActivity runningActivity : runningActivities) {
            totalDistance += runningActivity.getDistance();
        }
        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities.
     * @return The average running speed rounded to one decimal place
     */
    public double calculateAverageRunningSpeed() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0;
        for (RunningActivity runningActivity : runningActivities) {
            totalSpeed += runningActivity.getRunningSpeed();
        }
        return Math.round((totalSpeed / runningActivities.size()) * 10.0) / 10.0;
    }
}

 class RunningActivity {
    private String date;
    private double runningSpeed;
    private double distance;
    private int duration;
    private double caloriesBurned;
    private int repetitions;

public RunningActivity() {
        this.repetitions = 1;
    }
    public RunningActivity(String date, double runningSpeed, double distance, int duration, double caloriesBurned) {
        this.date = date;
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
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

 class PlannedDiet {
    private String date;
    private String diet;

public PlannedDiet() {
    }
    public PlannedDiet(String date, String diet) {
        this.date = date;
        this.diet = diet;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDiet() {
        return diet;
    }

    public void setDiet(String diet) {
        this.diet = diet;
    }
}

 class Video {
    private String title;
    private String url;
    private List<String> thumbnailUrls;

public Video() {
    }
    public Video(String title, String url, List<String> thumbnailUrls) {
        this.title = title;
        this.url = url;
        this.thumbnailUrls = thumbnailUrls;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public List<String> getThumbnailUrls() {
        return thumbnailUrls;
    }

    public void setThumbnailUrls(List<String> thumbnailUrls) {
        this.thumbnailUrls = thumbnailUrls;
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:22:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
