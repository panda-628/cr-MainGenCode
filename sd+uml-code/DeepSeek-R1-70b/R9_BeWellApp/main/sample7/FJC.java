import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

class Exercise {
    private int repetitions;

    public Exercise() {
        this.repetitions = 0;
    }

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
    private Exercise exercise;

    public RunningActivity() {}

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

    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}

class Diet {
    // Placeholder for future attributes
}

class Video {
    // Placeholder for future attributes
}

class DayRecord {
    private LocalDate date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    public DayRecord() {
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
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

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    public BeWell() {
        this.mode = Mode.NORMAL;
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
    }

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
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

    public boolean addRunningActivity(LocalDate date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        Exercise exercise = new Exercise();
        exercise.setRepetitions(1);

        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setTime(time);
        activity.setCalories(calories);
        activity.setExercise(exercise);

        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecords.add(dayRecord);
        }

        dayRecord.getRunnings().add(activity);
        return true;
    }

    private DayRecord findDayRecord(LocalDate date) {
        for (DayRecord day : dayRecords) {
            if (day.getDate().equals(date)) {
                return day;
            }
        }
        return null;
    }

    public boolean addDiet(LocalDate date, Diet diet) {
        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecords.add(dayRecord);
        }

        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }

        dayRecord.setPlannedDiet(diet);
        return true;
    }

    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                total += activity.getCalories() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    public double findAverageRepetitions() {
        int count = 0;
        double sum = 0.0;

        for (DayRecord day : dayRecords) {
            for (Exercise exercise : day.getPlannedExercises()) {
                sum += exercise.getRepetitions();
                count++;
            }
            for (RunningActivity activity : day.getRunnings()) {
                sum += activity.getExercise().getRepetitions();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        double average = sum / count;
        average = Math.round(average * 10) / 10.0;
        return average;
    }

    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                total += activity.getDistance() * activity.getExercise().getRepetitions();
            }
        }
        return total;
    }

    public double findAverageRunningSpeed() {
        double sum = 0.0;
        int count = 0;

        for (DayRecord day : dayRecords) {
            for (RunningActivity activity : day.getRunnings()) {
                sum += activity.getSpeed();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        double average = sum / count;
        average = Math.round(average * 10) / 10.0;
        return average;
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:20:34
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
