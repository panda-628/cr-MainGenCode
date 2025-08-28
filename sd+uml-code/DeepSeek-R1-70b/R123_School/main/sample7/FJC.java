import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a school that manages courses, sessions, participants, and trainers.
 */
class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    /**
     * Adds a new course to the school if it doesn't already exist.
     * @param id The unique ID of the course
     * @return true if the course was added successfully, false otherwise
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false;
            }
        }
        Course newCourse = new Course(id);
        courses.add(newCourse);
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector if necessary.
     * @param courseId The ID of the course to assign
     * @param sectorId The ID of the sector to assign to
     * @return true if the assignment was successful, false otherwise
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);

        if (course == null || sector == null) {
            return false;
        }

        if (course.getSector() != null) {
            course.getSector().getCourses().remove(course);
            course.setSector(null);
        }

        sector.getCourses().add(course);
        course.setSector(sector);
        return true;
    }

    private Course findCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSectorById(String id) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(id)) {
                return sector;
            }
        }
        return null;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }
}

/**
 * Represents a course with sessions, documents, and sector assignment.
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

    public String getId() {
        return id;
    }

    public List<Document> getDocuments() {
        return documents;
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
     * Adds a new session to the course on the specified date.
     * @param date The date of the new session
     * @return The updated list of sessions
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session already exists
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session on the specified date if it has no participants.
     * @param date The date of the session to cancel
     * @return true if the session was canceled, false otherwise
     */
    public boolean cancelSession(Date date) {
        Session sessionToRemove = null;
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                sessionToRemove = session;
                break;
            }
        }
        if (sessionToRemove != null && sessionToRemove.getParticipants().isEmpty()) {
            sessions.remove(sessionToRemove);
            return true;
        }
        return false;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

/**
 * Represents a session with a specific date, participants, and trainer.
 */
class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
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
     * Assigns a trainer to this session if it's before the session date.
     * @param newTrainer The trainer to assign
     * @param today The current date
     * @return true if assignment was successful, false otherwise
     */
    public boolean assignTrainer(Trainer newTrainer, Date today) {
        if (today.before(date)) {
            this.trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Replaces the current trainer with a new one if it's before the session date.
     * @param newTrainer The new trainer to assign
     * @param today The current date
     * @return true if replacement was successful, false otherwise
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.before(date) && !newTrainer.getId().equals(trainer.getId())) {
            this.trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant for this session if they're not already registered.
     * @param participant The participant to register
     * @param today The current date
     * @return true if registration was successful, false otherwise
     */
    public boolean registerParticipant(Participant participant, Date today) {
        if (today.before(date)) {
            for (Participant p : registeredParticipants) {
                if (p.getId().equals(participant.getId())) {
                    return false; // Already registered
                }
            }
            registeredParticipants.add(participant);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sector that can contain multiple courses.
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
        return courses;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract base class for all persons (participants and trainers).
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
 * Represents a participant who can register for sessions.
 */
class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer who can lead sessions. Can be a contractor.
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
2025-06-28 16:04:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
