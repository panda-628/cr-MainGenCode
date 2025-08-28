import java.util.*;

/**
 * Represents a school that manages courses, sectors, and participants.
 */
 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Retrieves the list of courses.
     * @return The list of courses in the school.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Retrieves the list of sectors.
     * @return The list of sectors in the school.
     */
    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course to the school.
     * @param id The unique ID of the course.
     * @return True if the course was added successfully; false if the ID is not unique.
     */
    public boolean addCourse(String id) {
        if (findCourseById(id) != null) {
            return false; // Course ID must be unique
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
            return false; // Course or sector not found
        }

        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.getCourses().remove(course); // Remove from current sector
        }

        sector.getCourses().add(course);
        course.setSector(sector);
        return true;
    }

    /**
     * Finds a course by its ID.
     * @param id The ID of the course to find.
     * @return The course if found; null otherwise.
     */
    private Course findCourseById(String id) {
        return courses.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    /**
     * Finds a sector by its ID.
     * @param id The ID of the sector to find.
     * @return The sector if found; null otherwise.
     */
    private Sector findSectorById(String id) {
        return sectors.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }
}

/**
 * Represents a course offered by the school.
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
     * Retrieves the course ID.
     * @return The unique ID of the course.
     */
    public String getId() {
        return id;
    }

    /**
     * Retrieves the list of sessions for the course.
     * @return The list of sessions.
     */
    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Retrieves the sector to which the course belongs.
     * @return The sector of the course.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector of the course.
     * @param sector The sector to assign to the course.
     */
    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Adds a session to the course.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(s -> s.getDate().equals(date))) {
            return sessions; // Session already exists for the given date
        }
        Session session = new Session(date);
        sessions.add(session);
        return sessions;
    }

    /**
     * Cancels a session if it has no registered participants.
     * @param date The date of the session to cancel.
     * @return True if the session was canceled; false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream().filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false; // Session not found or has participants
        }
        sessions.remove(session);
        return true;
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
}

/**
 * Represents a session of a course.
 */
 class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    /**
     * Retrieves the date of the session.
     * @return The session date.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Retrieves the list of registered participants.
     * @return The list of participants.
     */
    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    /**
     * Retrieves the trainer assigned to the session.
     * @return The trainer.
     */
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
            return false; // Cannot assign trainer to past sessions
        }
        this.trainer = trainer;
        return true;
    }

    /**
     * Replaces the current trainer with a new one.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return True if the trainer was replaced; false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false; // Cannot replace trainer for past sessions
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
            return false; // Cannot register for past sessions or duplicate participants
        }
        registeredParticipants.add(participant);
        return true;
    }
}

/**
 * Represents a sector in the school.
 */
 class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    /**
     * Retrieves the sector ID.
     * @return The unique ID of the sector.
     */
    public String getId() {
        return id;
    }

    /**
     * Retrieves the list of courses in the sector.
     * @return The list of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a document used in a course.
 */
 class Document {
    private String name;

    /**
     * Retrieves the name of the document.
     * @return The document name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The new name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract class representing a person.
 */
public abstract class Person {
    private String id;

    /**
     * Retrieves the person's ID.
     * @return The unique ID of the person.
     */
    public String getId() {
        return id;
    }

    protected Person(String id) {
        this.id = id;
    }
}

/**
 * Represents a participant in the school.
 */
 class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer in the school.
 */
 class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    /**
     * Checks if the trainer is a contractor.
     * @return True if the trainer is a contractor; false otherwise.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Sets whether the trainer is a contractor.
     * @param flag True if the trainer is a contractor; false otherwise.
     */
    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:31:20
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample14\src\FJC.java:305: 错误: 类 Person 是公共的, 应在名为 Person.java 的文件中声明
public abstract class Person {
                ^
1 个错误
=== END COMPILE LOG ===*/
