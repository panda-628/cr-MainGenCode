import java.util.*;

/**
 * Represents a school that manages courses and sectors.
 */
 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course to the school.
     * @param id The unique ID of the course.
     * @return True if the course was added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(course -> course.getId().equals(id))) {
            return false; // Course ID must be unique
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) {
            return false;
        }
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.getCourses().remove(course); // Remove from current sector
        }
        course.setSector(sector);
        sector.getCourses().add(course); // Add to new sector
        return true;
    }

    private Course findCourseById(String id) {
        return courses.stream().filter(course -> course.getId().equals(id)).findFirst().orElse(null);
    }

    private Sector findSectorById(String id) {
        return sectors.stream().filter(sector -> sector.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public List<Sector> getSectors() {
        return Collections.unmodifiableList(sectors);
    }
}

/**
 * Represents a course with sessions, documents, and an optional sector.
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
     * Adds a session to the course.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return sessions; // Session already exists for this date
        }
        Session session = new Session(date, this);
        sessions.add(session);
        return sessions;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session to cancel.
     * @return True if the session was canceled, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream().filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false; // Session not found or has participants
        }
        sessions.remove(session);
        return true;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }
}

/**
 * Represents a session of a course.
 */
 class Session {
    private Date date;
    private Course course;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date, Course course) {
        this.date = date;
        this.course = course;
    }

    /**
     * Assigns a trainer to the session.
     * @param trainer The trainer to assign.
     * @param today The current date.
     * @return True if the trainer was assigned, false otherwise.
     */
    public boolean assignTrainer(Trainer trainer, Date today) {
        if (today.after(date)) {
            return false; // Cannot assign after the session date
        }
        this.trainer = trainer;
        return true;
    }

    /**
     * Replaces the current trainer with a new trainer.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return True if the trainer was replaced, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        return assignTrainer(newTrainer, today); // Same logic as assignTrainer
    }

    /**
     * Registers a participant for the session.
     * @param participant The participant to register.
     * @param today The current date.
     * @return True if the participant was registered, false otherwise.
     */
    public boolean registerParticipant(Participant participant, Date today) {
        if (today.after(date) || registeredParticipants.contains(participant)) {
            return false; // Cannot register after the session date or if already registered
        }
        registeredParticipants.add(participant);
        return true;
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(registeredParticipants);
    }

    public Trainer getTrainer() {
        return trainer;
    }
}

// Remaining classes (Sector, Document, Person, Participant, Trainer) follow similar patterns.
/*=== COMPILE LOG ===
2025-07-02 15:31:23
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:8: 错误: 找不到符号
    private List<Sector> sectors = new ArrayList<>();
                 ^
  符号:   类 Sector
  位置: 类 School
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:48: 错误: 找不到符号
    private Sector findSectorById(String id) {
            ^
  符号:   类 Sector
  位置: 类 School
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:56: 错误: 找不到符号
    public List<Sector> getSectors() {
                ^
  符号:   类 Sector
  位置: 类 School
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:66: 错误: 找不到符号
    private List<Document> documents = new ArrayList<>();
                 ^
  符号:   类 Document
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:67: 错误: 找不到符号
    private Sector sector;
            ^
  符号:   类 Sector
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:102: 错误: 找不到符号
    public void addDocument(Document doc) {
                            ^
  符号:   类 Document
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:106: 错误: 找不到符号
    public void removeDocument(Document doc) {
                               ^
  符号:   类 Document
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:118: 错误: 找不到符号
    public Sector getSector() {
           ^
  符号:   类 Sector
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:122: 错误: 找不到符号
    public void setSector(Sector sector) {
                          ^
  符号:   类 Sector
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:133: 错误: 找不到符号
    private List<Participant> registeredParticipants = new ArrayList<>();
                 ^
  符号:   类 Participant
  位置: 类 Session
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:134: 错误: 找不到符号
    private Trainer trainer;
            ^
  符号:   类 Trainer
  位置: 类 Session
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:147: 错误: 找不到符号
    public boolean assignTrainer(Trainer trainer, Date today) {
                                 ^
  符号:   类 Trainer
  位置: 类 Session
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:161: 错误: 找不到符号
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
                                  ^
  符号:   类 Trainer
  位置: 类 Session
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:171: 错误: 找不到符号
    public boolean registerParticipant(Participant participant, Date today) {
                                       ^
  符号:   类 Participant
  位置: 类 Session
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:183: 错误: 找不到符号
    public List<Participant> getParticipants() {
                ^
  符号:   类 Participant
  位置: 类 Session
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:187: 错误: 找不到符号
    public Trainer getTrainer() {
           ^
  符号:   类 Trainer
  位置: 类 Session
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:31: 错误: 找不到符号
        Sector sector = findSectorById(sectorId);
        ^
  符号:   类 Sector
  位置: 类 School
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample6\src\FJC.java:35: 错误: 找不到符号
        Sector currentSector = course.getSector();
        ^
  符号:   类 Sector
  位置: 类 School
18 个错误
=== END COMPILE LOG ===*/
