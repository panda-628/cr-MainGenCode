<Your Java code here>

/**
 * Represents a running activity with its details.
 */
class RunningActivity {
    private String date;
    private double speed;
    private double distance;
    private int duration;
    private double caloriesBurnt;
    private int repetitions;

    public RunningActivity(String date, double speed, double distance, int duration, double caloriesBurnt) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurnt = caloriesBurnt;
        this.repetitions = 1;
    }

    // Getters and Setters
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }
    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public double getCaloriesBurnt() { return caloriesBurnt; }
    public void setCaloriesBurnt(double caloriesBurnt) { this.caloriesBurnt = caloriesBurnt; }
    public int getRepetitions() { return repetitions; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }
}

/**
 * Represents a planned diet for a specific date.
 */
class DietPlan {
    private String date;
    private String name;
    private String description;

    public DietPlan(String date, String name, String description) {
        this.date = date;
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

/**
 * Represents a specific date in the calendar with associated activities and diet plan.
 */
class CalendarDate {
    private String date;
    private List<RunningActivity> runningActivities;
    private DietPlan dietPlan;

    public CalendarDate(String date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
        this.dietPlan = null;
    }

    public List<RunningActivity> getRunningActivities() { return runningActivities; }
    public void setRunningActivities(List<RunningActivity> runningActivities) { this.runningActivities = runningActivities; }
    public DietPlan getDietPlan() { return dietPlan; }
    public void setDietPlan(DietPlan dietPlan) { this.dietPlan = dietPlan; }
}

/**
 * Main class managing the Bewell app functionality.
 */
 class BewellApp {
    private Map<String, CalendarDate> calendar;

    public BewellApp() {
        this.calendar = new HashMap<>();
    }

    /**
     * Adds a new running activity for the specified date if the input parameters are valid.
     * @param date The date of the activity in yyyy-MM-dd format
     * @param speed The running speed in km/h
     * @param distance The distance covered in km
     * @param duration The duration in seconds
     * @param caloriesBurnt The calories burned during the activity
     * @return true if the activity was added successfully, false otherwise
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurnt) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurnt < 0) {
            return false;
        }

        CalendarDate calendarDate = getCalendarDate(date);
        RunningActivity activity = new RunningActivity(date, speed, distance, duration, caloriesBurnt);
        calendarDate.getRunningActivities().add(activity);
        return true;
    }

    /**
     * Adds a planned diet for the specified date if no diet is already planned.
     * @param date The date in yyyy-MM-dd format
     * @param name The name of the diet plan
     * @param description The description of the diet plan
     * @return true if the diet was added successfully, false otherwise
     */
    public boolean addPlannedDiet(String date, String name, String description) {
        CalendarDate calendarDate = getCalendarDate(date);
        if (calendarDate.getDietPlan() != null) {
            return false;
        }
        DietPlan dietPlan = new DietPlan(date, name, description);
        calendarDate.setDietPlan(dietPlan);
        return true;
    }

    /**
     * Retrieves or creates a CalendarDate for the specified date.
     * @param date The date in yyyy-MM-dd format
     * @return The CalendarDate object for the specified date
     */
    private CalendarDate getCalendarDate(String date) {
        if (!calendar.containsKey(date)) {
            calendar.put(date, new CalendarDate(date));
        }
        return calendar.get(date);
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0 if there are no activities
     */
    public double calculateTotalCaloriesBurned() {
        double total = 0.0;
        for (CalendarDate date : calendar.values()) {
            for (RunningActivity activity : date.getRunningActivities()) {
                total += activity.getCaloriesBurnt() * activity.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions rounded to one decimal place, or 0.0 if no exercises exist
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int activityCount = 0;
        for (CalendarDate date : calendar.values()) {
            for (RunningActivity activity : date.getRunningActivities()) {
                totalRepetitions += activity.getRepetitions();
                activityCount++;
            }
        }
        if (activityCount == 0) {
            return 0.0;
        }
        return Math.round((totalRepetitions / (double) activityCount) * 10.0) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities, considering repetitions.
     * @return The total distance covered, or 0.0 if there are no activities
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (CalendarDate date : calendar.values()) {
            for (RunningActivity activity : date.getRunningActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average speed rounded to one decimal place, or 0.0 if there are no activities
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;
        for (CalendarDate date : calendar.values()) {
            for (RunningActivity activity : date.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                activityCount++;
            }
        }
        if (activityCount == 0) {
            return 0.0;
        }
        return Math.round((totalSpeed / activityCount) * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:56:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R9_BeWellApp_sample1\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
<Your Java code here>
^
1 个错误
=== END COMPILE LOG ===*/
