import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();

    // Helper methods to add entities
public School() {
    }
    public boolean addSector(String sectorId) {
        if (sectors.containsKey(sectorId)) return false;
        sectors.put(sectorId, new Sector(sectorId));
        return true;
    }

    public boolean addTrainer(String trainerId) {
        if (trainers.containsKey(trainerId)) return false;
        trainers.put(trainerId, new Trainer(trainerId));
        return true;
    }

    public boolean addParticipant(String participantId) {
        if (participants.containsKey(participantId)) return false;
        participants.put(participantId, new Participant(participantId));
        return true;
    }

    /**
     * Adds a new course to the school system.
     * @param courseId The unique identifier for the new course (case-sensitive).
     * @return true if the course was successfully added, false if a course with the same ID already exists.
     */
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) return false;
        courses.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector if applicable.
     * @param courseId The unique identifier of the course to assign.
     * @param sectorId The unique identifier of the target sector.
     * @return true if the operation was successful (both course and sector exist), false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) return false;

        // Remove from current sector if assigned
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }

        // Add to new sector
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }

    /**
     * Adds a session to a course on a specific date.
     * @param courseId The unique identifier of the course.
     * @param date The session date in "yyyy-MM-dd" format.
     * @return The updated list of sessions for the course (sorted by date), or null if the course doesn't exist.
     */
    public List<Session> addSessionToCourse(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null) return null;
        return course.addSession(date);
    }

    /**
     * Cancels a session of a course on a specific date.
     * @param courseId The unique identifier of the course.
     * @param date The session date in "yyyy-MM-dd" format.
     * @return true if the session was successfully canceled, false if the session has participants, doesn't exist, or the course doesn't exist.
     */
    public boolean cancelSession(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null) return false;
        return course.cancelSession(date);
    }

    /**
     * Assigns or replaces a trainer for a session before its start date.
     * @param courseId The unique identifier of the course.
     * @param date The session date in "yyyy-MM-dd" format.
     * @param trainerId The unique identifier of the trainer.
     * @return true if the assignment was successful (session exists, trainer exists, and current date is before session date), false otherwise.
     */
    public boolean assignTrainerToSession(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.get(trainerId);
        if (course == null || trainer == null) return false;
        return course.assignTrainerToSession(date, trainer);
    }

    /**
     * Registers a participant for a session.
     * @param participantId The unique identifier of the participant.
     * @param courseId The unique identifier of the course.
     * @param date The session date in "yyyy-MM-dd" format.
     * @return true if registration was successful (all entities exist and no duplicate enrollment), false otherwise.
     */
    public boolean registerParticipantForSession(String participantId, String courseId, String date) {
        Participant participant = participants.get(participantId);
        Course course = courses.get(courseId);
        if (participant == null || course == null) return false;
        return course.registerParticipantForSession(date, participant);
    }

    /**
     * Uploads a document to a course.
     * @param courseId The unique identifier of the course.
     * @param documentName The name of the document to upload.
     * @return true if the document was added (course exists), false otherwise.
     */
    public boolean uploadDocumentToCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) return false;
        return course.addDocument(documentName);
    }

    /**
     * Deletes a document from a course.
     * @param courseId The unique identifier of the course.
     * @param documentName The name of the document to delete.
     * @return true if the document was removed (course exists and document existed), false otherwise.
     */
    public boolean deleteDocumentFromCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) return false;
        return course.removeDocument(documentName);
    }
}

class Course {
    private String id;
    private Sector sector;
    private TreeMap<LocalDate, Session> sessions = new TreeMap<>();
    private Set<String> documents = new HashSet<>();

public Course() {
    }
    public Course(String id) {
        this.id = id;
    }

    public List<Session> addSession(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        if (sessions.containsKey(date)) {
            return getSessionsList(); // Return current list without adding duplicate
        }

        Session session = new Session(date);
        session.setCourse(this);
        sessions.put(date, session);
        return getSessionsList();
    }

    public boolean cancelSession(String dateString) {
        LocalDate date = LocalDate.parse(dateString);
        Session session = sessions.get(date);
        if (session == null || !session.getParticipants().isEmpty()) return false;
        
        sessions.remove(date);
        session.setCourse(null);
        return true;
    }

    public boolean assignTrainerToSession(String dateString, Trainer trainer) {
        LocalDate date = LocalDate.parse(dateString);
        Session session = sessions.get(date);
        if (session == null || !LocalDate.now().isBefore(date)) return false;
        
        session.setTrainer(trainer);
        return true;
    }

    public boolean registerParticipantForSession(String dateString, Participant participant) {
        LocalDate date = LocalDate.parse(dateString);
        Session session = sessions.get(date);
        if (session == null) return false;
        return session.addParticipant(participant);
    }

    public boolean addDocument(String documentName) {
        return documents.add(documentName);
    }

    public boolean removeDocument(String documentName) {
        return documents.remove(documentName);
    }

    private List<Session> getSessionsList() {
        return new ArrayList<>(sessions.values());
    }

    // Getters and setters
    public String getId() { return id; }
    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
    public Set<String> getDocuments() { return documents; }
}

class Session {
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private Set<Participant> participants = new HashSet<>();

public Session() {
    }
    public Session(LocalDate date) {
        this.date = date;
    }

    public boolean addParticipant(Participant participant) {
        return participants.add(participant);
    }

    // Getters and setters
    public LocalDate getDate() { return date; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }
    public Set<Participant> getParticipants() { return participants; }
}

class Sector {
    private String id;
    private Set<Course> courses = new HashSet<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    // Getters and setters
    public String getId() { return id; }
    public Set<Course> getCourses() { return courses; }
}

class Trainer {
    private String id;

public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    public String getId() { return id; }
}

class Participant {
    private String id;

public Participant() {
    }
    public Participant(String id) {
        this.id = id;
    }

    public String getId() { return id; }
}
/*=== COMPILE LOG ===
2025-06-30 22:22:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
