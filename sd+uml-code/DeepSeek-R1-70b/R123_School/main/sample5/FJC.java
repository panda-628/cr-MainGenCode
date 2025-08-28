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
     * @param id The unique ID of the course.
     * @return true if the course was added successfully, false otherwise.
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
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign to.
     * @return true if successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        if (course == null) return false;

        Sector newSector = findSectorById(sectorId);
        if (newSector == null) {
            newSector = new Sector(sectorId);
            sectors.add(newSector);
        }

        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        newSector.addCourse(course);
        course.setSector(newSector);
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
        return new ArrayList<>(courses);
    }

    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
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
        return new ArrayList<>(documents);
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public List<Session> getSessions() {
        return new ArrayList<>(sessions);
    }

    /**
     * Adds a new session on the specified date if it doesn't already exist.
     * @param date The date of the session in "yyyy-MM-dd" format.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions;
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session on the specified date if it has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled, false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    sessions.remove(session);
                    return true;
                }
                return false;
            }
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
 * Represents a session with participants and a trainer.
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
        return new ArrayList<>(registeredParticipants);
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session if the current date is before the session date.
     * @param trainer The trainer to assign.
     * @param today The current date.
     * @return true if successful, false otherwise.
     */
    public boolean assignTrainer(Trainer trainer, Date today) {
        if (today.before(date)) {
            this.trainer = trainer;
            return true;
        }
        return false;
    }

    /**
     * Replaces the current trainer with a new one if the current date is before the session date.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return true if successful, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.before(date)) {
            this.trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant for this session if they are not already registered.
     * @param participant The participant to register.
     * @param today The current date.
     * @return true if successful, false otherwise.
     */
    public boolean registerParticipant(Participant participant, Date today) {
        if (today.before(date)) {
            for (Participant p : registeredParticipants) {
                if (p.getId().equals(participant.getId())) {
                    return false;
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
        return new ArrayList<>(courses);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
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
 * Abstract class representing a person with a unique ID.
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
2025-06-28 16:02:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
