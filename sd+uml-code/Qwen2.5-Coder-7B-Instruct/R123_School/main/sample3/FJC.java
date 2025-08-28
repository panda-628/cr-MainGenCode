import java.util.*;

/**
 * Represents a school that manages courses, sectors, sessions, participants, and trainers.
 */
 class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    /**
     * Get the list of courses.
     * @return List of courses.
     */
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    /**
     * Get the list of sectors.
     * @return List of sectors.
     */
    public List<Sector> getSectors() {
        return Collections.unmodifiableList(sectors);
    }

    /**
     * Add a new course with a unique ID.
     * @param id Unique ID for the course.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(course -> course.getId().equalsIgnoreCase(id))) {
            return false;
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assign a course to a sector.
     * @param courseId Unique ID of the course.
     * @param sectorId Unique ID of the sector.
     * @return Updated list of courses.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream()
                .filter(c -> c.getId().equalsIgnoreCase(courseId))
                .findFirst()
                .orElse(null);
        if (course == null) {
            return Collections.emptyList();
        }

        Sector sector = sectors.stream()
                .filter(s -> s.getId().equalsIgnoreCase(sectorId))
                .findFirst()
                .orElse(null);
        if (sector == null) {
            return Collections.emptyList();
        }

        if (!course.getSector().getId().equalsIgnoreCase(sectorId)) {
            course.getSector().getCourses().remove(course);
            sector.getCourses().add(course);
            course.setSector(sector);
        }

        return courses;
    }
}

/**
 * Represents a course with sessions, documents, and a sector.
 */
 class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }

    /**
     * Get the unique ID of the course.
     * @return Unique ID of the course.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the list of sessions.
     * @return List of sessions.
     */
    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    /**
     * Get the sector associated with the course.
     * @return Sector associated with the course.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Set the sector associated with the course.
     * @param sector Sector to be associated with the course.
     */
    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Add a session on a specific date.
     * @param date Date of the session.
     * @return Updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return sessions;
        }
        sessions.add(new Session(date));
        return sessions;
    }

    /**
     * Cancel a session on a specific date.
     * @param date Date of the session to be cancelled.
     * @return true if the session is cancelled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst()
                .orElse(null);
        if (session == null) {
            return false;
        }
        if (session.getRegisteredParticipants().isEmpty()) {
            sessions.remove(session);
            return true;
        }
        return false;
    }

    /**
     * Add a document to the course.
     * @param doc Document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the course.
     * @param doc Document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

/**
 * Represents a session with a date, list of participants, and a trainer.
 */
 class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
    }

    /**
     * Get the date of the session.
     * @return Date of the session.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Get the list of registered participants.
     * @return List of registered participants.
     */
    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(registeredParticipants);
    }

    /**
     * Get the trainer leading the session.
     * @return Trainer leading the session.
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assign a trainer to the session.
     * @param t Trainer to be assigned.
     * @param today Current date.
     * @return true if the trainer is assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.before(today)) {
            return false;
        }
        trainer = t;
        return true;
    }

    /**
     * Replace the trainer leading the session.
     * @param newTrainer New trainer to be assigned.
     * @param today Current date.
     * @return true if the trainer is replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false;
        }
        trainer = newTrainer;
        return true;
    }

    /**
     * Register a participant for the session.
     * @param p Participant to be registered.
     * @param today Current date.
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
}

/**
 * Represents a sector with a unique ID.
 */
 class Sector {
    private String id;
    private List<Course> courses;

    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    /**
     * Get the unique ID of the sector.
     * @return Unique ID of the sector.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the list of courses in the sector.
     * @return List of courses in the sector.
     */
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }
}

/**
 * Represents a document with a name.
 */
 class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    /**
     * Get the name of the document.
     * @return Name of the document.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the document.
     * @param name New name of the document.
     */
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

    /**
     * Get the unique ID of the person.
     * @return Unique ID of the person.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant with a unique ID.
 */
 class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer with a unique ID and a contractor status.
 */
 class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    /**
     * Check if the trainer is a contractor.
     * @return true if the trainer is a contractor, false otherwise.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Set the contractor status of the trainer.
     * @param flag New contractor status.
     */
    public void setContractor(boolean flag) {
        isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:20:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample3\src\FJC.java:150: 错误: 找不到符号
        if (session.getRegisteredParticipants().isEmpty()) {
                   ^
  符号:   方法 getRegisteredParticipants()
  位置: 类型为Session的变量 session
1 个错误
=== END COMPILE LOG ===*/
