import java.util.*;

/**
 * Represents a school that manages courses, sectors, sessions, participants, and trainers.
 */
 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course with a unique ID.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equalsIgnoreCase(id)) {
                return false;
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector. If the course is already in a sector, it is removed from the current sector.
     * @param courseId The ID of the course.
     * @param sectorId The ID of the sector.
     * @return The list of courses after assignment.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        if (course == null) {
            return courses;
        }
        Sector sector = findSectorById(sectorId);
        if (sector == null) {
            return courses;
        }

        if (course.getSector() != null) {
            course.getSector().getCourses().remove(course);
        }
        course.setSector(sector);
        sector.getCourses().add(course);
        return courses;
    }

    // Helper methods
    private Course findCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equalsIgnoreCase(id)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSectorById(String id) {
        for (Sector sector : sectors) {
            if (sector.getId().equalsIgnoreCase(id)) {
                return sector;
            }
        }
        return null;
    }

    // Getters and setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    public void setSectors(List<Sector> sectors) {
        this.sectors = sectors;
    }
}

/**
 * Represents a course with sessions, documents, and a sector.
 */
class Course {
    private String id;
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    /**
     * Adds a session to the course if it does not already exist on the same date.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions;
            }
        }
        sessions.add(new Session(date, this));
        return sessions;
    }

    /**
     * Cancels a session if it exists and has no registered participants.
     * @param date The date of the session to cancel.
     * @return true if the session is cancelled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Iterator<Session> iterator = sessions.iterator();
        while (iterator.hasNext()) {
            Session session = iterator.next();
            if (session.getDate().equals(date) && session.getRegisteredParticipants().isEmpty()) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a document to the course.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the course.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }
}

/**
 * Represents a session with a date, participants, and a trainer.
 */
class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date, Course course) {
        this.date = date;
        course.addSession(this);
    }

    /**
     * Assigns a trainer to the session if it has not started yet.
     * @param t The trainer to assign.
     * @param today The current date.
     * @return true if the trainer is assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.before(today)) {
            return false;
        }
        if (trainer != null) {
            trainer.setTrainer(null);
        }
        trainer = t;
        t.setTrainer(this);
        return true;
    }

    /**
     * Replaces the current trainer with a new one if the session has not started yet.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return true if the trainer is replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false;
        }
        if (trainer != null) {
            trainer.setTrainer(null);
        }
        trainer = newTrainer;
        newTrainer.setTrainer(this);
        return true;
    }

    /**
     * Registers a participant for the session if it has not started yet.
     * @param p The participant to register.
     * @param today The current date.
     * @return true if the participant is registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.before(today)) {
            return false;
        }
        if (!registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false;
    }

    // Getters and setters
    public Date getDate() {
        return date;
    }

    public List<Participant> getRegisteredParticipants() {
        return registeredParticipants;
    }

    public Trainer getTrainer() {
        return trainer;
    }
}

/**
 * Represents a sector which can contain courses.
 */
class Sector {
    private String id;

    public Sector(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() {
        return id;
    }
}

/**
 * Represents a document associated with a course.
 */
class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a person with a unique ID.
 */
abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in a session.
 */
class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer who can lead sessions.
 */
class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    /**
     * Checks if the trainer is a contractor.
     * @return true if the trainer is a contractor, false otherwise.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Sets whether the trainer is a contractor.
     * @param flag true if the trainer is a contractor, false otherwise.
     */
    public void setContractor(boolean flag) {
        isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:19:45
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample10\src\FJC.java:42: 错误: 找不到符号
            course.getSector().getCourses().remove(course);
                              ^
  符号:   方法 getCourses()
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample10\src\FJC.java:45: 错误: 找不到符号
        sector.getCourses().add(course);
              ^
  符号:   方法 getCourses()
  位置: 类型为Sector的变量 sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample10\src\FJC.java:175: 错误: 不兼容的类型: Session无法转换为Date
        course.addSession(this);
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample10\src\FJC.java:189: 错误: 找不到符号
            trainer.setTrainer(null);
                   ^
  符号:   方法 setTrainer(<空值>)
  位置: 类型为Trainer的变量 trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample10\src\FJC.java:192: 错误: 找不到符号
        t.setTrainer(this);
         ^
  符号:   方法 setTrainer(Session)
  位置: 类型为Trainer的变量 t
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample10\src\FJC.java:207: 错误: 找不到符号
            trainer.setTrainer(null);
                   ^
  符号:   方法 setTrainer(<空值>)
  位置: 类型为Trainer的变量 trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample10\src\FJC.java:210: 错误: 找不到符号
        newTrainer.setTrainer(this);
                  ^
  符号:   方法 setTrainer(Session)
  位置: 类型为Trainer的变量 newTrainer
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
7 个错误
=== END COMPILE LOG ===*/
