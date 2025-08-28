import java.util.ArrayList;
import java.util.List;

 class Course {
    private String id;
    private String name;
    private List<Sector> sectors;
    private List<Session> sessions;
    private List<Document> documents;

public Course() {
        this.sectors = new ArrayList<>();
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id, String name) {
        this.id = id;
        this.name = name;
        this.sectors = new ArrayList<>();
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Sector> getSectors() { return sectors; }
    public List<Session> getSessions() { return sessions; }
    public List<Document> getDocuments() { return documents; }

    public void addCourse(String courseId) {
        if (isCourseAvailable(courseId)) {
            return;
        }
        // Implementation for adding a new course
    }

    public void removeCourse(String courseId) {
        // Implementation for removing a course
    }

    public void addDocument(String documentId) {
        // Implementation for adding a document
    }

    public void getDocuments() { return this.documents; }
}

 class Sector {
    private String id;
    private String name;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Course> getCourses() { return courses; }

    public void addSector(Course course) {
        this.courses.add(course);
    }

    public void removeSector(Course course) {
        // Implementation for removing a sector
    }

    public void assignSector(Course course, Sector newSector) {
        // Implementation for assigning a course to a new sector
    }

    public void getSectors() { return this.courses; }
}

 class Session {
    private String date;
    private Course course;
    private List<Trainer> trainers;
    private List<Participant> participants;
    private String price;

    public Session(String date, Course course) {
        this.date = date;
        this.course = course;
        this-trainedners = new ArrayList<>();
        this.participants = new ArrayList<>();
        this.price = null; // or set via method
    }

    public String getDate() { return date; }
    public Course getSessionCourse() { return course; }
    public List<Trainer> getTrainers() { return trainers; }
    public List<Participant> getParticipants() { return participants; }
    public String getPrice() { return price; }

    public void addSession(String date) {
        // Check if date is already present in course's sessions
        boolean existing = this.course.getSessions().stream()
                .anyMatch(s -> s.getDate().equals(date));
        if (existing) {
            return false;
        }
        // Implementation for adding a session
        return true;
    }

    public boolean removeSession() {
        // Check if session has participants
        if (participants.isEmpty()) {
            // Implementation for removing the session
            return true;
        } else {
            return false;
        }
    }

    public void addTrainer(Trainer trainer) {
        // Check if trainer is already present
        boolean existing = this.trainers.stream().anyMatch(t -> t.getId().equals(trainer.getId()));
        if (!existing) {
            this.trainers.add(trainer);
        }
    }

    public void addParticipant(Participant participant) {
        // Check if participant is already present
        boolean existing = this.participants.stream().anyMatch(p -> p.getId().equals(participant.getId()));
        if (!existing) {
            this.participants.add(participant);
        }
    }

    public boolean isAvailable() {
        return participants.isEmpty();
    }

    public boolean isAssignedTo(Course course) {
        return course.id.equals(course);
    }

    public List<Session> getAvailableSessions() {
        // Sort sessions by price
        List<Session> available = new ArrayList<>(this.sessions);
        available.sort(Comparator.comparingDouble(s -> s.getPrice()));
        return available;
    }
}

 class Trainer {
    private String id;
    private String name;

public Trainer() {
    }
    public Trainer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
}

 class Participant {
    private String id;
    private String name;

public Participant() {
    }
    public Participant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:9: 错误: 找不到符号
    private List<Document> documents;
                 ^
  符号:   类 Document
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:23: 错误: 找不到符号
    public List<Document> getDocuments() { return documents; }
                ^
  符号:   类 Document
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:26: 错误: 找不到符号
        if (isCourseAvailable(courseId)) {
            ^
  符号:   方法 isCourseAvailable(String)
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:40: 错误: 不兼容的类型: 意外的返回值
    public void getDocuments() { return this.documents; }
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:70: 错误: 不兼容的类型: 意外的返回值
    public void getSectors() { return this.courses; }
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:83: 错误: 找不到符号
        this-trainedners = new ArrayList<>();
             ^
  符号:   变量 trainedners
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:99: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:102: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:136: 错误: id 在 Course 中是 private 访问控制
        return course.id.equals(course);
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:141: 错误: 找不到符号
        List<Session> available = new ArrayList<>(this.sessions);
                                                      ^
  符号: 变量 sessions
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:142: 错误: 找不到符号
        available.sort(Comparator.comparingDouble(s -> s.getPrice()));
                       ^
  符号:   变量 Comparator
  位置: 类 Session
11 个错误
=== END COMPILE LOG ===*/
