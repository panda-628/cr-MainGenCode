import java.util.*;

/**
 * Represents a school that manages courses, sectors, and participants.
 */
 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course with a unique ID.
     * @param id The unique ID of the course.
     * @return true if the course was successfully added, false otherwise.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(course -> course.getId().equals(id))) {
            return false; // Course ID already exists
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream().filter(c -> c.getId().equals(courseId)).findFirst().orElse(null);
        Sector sector = sectors.stream().filter(s -> s.getId().equals(sectorId)).findFirst().orElse(null);

        if (course == null || sector == null) {
            return false; // Course or sector not found
        }

        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course); // Remove from current sector
        }

        sector.addCourse(course); // Add to new sector
        course.setSector(sector);
        return true;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    public void addSector(Sector sector) {
        sectors.add(sector);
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

    /**
     * Adds a session to the course.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return sessions; // Session already exists for this date
        }
        Session session = new Session(this, date);
        sessions.add(session);
        return sessions;
    }

    /**
     * Cancels a session if it has no registered participants.
     * @param date The date of the session to cancel.
     * @return true if the session was successfully canceled, false otherwise.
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
}

/**
 * Represents a session within a course.
 */
 class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;
    private Course course;

    public Session(Course course, Date date) {
        this.course = course;
        this.date = date;
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to the session.
     * @param t The trainer to assign.
     * @param today The current date.
     * @return true if the trainer was successfully assigned, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.before(today)) {
            return false; // Session date has passed
        }
        this.trainer = t;
        return true;
    }

    /**
     * Replaces the current trainer with a new one.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return true if the trainer was successfully replaced, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false; // Session date has passed
        }
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for the session.
     * @param p The participant to register.
     * @param today The current date.
     * @return true if the participant was successfully registered, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.before(today) || registeredParticipants.contains(p)) {
            return false; // Session date has passed or participant already registered
        }
        registeredParticipants.add(p);
        return true;
    }
}

/**
 * Represents a sector that groups courses.
 */
 class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract base class for all people in the system.
 */
public abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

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
 * Represents a trainer who leads sessions.
 */
 class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:31:25
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample8\src\FJC.java:245: 错误: 类 Person 是公共的, 应在名为 Person.java 的文件中声明
public abstract class Person {
                ^
1 个错误
=== END COMPILE LOG ===*/
