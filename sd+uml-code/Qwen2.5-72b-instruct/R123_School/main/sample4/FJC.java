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
        Course course = courses.stream().filter(c -> c.getId().equals(courseId)).findFirst().orElse(null);
        Sector sector = sectors.stream().filter(s -> s.getId().equals(sectorId)).findFirst().orElse(null);

        if (course == null || sector == null) {
            return false; // Course or sector not found
        }

        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.getCourses().remove(course); // Remove from current sector
        }

        course.setSector(sector);
        sector.getCourses().add(course); // Add to new sector
        return true;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }
}

/**
 * Represents a course with sessions, documents, and a sector.
 */
 class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();
    private List<Document> documents = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    /**
     * Adds a session to the course if no session exists on the same date.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return sessions; // Session already exists on this date
        }
        Session session = new Session(date);
        sessions.add(session);
        return sessions;
    }

    /**
     * Cancels a session if no participants are registered.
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
 * Represents a session of a course with a date, participants, and a trainer.
 */
 class Session {
    private Date date;
    private Trainer trainer;
    private List<Participant> registeredParticipants = new ArrayList<>();

    public Session(Date date) {
        this.date = date;
    }

    /**
     * Assigns a trainer to the session if the session date is in the future.
     * @param t The trainer to assign.
     * @param today The current date.
     * @return True if the trainer was assigned, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.before(today)) {
            return false; // Session date has passed
        }
        trainer = t;
        return true;
    }

    /**
     * Replaces the trainer for the session if the session date is in the future.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return True if the trainer was replaced, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false; // Session date has passed
        }
        trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for the session if not already registered.
     * @param p The participant to register.
     * @param today The current date.
     * @return True if the participant was registered, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.before(today) || registeredParticipants.contains(p)) {
            return false; // Session date has passed or participant already registered
        }
        registeredParticipants.add(p);
        return true;
    }

    public Date getDate() {
        return date;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public List<Participant> getParticipants() {
        return registeredParticipants;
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
 * Abstract base class for Person.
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
 * Represents a participant who can enroll in sessions.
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

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:31:26
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample9\src\FJC.java:231: 错误: 类 Person 是公共的, 应在名为 Person.java 的文件中声明
public abstract class Person {
                ^
1 个错误
=== END COMPILE LOG ===*/
