import java.util.ArrayList;
import java.util.Date;
import java.util.List;

enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    public BeWell() {
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
    }

    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Add a new running activity on a specified date.
     * @param date The date of the running activity.
     * @param speed The speed of the run in km/h.
     * @param distance The distance covered in km.
     * @param time The time taken in seconds.
     * @param calories The calories burned during the run.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        
        for (DayRecord record : dayRecords) {
            if (record.getDate().equals(date)) {
                RunningActivity activity = new RunningActivity();
                activity.setSpeed(speed);
                activity.setDistance(distance);
                activity.setTime(time);
                activity.setCalories(calories);
                record.getRunnings().add(activity);
                return true;
            }
        }
        return false;
    }

    /**
     * Add a planned diet for a specified date.
     * @param date The date for the planned diet.
     * @param diet The Diet object to be added.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        for (DayRecord record : dayRecords) {
            if (record.getDate().equals(date)) {
                if (record.getPlannedDiet() == null) {
                    record.setPlannedDiet(diet);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Calculate the total calories burned in the app.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalCalories += activity.getCalories(); // calories are already in total form for each activity.
            }
        }
        return totalCalories;
    }

    /**
     * Compute the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int exerciseCount = 0;

        for (DayRecord record : dayRecords) {
            for (Exercise exercise : record.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
        }

        return exerciseCount == 0 ? 0.0 : Math.round((double) totalRepetitions / exerciseCount * 10.0) / 10.0;
    }

    /**
     * Sum the distance covered across all running activities.
     * @return The total distance covered in km.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;

        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalDistance += activity.getDistance();
            }
        }

        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities.
     * @return The average speed in km/h, rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;

        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalSpeed += activity.getSpeed();
                activityCount++;
            }
        }

        return activityCount == 0 ? 0.0 : Math.round((totalSpeed / activityCount) * 10.0) / 10.0;
    }
}

class Exercise {
    private int repetitions;

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
}

class Diet {
    // Attributes for diet can be added here based on future requirements.
}

class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    public DayRecord(Date date) {
        this.date = date;
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

class Video {
    // Attributes for video can be added here based on future requirements.
}
/*=== COMPILE LOG ===
2025-06-30 16:53:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
