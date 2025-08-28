packagebewellapp;

importjava.util.ArrayList;
importjava.util.List;

// Domain model classes
classBeWell {
    privateMode mode;
    privateList<DayRecord> dayRecords;
    privateList<Video> videos;

    publicBeWell(Mode mode, List<DayRecord> dayRecords, List<Video> videos) {
        this.mode = mode;
        this.dayRecords = dayRecords;
        this.videos = videos;
    }

    publicMode getMode() {
        returnmode;
    }

    publicvoid setMode(Mode mode) {
        mode = mode;
    }

    publicList<DayRecord> getDayRecords() {
        return dayRecords;
    }

    publicvoid setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    publicList<Video> getVideos() {
        return videos;
    }

    publicvoid setVideos(List<Video> videos) {
        this.videos = videos;
    }
}

classVideo {
    privateString id;
    privateString title;
    privateString category;

    publicVideo(String id, String title, String category) {
        this.id = id;
        this.title = title;
        this.category = category;
    }

    publicString getId() {
        returnid;
    }

    publicString getTitle() {
        returntitle;
    }

    publicString getCategory() {
        returncategory;
    }

    publicvoid setId(String id) {
        this.id = id;
    }

    publicvoid setTitle(String title) {
        this.title = title;
    }

    publicvoid setCategory(String category) {
        this.category = category;
    }
}

classDayRecord {
    privateDate date;
    privateList<Exercise> plannedExercises;
    privateDiet plannedDiet;
    privateList<RunningActivity> runnings;

    publicDayRecord(Date date, List<Exercise> plannedExercises, Diet plannedDiet, List<RunningActivity> runnings) {
        this.date = date;
        this.plannedExercises = plannedExercises;
        this.plannedDiet = plannedDiet;
        this.runnings = runnings;
    }

    publicDate getDate() {
        returndate;
    }

    publicvoid setDate(Date date) {
        this.date = date;
    }

    publicList<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    publicvoid setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    publicDiet getPlannedDiet() {
        return plannedDiet;
    }

    publicvoid setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    publicList<RunningActivity> getRunnings() {
        return runnings;
    }

    publicvoid setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

classExercise {
    privateInteger repetitions;
    publicvoid setRepetitions(Integer repetitions) {
        this.repetitions = repetitions;
    }

    publicInteger getRepetitions() {
        return repetitions;
    }
}

classRunningActivity {
    privateDouble speed;
    privateDouble calories;
    privateInteger time;
    privateDouble distance;
    privateExercise exercise;

    publicRunningActivity(double speed, double calories, Integer time, double distance, Exercise exercise) {
        this.speed = speed;
        this.calories = calories;
        this.time = time;
        this.distance = distance;
        this.exercise = exercise;
    }

    publicvoid setSpeed(double speed) {
        this.speed = speed;
    }

    publicvoid setCalories(double calories) {
        this.calories = calories;
    }

    publicvoid setTime(Integer time) {
        this.time = time;
    }

    publicvoid setDistance(double distance) {
        this.distance = distance;
    }

    publicvoid setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    publicDouble getSpeed() {
        return speed;
    }

    publicDouble getCalories() {
        return calories;
    }

    publicInteger getTime() {
        return time;
    }

    publicDouble getDistance() {
        return distance;
    }

    publicExercise getExercise() {
        return exercise;
    }

    publicvoid setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}

classDiet {
    privateInteger totalCalories;
    privateInteger totalProtein;
    privateInteger totalFats;
    privateInteger totalCarbs;

    publicDiet() {
        this.totalCalories = 0;
        this.totalProtein = 0;
        this.totalFats = 0;
        this.totalCarbs = 0;
    }

    publicvoid setTotalCalories(Integer totalCalories) {
        this.totalCalories = totalCalories;
    }

    publicvoid setTotalProtein(Integer totalProtein) {
        this.totalProtein = totalProtein;
    }

    publicvoid setTotalFats(Integer totalFats) {
        this.totalFats = totalFats;
    }

    publicvoid setTotalCarbs(Integer totalCarbs) {
        this.totalCarbs = totalCarbs;
    }

    publicInteger getTotalCalories() {
        return totalCalories;
    }

    publicInteger getTotalProtein() {
        return totalProtein;
    }

    publicInteger getTotalFats() {
        return totalFats;
    }

    publicInteger getTotalCarbs() {
        return totalCarbs;
    }
}

// Computational requirements classes
classAddRunningActivity {
    privateString activityName;
    privateString activityType;
    privateString activityDate;
    privateString activityNotes;

    publicAddRunningActivity(String activityName, String activityType, String activityDate, String activityNotes) {
        this.activityName = activityName;
        this.activityType = activityType;
        this.activityDate = activityDate;
        this.activityNotes = activityNotes;
    }

    publicString getActivityName() {
        return activityName;
    }

    publicString getActivityType() {
        return activityType;
    }

    publicString getActivityDate() {
        return activityDate;
    }

    publicString getActivityNotes() {
        return activityNotes;
    }

    publicvoid setActivityName(String activityName) {
        this.activityName = activityName;
    }

    publicvoid setActivityType(String activityType) {
        this.activityType = activityType;
    }

    publicvoid setActivityDate(String activityDate) {
        this.activityDate = activityDate;
    }

    publicvoid setActivityNotes(String activityNotes) {
        this.activityNotes = activityNotes;
    }
}

classAddDiet {
    privateString dietName;
    privateString dietDescription;
    privateString dietIngredients;
    privateString dietInstructions;

    publicAddDiet(String dietName, String dietDescription, String dietIngredients, String dietInstructions) {
        this.dietName = dietName;
        this.dietDescription = dietDescription;
        this.dietIngredients = dietIngredients;
        this.dietInstructions = dietInstructions;
    }

    publicString getDietName() {
        return dietName;
    }

    publicString getDietDescription() {
        return dietDescription;
    }

    publicString getDietIngredients() {
        return dietIngredients;
    }

    publicString getDietInstructions() {
        return dietInstructions;
    }

    publicvoid setDietName(String dietName) {
        this.dietName = dietName;
    }

    publicvoid setDietDescription(String dietDescription) {
        this.dietDescription = dietDescription;
    }

    publicvoid setDietIngredients(String dietIngredients) {
        this.dietIngredients = dietIngredients;
    }

    publicvoid setDietInstructions(String dietInstructions) {
        this.dietInstructions = dietInstructions;
    }
}

// BeWell class methods
public BeWell addRunningActivity(String activityName, String activityType, String activityDate, String activityNotes) throws Exception {
    if (activityName == null || activityName.isEmpty() || activityType == null || activityType.isEmpty() || activityDate == null || activityDate.isEmpty() || activityNotes == null || activityNotes.isEmpty()) {
        throw new Exception("All fields are required");
    }

    RunningActivity activity = new RunningActivity(
        speed, calories, time, distance, exercise
    );

    DayRecord dayRecord = getDayRecords().stream()
        .filter(d -> d.getDate().equals(activityDate))
        .findFirst();

    if (dayRecord == null) {
        throw new Exception("Activity date not found in any day record");
    }

    dayRecord.runnings.add(activity);

    return true;
}

public void addDiet(String dietName, String dietDescription, String dietIngredients, String dietInstructions) throws Exception {
    if (dietName == null || dietName.isEmpty() || dietDescription == null || dietDescription.isEmpty() || dietIngredients == null || dietIngredients.isEmpty() || dietInstructions == null || dietInstructions.isEmpty()) {
        throw new Exception("All fields are required");
    }

    Diet diet = new Diet();
    diet.setDietName(dietName);
    diet.setDietDescription(dietDescription);
    diet.setDietIngredients(dietIngredients);
    diet.setDietInstructions(dietInstructions);

    DayRecord dayRecord = getDayRecords().stream()
        .filter(d -> d.getDate().equals(activityDate)) // Assuming activityDate is used here
        .findFirst();

    if (dayRecord == null) {
        throw new Exception("Activity date not found in any day record");
    }

    dayRecord.setPlannedDiet(diet);

    return true;
}

public double calculateTotalCalories() throws Exception {
    double total = 0.0;
    for (Exercise exercise : getPlannedExercises().stream().filter(e -> e.getRepetitions() > 0).mapToDouble(e -> e.calories * e.repetitions).sum()) {
        total += calories;
    }

    if (total == 0) {
        return 0.0;
    }

    return total;
}

public double findAverageRepetitions() throws Exception {
    int sum = 0;
    int count = 0;
    for (Exercise exercise : getPlannedExercises().stream().filter(e -> e.getRepetitions() > 0).mapToInt(e -> e.repetitions).sum()) {
        sum += e.repetitions;
        count++;
    }

    if (count == 0) {
        return 0.0;
    }

    return Math.round((double) sum / count);
}

public double calculateTotalDistance() throws Exception {
    double total = 0.0;
    for (RunningActivity activity : getRunnings().stream().mapToDouble(activity -> activity.distance * activity.repetitions).sum()) {
        total += activity.distance * activity.repetitions;
    }

    if (total == 0) {
        return 0.0;
    }

    return total;
}

public double findAverageRunningSpeed() throws Exception {
    int sum = 0;
    int count = 0;
    for (RunningActivity activity : getRunnings().stream().filter(activity -> activity.speed > 0).mapToInt(activity -> activity.speed).sum()) {
        sum += activity.speed;
        count++;
    }

    if (count == 0) {
        return 0.0;
    }

    return Math.round((double) sum / count);
}
}
/*=== COMPILE LOG ===
2025-06-29 03:19:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
packagebewellapp;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:3: 错误: 需要 class、interface、enum 或 record
importjava.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:4: 错误: 需要 class、interface、enum 或 record
importjava.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:7: 错误: 需要 class、interface、enum 或 record
classBeWell {
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:9: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
    privateList<DayRecord> dayRecords;
    ^
  （请使用 --enable-preview 以启用 隐式声明的类）
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:12: 错误: 需要 class、interface、enum 或 record
    publicBeWell(Mode mode, List<DayRecord> dayRecords, List<Video> videos) {
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:14: 错误: 需要 class、interface、enum 或 record
        this.dayRecords = dayRecords;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:15: 错误: 需要 class、interface、enum 或 record
        this.videos = videos;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:16: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:20: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:24: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:28: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:32: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:36: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:40: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:48: 错误: 需要 class、interface、enum 或 record
    publicVideo(String id, String title, String category) {
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:50: 错误: 需要 class、interface、enum 或 record
        this.title = title;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:51: 错误: 需要 class、interface、enum 或 record
        this.category = category;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:52: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:56: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:60: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:64: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:68: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:72: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:76: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:85: 错误: 需要 class、interface、enum 或 record
    publicDayRecord(Date date, List<Exercise> plannedExercises, Diet plannedDiet, List<RunningActivity> runnings) {
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:87: 错误: 需要 class、interface、enum 或 record
        this.plannedExercises = plannedExercises;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:88: 错误: 需要 class、interface、enum 或 record
        this.plannedDiet = plannedDiet;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:89: 错误: 需要 class、interface、enum 或 record
        this.runnings = runnings;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:90: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:94: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:98: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:102: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:106: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:110: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:114: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:118: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:122: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:134: 错误: 需要 class、interface、enum 或 record
}
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:143: 错误: 需要 class、interface、enum 或 record
    publicRunningActivity(double speed, double calories, Integer time, double distance, Exercise exercise) {
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:145: 错误: 需要 class、interface、enum 或 record
        this.calories = calories;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:146: 错误: 需要 class、interface、enum 或 record
        this.time = time;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:147: 错误: 需要 class、interface、enum 或 record
        this.distance = distance;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:148: 错误: 需要 class、interface、enum 或 record
        this.exercise = exercise;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:149: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:153: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:157: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:161: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:165: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:169: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:173: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:177: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:181: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:185: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:189: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:193: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:202: 错误: 需要 class、interface、enum 或 record
    publicDiet() {
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:204: 错误: 需要 class、interface、enum 或 record
        this.totalProtein = 0;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:205: 错误: 需要 class、interface、enum 或 record
        this.totalFats = 0;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:206: 错误: 需要 class、interface、enum 或 record
        this.totalCarbs = 0;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:207: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:211: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:215: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:219: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:223: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:227: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:231: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:235: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:239: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:249: 错误: 需要 class、interface、enum 或 record
    publicAddRunningActivity(String activityName, String activityType, String activityDate, String activityNotes) {
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:251: 错误: 需要 class、interface、enum 或 record
        this.activityType = activityType;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:252: 错误: 需要 class、interface、enum 或 record
        this.activityDate = activityDate;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:253: 错误: 需要 class、interface、enum 或 record
        this.activityNotes = activityNotes;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:254: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:258: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:262: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:266: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:270: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:274: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:278: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:282: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:286: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:295: 错误: 需要 class、interface、enum 或 record
    publicAddDiet(String dietName, String dietDescription, String dietIngredients, String dietInstructions) {
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:297: 错误: 需要 class、interface、enum 或 record
        this.dietDescription = dietDescription;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:298: 错误: 需要 class、interface、enum 或 record
        this.dietIngredients = dietIngredients;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:299: 错误: 需要 class、interface、enum 或 record
        this.dietInstructions = dietInstructions;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:300: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:304: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:308: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:312: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:316: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:320: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:324: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:328: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:332: 错误: 需要 class、interface、enum 或 record
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R9_BeWellApp_sample4\src\FJC.java:437: 错误: 需要 class、interface、enum 或 record
}
^
96 个错误
=== END COMPILE LOG ===*/
