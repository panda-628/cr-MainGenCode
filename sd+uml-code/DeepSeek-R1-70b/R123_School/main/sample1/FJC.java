import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a school that manages courses, sectors, and sessions.
 */
class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    /**
     * Adds a new course with the given unique ID.
     * @param id The unique identifier for the course.
     * @return True if the course was added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(course -> course.getId().equals(id))) {
            return false;
        }
        Course newCourse = new Course(id);
        this.courses.add(newCourse);
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector if necessary.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign to.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = this.courses.stream()
                .filter(c -> c.getId().equals(courseId))
                .findFirst()
                .orElse(null);

        if (course == null) {
            return false;
        }

        Sector targetSector = this.sectors.stream()
                .filter(s -> s.getId().equals(sectorId))
                .findFirst()
                .orElse(null);

        if (targetSector == null) {
            return false;
        }

        if (course.getSector() != null) {
            course.getSector().getCourses().remove(course);
        }
        targetSector.getCourses().add(course);
        course.setSector(targetSector);
        return true;
    }

    // Getters for testing purposes
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
    }
}

/**
 * Represents a course offered by the school.
 */
class Course {
    private String id;
    private List<Document> documents;
    private List<Session> sessions;
    private Sector sector;

    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
        this.sector = null;
    }

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return new ArrayList<>(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Adds a new session to the course on the specified date.
     * @param date The date of the session in "yyyy-MM-dd" format.
     * @return The updated list of sessions for the course.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return this.sessions;
        }
        Session newSession = new Session(date);
        this.sessions.add(newSession);
        return new ArrayList<>(sessions);
    }

    /**
     * Cancels a session on the specified date if no participants are registered.
     * @param date The date of the session to cancel.
     * @return True if the session was canceled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session sessionToRemove = this.sessions.stream()
                .filter(session -> session.getDate().equals(date))
                .findFirst()
                .orElse(null);

        if (sessionToRemove == null) {
            return false;
        }

        if (sessionToRemove.getParticipants().isEmpty()) {
            this.sessions.remove(sessionToRemove);
            return true;
        }
        return false;
    }

    public void addDocument(Document doc) {
        this.documents.add(doc);
    }

    public void removeDocument(Document doc) {
        this.documents.remove(doc);
    }
}

/**
 * Represents a session of a course.
 */
class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
        this.trainer = null;
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return new ArrayList<>(registeredParticipants);
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session if the current date is before the session's date.
     * @param trainer The trainer to assign.
     * @param today The current date.
     * @return True if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer trainer, Date today) {
        if (today.before(this.date)) {
            this.trainer = trainer;
            return true;
        }
        return false;
    }

    /**
     * Replaces the current trainer with a new one if the current date is before the session's date.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return True if the trainer was replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.before(this.date)) {
            this.trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant for this session if they are not already registered.
     * @param participant The participant to register.
     * @param today The current date.
     * @return True if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant participant, Date today) {
        if (today.before(this.date)) {
            if (!this.registeredParticipants.contains(participant)) {
                this.registeredParticipants.add(participant);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a sector to which courses can be assigned.
 */
class Sector {
    private String id;
    private List<Course> courses;

    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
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
 * Abstract base class for persons, including participants and trainers.
 */
abstract class Person {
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
2025-06-28 16:00:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
