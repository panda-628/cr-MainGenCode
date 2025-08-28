import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the operational modes of the BeWell application.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Class representing the BeWell application.
 */
class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    public BeWell() {
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
        this.mode = Mode.NORMAL;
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
     * Adds a new running activity on a specified date.
     * @param date the date of the activity
     * @param speed running speed in km/h
     * @param distance distance covered in km
     * @param time duration of the activity in seconds
     * @param calories calories burned during the activity
     * @return true if the activity was added successfully, otherwise false
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = findOrCreateDayRecord(date);
        RunningActivity runningActivity = new RunningActivity(speed, distance, time, calories);
        dayRecord.addRunningActivity(runningActivity);
        return true;
    }

    /**
     * Adds a planned diet for a specified date.
     * @param date the date of the planned diet
     * @param diet the diet to be added
     * @return true if the diet was added successfully, otherwise false
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findOrCreateDayRecord(date);
        return dayRecord.addPlannedDiet(diet);
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return total calories burned
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord record : dayRecords) {
            totalCalories += record.calculateTotalCalories();
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return average number of repetitions
     */
    public double findAverageRepetitions() {
        double totalRepetitions = 0.0;
        int totalExercises = 0;

        for (DayRecord record : dayRecords) {
            for (Exercise exercise : record.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                totalExercises++;
            }
        }
        
        return totalExercises == 0 ? 0.0 : Math.round((totalRepetitions / totalExercises) * 10.0) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return total distance covered
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord record : dayRecords) {
            totalDistance += record.calculateTotalDistance();
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return average running speed
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;

        for (DayRecord record : dayRecords) {
            for (RunningActivity activity : record.getRunnings()) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }

        return totalActivities == 0 ? 0.0 : Math.round((totalSpeed / totalActivities) * 10.0) / 10.0;
    }

    // Helper method to find or create a DayRecord for a specific date
    private DayRecord findOrCreateDayRecord(Date date) {
        for (DayRecord record : dayRecords) {
            if (record.getDate().equals(date)) {
                return record;
            }
        }
        DayRecord newRecord = new DayRecord(date);
        dayRecords.add(newRecord);
        return newRecord;
    }
}

/**
 * Class representing an exercise.
 */
class Exercise {
    private int repetitions;

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Class representing a running activity.
 */
class RunningActivity {
    private double speed; // in km/h
    private double calories; // calories burnt
    private int time; // in seconds
    private double distance; // in km

    public RunningActivity(double speed, double distance, int time, double calories) {
        this.speed = speed;
        this.distance = distance;
        this.time = time;
        this.calories = calories;
    }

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

/**
 * Class representing a diet.
 */
class Diet {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Class representing a day's records of activities and diets.
 */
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

    /**
     * Adds a planned diet for the day.
     * @param diet the diet to be added
     * @return true if successfully added, otherwise false
     */
    public boolean addPlannedDiet(Diet diet) {
        if (this.plannedDiet == null) {
            this.plannedDiet = diet;
            return true;
        }
        return false; // Only one diet can be planned per day
    }

    /**
     * Adds a running activity to the day.
     * @param runningActivity the running activity to add
     */
    public void addRunningActivity(RunningActivity runningActivity) {
        this.runnings.add(runningActivity);
    }

    /**
     * Calculates the total calories burned from running activities for the day.
     * @return total calories burned
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (RunningActivity activity : runnings) {
            totalCalories += activity.getCalories();
        }
        return totalCalories;
    }

    /**
     * Calculates the total distance covered by running activities for the day.
     * @return total distance covered
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (RunningActivity activity : runnings) {
            totalDistance += activity.getDistance();
        }
        return totalDistance;
    }
}

/**
 * Class representing a video.
 */
class Video {
    // Attributes can be added if necessary based on future requirements
}
/*=== COMPILE LOG ===
2025-06-30 16:51:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
