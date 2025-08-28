import java.util.HashMap;
import java.util.Map;

 class RunActivity {
    private String date;
    private double speed;
    private double distance;
    private int duration;
    private int repetitions;
    private double calories;

public RunActivity() {
    }
    public RunActivity(String date, double speed, double distance, int duration, int repetitions, double calories) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.repetitions = repetitions;
        this.calories = calories;
    }

    public String getDate() {
        return date;
    }

    public double getSpeed() {
        return speed;
    }

    public double getDistance() {
        return distance;
    }

    public int getDuration() {
        return duration;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public double getCalories() {
        return calories;
    }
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

    public String getDate() {
        return date;
    }

    public String getFood() {
        return food;
    }

    public double getCalories() {
        return calories;
    }
}

 class User {
    private final Map<String, RunActivity> activitiesByDate = new HashMap<>();
    private final Map<String, Diet> dietByDate = new HashMap<>();

public User() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, int duration, int repetitions, double calories) {
        if (!isValidDate(date)) {
            return false;
        }
        if (activitiesByDate.containsKey(date)) {
            return false;
        }
        RunActivity activity = new RunActivity(date, speed, distance, duration, repetitions, calories);
        activitiesByDate.put(date, activity);
        return true;
    }

    public boolean addDiet(String date, String food, double calories) {
        if (!isValidDate(date)) {
            return false;
        }
        if (dietByDate.containsKey(date)) {
            return false;
        }
        Diet diet = new Diet(date, food, calories);
        dietByDate.put(date, diet);
        return true;
    }

    private boolean isValidDate(String date) {
        try {
            String[] parts = date.split("-");
            if (parts.length != 3) {
                return false;
            }
            String day = parts[0];
            String month = parts[1];
            String year = parts[2];
            return isDateValid(day, month, year);
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isDateValid(String day, String month, String year) {
        try {
            int dayInt = Integer.parseInt(day);
            int monthInt = Integer.parseInt(month);
            int yearInt = Integer.parseInt(year);
            java.util.Date date = java.util.DateImpl.newInstance();
            java.util.DateImpl Calendar calendar = date.get(Calendar.YEAR);
            calendar.set(Calendar.YEAR, yearInt);
            calendar.set(Calendar.MONTH, monthInt - 1);
            calendar.set(Calendar.DAY_OF_MONTH, dayInt);
            calendar.set(Calendar.HOUR_OF_DAY, 0);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public double calculateTotalCaloriesBurned() {
        double total = 0.0;
        for (RunActivity activity : activitiesByDate.values()) {
            total += activity.getCalories() * activity.getRepetitions();
        }
        return total;
    }

    public double computeAverageRepetitions() {
        if (activitiesByDate.size() == 0) {
            return 0.0;
        }
        int sum = 0;
        for (RunActivity activity : activitiesByDate.values()) {
            sum += activity.getRepetitions();
        }
        double avg = (double) sum / activitiesByDate.size();
        return Math.round(avg * 10) / 10.0;
    }

    public double sumDistance() {
        double total = 0.0;
        for (RunActivity activity : activitiesByDate.values()) {
            total += activity.getDistance() * activity.getRepetitions();
        }
        return total;
    }

    public double computeAverageSpeed() {
        if (activitiesByDate.size() == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (RunActivity activity : activitiesByDate.values()) {
            sum += activity.getSpeed();
        }
        double avg = sum / activitiesByDate.size();
        return Math.round(avg * 10) / 10.0;
    }
}

 interface JavadocComment {
    @Override
    public String getDocComment() throws Exception {
        return null;
    }
}

/**
 * @interface JavadocComment
 */
 interface JavadocCommentWithParameters {
    @Override
    public String getDocComment() throws Exception {
        return null;
    }
    @Param("paramName", "paramValue")
    public String getDocString() throws Exception {
        return null;
    }
}

/**
 * @interface JavadocComment
 */
 interface JavadocCommentWithParameters extends JavadocComment {
    @Param("paramName", "paramValue")
    public String getDocString() throws Exception {
        return null;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:07:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample3\src\FJC.java:119: 错误: 需要';'
            java.util.DateImpl Calendar calendar = date.get(Calendar.YEAR);
                                       ^
1 个错误
=== END COMPILE LOG ===*/
