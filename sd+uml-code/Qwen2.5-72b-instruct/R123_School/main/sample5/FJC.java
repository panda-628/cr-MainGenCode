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
     * @return True if the course was added successfully; false if the ID is not unique.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(course -> course.getId().equals(id))) {
            return false;
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return True if the assignment was successful; false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);

        if (course == null || sector == null) {
            return false;
        }

        // Remove course from its current sector (if any)
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.getCourses().remove(course);
        }

        // Assign course to the new sector
        course.setSector(sector);
        sector.getCourses().add(course);
        return true;
    }

    private Course findCourseById(String id) {
        return courses.stream().filter(course -> course.getId().equals(id)).findFirst().orElse(null);
    }

    private Sector findSectorById(String id) {
        return sectors.stream().filter(sector -> sector.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }
}

/**
 * Represents a course with sessions, documents, and an optional sector.
 */
 class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();
    private List<Document> documents = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Adds a session to the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return sessions; // No duplicate sessions allowed
        }
        Session session = new Session(date, this);
        sessions.add(session);
        return sessions;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session to cancel.
     * @return True if the session was canceled; false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream().filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false;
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
     * @param trainer The trainer to assign.
     * @param today The current date.
     * @return True if the trainer was assigned; false otherwise.
     */
    public boolean assignTrainer(Trainer trainer, Date today) {
        if (date.before(today)) {
            return false; // Cannot assign trainer after the session date
        }
        this.trainer = trainer;
        return true;
    }

    /**
     * Replaces the trainer for the session.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return True if the trainer was replaced; false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false; // Cannot replace trainer after the session date
        }
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for the session.
     * @param participant The participant to register.
     * @param today The current date.
     * @return True if the participant was registered; false otherwise.
     */
    public boolean registerParticipant(Participant participant, Date today) {
        if (date.before(today) || registeredParticipants.contains(participant)) {
            return false; // Cannot register after the session date or if already registered
        }
        registeredParticipants.add(participant);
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

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:31:13
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample10\src\FJC.java:243: 错误: 类 Person 是公共的, 应在名为 Person.java 的文件中声明
public abstract class Person {
                ^
1 个错误
=== END COMPILE LOG ===*/
