import java.util.*;
import java.time.LocalDate;

/**
 * Represents a course with sessions, trainers, and documents.
 */
 class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions;
    private List<Document> documents;
    private List<Trainer> trainers;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
        this.trainers = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
        this.trainers = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        if (sector != null && this.sector != null) {
            this.sector.getCourses().remove(this);
        }
        this.sector = sector;
        if (sector != null) {
            sector.getCourses().add(this);
        }
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void addSession(Session session) {
        if (!sessions.contains(session)) {
            sessions.add(session);
            session.setCourse(this);
        }
    }

    public boolean removeSession(Session session) {
        if (sessions.remove(session)) {
            session.setCourse(null);
            return true;
        }
        return false;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
            document.setCourse(this);
        }
    }

    public boolean removeDocument(Document document) {
        if (documents.remove(document)) {
            document.setCourse(null);
            return true;
        }
        return false;
    }

    public List<Trainer> getTrainers() {
        return trainers;
    }

    public void addTrainer(Trainer trainer) {
        if (!trainers.contains(trainer)) {
            trainers.add(trainer);
            trainer.addCourse(this);
        }
    }

    public boolean removeTrainer(Trainer trainer) {
        if (trainers.remove(trainer)) {
            trainer.removeCourse(this);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sector with courses.
 */
 class Sector {
    private String id;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public boolean removeCourse(Course course) {
        if (courses.remove(course)) {
            return true;
        }
        return false;
    }
}

/**
 * Represents a session with a course, trainer, and participants.
 */
 class Session {
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(LocalDate date, Course course) {
        this.date = date;
        this.course = course;
        this.participants = new ArrayList<>();
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        if (course != null && this.course != null) {
            this.course.getSessions().remove(this);
        }
        this.course = course;
        if (course != null) {
            course.getSessions().add(this);
        }
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        if (trainer != null && this.trainer != null) {
            this.trainer.getSessions().remove(this);
        }
        this.trainer = trainer;
        if (trainer != null) {
            trainer.addSession(this);
        }
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void addParticipant(Participant participant) {
        if (!participants.contains(participant)) {
            participants.add(participant);
        }
    }

    public boolean removeParticipant(Participant participant) {
        if (participants.remove(participant)) {
            return true;
        }
        return false;
    }
}

/**
 * Represents a trainer with sessions.
 */
 class Trainer {
    private String id;
    private List<Session> sessions;

public Trainer() {
        this.sessions = new ArrayList<>();
    }
    public Trainer(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void addSession(Session session) {
        if (!sessions.contains(session)) {
            sessions.add(session);
        }
    }

    public boolean removeSession(Session session) {
        if (sessions.remove(session)) {
            return true;
        }
        return false;
    }
}

/**
 * Represents a participant with sessions.
 */
 class Participant {
    private String id;

public Participant() {
    }
    public Participant(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents a document with a course.
 */
 class Document {
    private String name;
    private Course course;

public Document() {
    }
    public Document(String name, Course course) {
        this.name = name;
        this.course = course;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        if (course != null && this.course != null) {
            this.course.getDocuments().remove(this);
        }
        this.course = course;
        if (course != null) {
            course.getDocuments().add(this);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:11:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample8\src\FJC.java:89: 错误: 找不到符号
            trainer.addCourse(this);
                   ^
  符号:   方法 addCourse(Course)
  位置: 类型为Trainer的变量 trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample8\src\FJC.java:95: 错误: 找不到符号
            trainer.removeCourse(this);
                   ^
  符号:   方法 removeCourse(Course)
  位置: 类型为Trainer的变量 trainer
2 个错误
=== END COMPILE LOG ===*/
