import java.util.*;

/**
 * Represents a course with a unique ID, sessions, and associated documents.
 */
class Course {
    private String id;
    private Sector sector;
    private Set<Session> sessions = new HashSet<>();
    private Set<Document> documents = new HashSet<>();

public Course() {
    }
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

    public Set<Session> getSessions() {
        return Collections.unmodifiableSet(sessions);
    }

    public boolean addSession(Session session) {
        return sessions.add(session);
    }

    public boolean removeSession(Session session) {
        return sessions.remove(session);
    }

    public Set<Document> getDocuments() {
        return Collections.unmodifiableSet(documents);
    }

    public boolean addDocument(Document document) {
        return documents.add(document);
    }

    public boolean removeDocument(Document document) {
        return documents.remove(document);
    }
}

/**
 * Represents a sector with a unique ID and a list of courses.
 */
class Sector {
    private String id;
    private Set<Course> courses = new HashSet<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Set<Course> getCourses() {
        return Collections.unmodifiableSet(courses);
    }

    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    public boolean removeCourse(Course course) {
        return courses.remove(course);
    }
}

/**
 * Represents a session with a date, trainer, and participants.
 */
class Session {
    private String date;
    private Trainer trainer;
    private Set<Participant> participants = new HashSet<>();

public Session() {
    }
    public Session(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Set<Participant> getParticipants() {
        return Collections.unmodifiableSet(participants);
    }

    public boolean addParticipant(Participant participant) {
        return participants.add(participant);
    }

    public boolean removeParticipant(Participant participant) {
        return participants.remove(participant);
    }
}

/**
 * Represents a trainer with a unique ID.
 */
class Trainer {
    private String id;

public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

/**
 * Represents a participant with a unique ID.
 */
class Participant {
    private String id;

public Participant() {
    }
    public Participant(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

/**
 * Represents a document with a name.
 */
class Document {
    private String name;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

/**
 * Manages the school system.
 */
 class SchoolSystem {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();

    /**
     * Adds a new course with a unique ID.
     * @param courseId The unique ID of the course.
     * @return True if the course was added successfully; otherwise, false.
     */
public SchoolSystem() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false;
        }
        courses.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector if necessary.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return True if the assignment was successful; otherwise, false.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) {
            return false;
        }
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        course.setSector(sector);
        return sector.addCourse(course);
    }

    /**
     * Manages the session schedule of a course by adding or canceling sessions.
     * @param courseId The ID of the course.
     * @param action The action to perform ("add" or "cancel").
     * @param date The date of the session (format: yyyy-MM-dd).
     * @return The up-to-date list of sessions for the course.
     * @throws IllegalArgumentException If the action is invalid or the session cannot be canceled.
     */
    public List<String> manageSessionSchedule(String courseId, String action, String date) {
        Course course = courses.get(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found.");
        }
        switch (action.toLowerCase()) {
            case "add":
                for (Session session : course.getSessions()) {
                    if (session.getDate().equals(date)) {
                        throw new IllegalArgumentException("A session already exists on this date.");
                    }
                }
                Session newSession = new Session(date);
                course.addSession(newSession);
                break;
            case "cancel":
                Iterator<Session> iterator = course.getSessions().iterator();
                while (iterator.hasNext()) {
                    Session session = iterator.next();
                    if (session.getDate().equals(date)) {
                        if (!session.getParticipants().isEmpty()) {
                            throw new IllegalArgumentException("Cannot cancel a session with participants.");
                        }
                        course.removeSession(session);
                        break;
                    }
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid action.");
        }
        return course.getSessions().stream().map(Session::getDate).toList();
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @param trainerId The ID of the trainer.
     * @return True if the operation was successful; otherwise, false.
     */
    public boolean assignOrReplaceTrainer(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.get(trainerId);
        if (course == null || trainer == null) {
            return false;
        }
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                session.setTrainer(trainer);
                return true;
            }
        }
        return false;
    }

    /**
     * Registers a participant for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @param participantId The ID of the participant.
     * @return True if the participant was registered successfully; otherwise, false.
     */
    public boolean registerParticipant(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        Participant participant = participants.get(participantId);
        if (course == null || participant == null) {
            return false;
        }
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                if (session.getParticipants().contains(participant)) {
                    return false; // Duplicate enrollment
                }
                return session.addParticipant(participant);
            }
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:18:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
