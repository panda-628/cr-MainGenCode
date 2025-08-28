package schoolmanagement;

import java.util.*;

 class Course {
    private String courseId;
    private String title;
    private String difficulty;
    private String description;
    private List<Sector> sectors;
    private Date enrolledDate;
    private List<Date> sessions;

public Course() {
        this.sectors = new ArrayList<>();
        this.enrolledDate = null;
        this.sessions = new ArrayList<>();
    }
    public Course(String courseId, String title, String difficulty, String description) {
        this.courseId = courseId;
        this.title = title;
        this.difficulty = difficulty;
        this.description = description;
        this.sectors = new ArrayList<>();
        this.enrolledDate = null;
        this.sessions = new ArrayList<>();
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    public void addSector(Sector sector) {
        this.sectors.add(sector);
    }

    public boolean addCourse(String courseId) {
        if (this.courseId != null && !isUniqueCourseId(courseId)) {
            return false;
        }
        Course existingCourse = new Course(courseId, null, null, null);
        if (this.courses.containsKey(courseId)) {
            existingCourse = this.courses.get(courseId);
        }
        if (existingCourse != null) {
            return false;
        }
        this.courses.put(courseId, existingCourse);
        return true;
    }

    // Similar methods for other operations...
}

 class Sector {
    private List<Course> courses;
    private String uniqueId;
    private Date created;
    private Date updated;
    private List<Course> courses;

    public Sector() {
        this.courses = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public void addCourse(Sector sector) {
        // Implementation
    }

    public boolean moveCourse(Course course, Sector newSector) {
        // Implementation
    }

    // Similar methods for other operations...
}

 class Session {
    private int sessionId;
    private String date;
    private String courseId;
    private List<Participant> participants;
    private String trainerId;
    private boolean isCanceled;

public Session() {
        this.isCanceled = false;
    }
    public Session(int sessionId, String date, String courseId, List<Participant> participants, String trainerId) {
        this.sessionId = sessionId;
        this.date = date;
        this.courseId = courseId;
        this.participants = participants;
        this.trainerId = trainerId;
        this.isCanceled = false;
    }

    // Similar methods for other operations...
}

 class Trainer {
    private String trainerId;
    private String name;
    private Date date;
    private boolean active;

public Trainer() {
        this.name = null;
        this.date = null;
        this.active = null;
    }
    public Trainer(String trainerId) {
        this.trainerId = trainerId;
        this.name = null;
        this.date = null;
        this.active = null;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }

    // Similar methods for other operations...
}

 class Participant {
    private String participantId;
    private String name;
    private Date dob;
    private boolean enrolled;

public Participant() {
        this.name = null;
        this.dob = null;
        this.enrolled = null;
    }
    public Participant(String participantId) {
        this.participantId = participantId;
        this.name = null;
        this.dob = null;
        this.enrolled = null;
    }

    public void setParticipantId(String participantId) {
        this.participantId = participantId;
    }

    // Similar methods for other operations...
}

 class Document {
    private String name;
    private String content;

public Document() {
        this.content = null;
    }
    public Document(String name) {
        this.name = name;
        this.content = null;
    }

    public void setContent(String content) {
        this.content = content;
    }

    // Similar methods for other operations...
}
/*=== COMPILE LOG ===
2025-06-29 17:32:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample3\src\FJC.java:87: 错误: 已在类 Sector中定义了变量 courses
    private List<Course> courses;
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample3\src\FJC.java:65: 错误: 找不到符号
        if (this.courseId != null && !isUniqueCourseId(courseId)) {
                                      ^
  符号:   方法 isUniqueCourseId(String)
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample3\src\FJC.java:69: 错误: 找不到符号
        if (this.courses.containsKey(courseId)) {
                ^
  符号: 变量 courses
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample3\src\FJC.java:70: 错误: 找不到符号
            existingCourse = this.courses.get(courseId);
                                 ^
  符号: 变量 courses
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample3\src\FJC.java:75: 错误: 找不到符号
        this.courses.put(courseId, existingCourse);
            ^
  符号: 变量 courses
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample3\src\FJC.java:155: 错误: 不兼容的类型: <空值>无法转换为boolean
        this.enrolled = null;
                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample3\src\FJC.java:135: 错误: 不兼容的类型: <空值>无法转换为boolean
        this.active = null;
                      ^
7 个错误
=== END COMPILE LOG ===*/
