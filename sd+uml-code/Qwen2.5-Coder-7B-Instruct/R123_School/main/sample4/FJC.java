import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a school that manages courses, sessions, and participants.
 */
 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Returns a list of all courses.
     * @return List of courses.
     */
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    /**
     * Returns a list of all sectors.
     * @return List of sectors.
     */
    public List<Sector> getSectors() {
        return Collections.unmodifiableList(sectors);
    }

    /**
     * Adds a new course to the school.
     * @param id Unique ID for the course.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(c -> c.getId().equalsIgnoreCase(id))) {
            return false;
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId ID of the course to assign.
     * @param sectorId ID of the sector to assign to.
     * @return List of courses after assignment.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream()
                .filter(c -> c.getId().equalsIgnoreCase(courseId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));
        Sector sector = sectors.stream()
                .filter(s -> s.getId().equalsIgnoreCase(sectorId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Sector not found"));

        // Remove course from current sector if it exists
        if (course.getSector() != null) {
            course.getSector().getCourses().remove(course);
        }

        // Assign course to new sector
        sector.getCourses().add(course);
        course.setSector(sector);

        return courses;
    }
}

/**
 * Represents a course with sessions and documents.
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
     * Returns the unique ID of the course.
     * @return Course ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns a list of all sessions for this course.
     * @return List of sessions.
     */
    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    /**
     * Returns the sector this course is assigned to.
     * @return Sector of the course.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector for this course.
     * @param s The sector to assign.
     */
    public void setSector(Sector s) {
        this.sector = s;
    }

    /**
     * Adds a session to the course.
     * @param date Date of the session.
     * @return Updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(s -> s.getDate().equals(date))) {
            return sessions;
        }
        sessions.add(new Session(date));
        return sessions;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date Date of the session to cancel.
     * @return true if the session was canceled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst()
                .orElse(null);
        if (session != null && session.getParticipants().isEmpty()) {
            sessions.remove(session);
            return true;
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
}

/**
 * Represents a session with participants and a trainer.
 */
 class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    /**
     * Returns the date of the session.
     * @return Date of the session.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Returns a list of all participants in this session.
     * @return List of participants.
     */
    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(registeredParticipants);
    }

    /**
     * Returns the trainer assigned to this session.
     * @return Trainer of the session.
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session.
     * @param t The trainer to assign.
     * @param today Date to check if the assignment is before the session date.
     * @return true if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (today.after(date)) {
            return false;
        }
        trainer = t;
        t.getTrainerSessions().add(this);
        return true;
    }

    /**
     * Replaces the trainer for this session.
     * @param newTrainer The new trainer to assign.
     * @param today Date to check if the replacement is before the session date.
     * @return true if the trainer was replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.after(date)) {
            return false;
        }
        if (trainer != null) {
            trainer.getTrainerSessions().remove(this);
        }
        newTrainer.getTrainerSessions().add(this);
        trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for this session.
     * @param p The participant to register.
     * @param today Date to check if the registration is before the session date.
     * @return true if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (today.after(date)) {
            return false;
        }
        if (!registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            p.getSessions().add(this);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sector that can contain courses.
 */
 class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    /**
     * Returns the unique ID of the sector.
     * @return Sector ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns a list of all courses in this sector.
     * @return List of courses.
     */
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }
}

/**
 * Represents a document related to a course.
 */
 class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the document.
     * @return Document name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name New name for the document.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a person who can be a participant or a trainer.
 */
abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    /**
     * Returns the unique ID of the person.
     * @return Person ID.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in a session.
 */
 class Participant extends Person {
    private List<Session> sessions = new ArrayList<>();

    public Participant(String id) {
        super(id);
    }

    /**
     * Returns a list of all sessions the participant is registered for.
     * @return List of sessions.
     */
    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }
}

/**
 * Represents a trainer in a session.
 */
 class Trainer extends Person {
    private boolean isContractor;
    private List<Session> trainerSessions = new ArrayList<>();

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    /**
     * Returns true if the trainer is a contractor, false otherwise.
     * @return Contractor status.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Sets the contractor status of the trainer.
     * @param flag New contractor status.
     */
    public void setContractor(boolean flag) {
        isContractor = flag;
    }

    /**
     * Returns a list of all sessions the trainer is assigned to.
     * @return List of sessions.
     */
    public List<Session> getTrainerSessions() {
        return Collections.unmodifiableList(trainerSessions);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:39:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
