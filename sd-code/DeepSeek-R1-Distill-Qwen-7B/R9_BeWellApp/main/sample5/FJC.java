package bewellapp;

import java.util.ArrayList;
import java.util.List;

 class Activity {
    private double speed;
    private double distance;
    private int repetitions;
    private double calories;

public Activity() {
    }
    public Activity(double speed, double distance, int repetitions, double calories) {
        this.speed = speed;
        this.distance = distance;
        this.repetitions = repetitions;
        this.calories = calories;
    }

    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public int getRepetitions() { return repetitions; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }

    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }
}

 class Diet {
    private String date;
    private String food;
    private double calories;

public Diet() {
    }
    public Diet(String date, String food, double calories) {
        this.date = date;
        this.food = food;
        this.calories = calories;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getFood() { return food; }
    public void setFood(String food) { this.food = food; }

    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }
}

 class App {
    private List<Activity> activities = new ArrayList<>();
    private List<Diet> diets = new ArrayList<>();

public App() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        Activity activity = new Activity(speed, distance, 1, calories);
        activities.add(activity);
        return true;
    }

    public double getTotalCaloriesBurned() {
        double total = 0;
        for (Activity activity : activities) {
            total += activity.getCalories() * activity.getRepetitions();
        }
        return total;
    }

    public double getAverageRepetitions() {
        if (activities.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Activity activity : activities) {
            sum += activity.getRepetitions();
        }
        return Math.round(sum / activities.size() * 10) / 10.0;
    }

    public double getTotalDistance() {
        double total = 0;
        for (Activity activity : activities) {
            total += activity.getDistance();
        }
        return total;
    }

    public double getAverageSpeed() {
        if (activities.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Activity activity : activities) {
            sum += activity.getSpeed();
        }
        return Math.round(sum / activities.size() * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:22:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
