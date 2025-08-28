import java.time.LocalDate;
import java.util.*;

/**
 * Represents a sector in the school system.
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

    public void setId(String id) {
        this.id = id;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    /**
     * Adds a course to this sector.
     * @param course The course to add
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from this sector.
     * @param course The course to remove
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a course in the school system.
 */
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public TreeMap<LocalDate, Session> getSessions() {
        return sessions;
    }

    public void setSessions(TreeMap<LocalDate, Session> sessions) {
        this.sessions = sessions;
    }

    public Set<String> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<String> documents) {
        this.documents = documents;
    }

    /**
     * Adds a session to this course on a specific date.
     * @param date The date of the session
     * @return true if added successfully, false if session already exists
     */
    public boolean addSession(LocalDate date) {
        if (sessions.containsKey(date)) {
            return false;
        }
        sessions.put(date, new Session(date, this));
        return true;
    }

    /**
     * Removes a session from this course.
     * @param date The date of the session to remove
     * @return true if removed successfully, false if session doesn't exist
     */
    public boolean removeSession(LocalDate date) {
        return sessions.remove(date) != null;
    }

    /**
     * Gets a session by date.
     * @param date The date of the session
     * @return The session or null if not found
     */
    public Session getSessionByDate(LocalDate date) {
        return sessions.get(date);
    }

    /**
     * Gets all sessions in chronological order.
     * @return List of sessions sorted by date
     */
    public List<Session> getSessionsList() {
        return new ArrayList<>(sessions.values());
    }

    /**
     * Adds a document to this course.
     * @param documentName Name of the document
     * @return true if added, false if already exists
     */
    public boolean addDocument(String documentName) {
        return documents.add(documentName);
    }

    /**
     * Removes a document from this course.
     * @param documentName Name of the document
     * @return true if removed, false if doesn't exist
     */
    public boolean removeDocument(String documentName) {
        return documents.remove(documentName);
    }
}

/**
 * Represents a training session.
 */
 class Session {
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private Set<Participant> participants = new HashSet<>();

public Session() {
    }
    public Session(LocalDate date, Course course) {
        this.date = date;
        this.course = course;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Set<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(Set<Participant> participants) {
        this.participants = participants;
    }

    /**
     * Adds a participant to this session.
     * @param participant Participant to add
     * @return true if added, false if duplicate
     */
    public boolean addParticipant(Participant participant) {
        return participants.add(participant);
    }

    /**
     * Checks if session has participants.
     * @return true if participants exist, false otherwise
     */
    public boolean hasParticipants() {
        return !participants.isEmpty();
    }
}

/**
 * Represents a trainer.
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

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents a participant.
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

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Main school system class managing all operations.
 */
 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();

    /**
     * Adds a new course.
     * @param courseId Unique case-sensitive course ID
     * @return true if added successfully, false if ID already exists
     */
public School() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false;
        }
        courses.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Adds a new sector.
     * @param sectorId Unique sector ID
     * @return true if added, false if ID exists
     */
    public boolean addSector(String sectorId) {
        if (sectors.containsKey(sectorId)) {
            return false;
        }
        sectors.put(sectorId, new Sector(sectorId));
        return true;
    }

    /**
     * Registers a new trainer.
     * @param trainerId Unique trainer ID
     * @return true if registered, false if ID exists
     */
    public boolean registerTrainer(String trainerId) {
        if (trainers.containsKey(trainerId)) {
            return false;
        }
        trainers.put(trainerId, new Trainer(trainerId));
        return true;
    }

    /**
     * Registers a new participant.
     * @param participantId Unique participant ID
     * @return true if registered, false if ID exists
     */
    public boolean registerParticipant(String participantId) {
        if (participants.containsKey(participantId)) {
            return false;
        }
        participants.put(participantId, new Participant(participantId));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId ID of the course to assign
     * @param sectorId ID of the target sector
     * @return true if successful, false if course/sector doesn't exist
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) {
            return false;
        }

        // Remove from current sector
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }

        // Update references
        course.setSector(sector);
        sector.addCourse(course);
        return true;
    }

    /**
     * Adds a session to a course.
     * @param courseId ID of the course
     * @param date Session date (yyyy-MM-dd format)
     * @return Updated list of sessions (chronological order)
     * @throws IllegalArgumentException if course doesn't exist
     */
    public List<Session> addSessionToCourse(String courseId, LocalDate date) {
        Course course = courses.get(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found: " + courseId);
        }
        course.addSession(date);
        return course.getSessionsList();
    }

    /**
     * Cancels a session from a course.
     * @param courseId ID of the course
     * @param date Session date (yyyy-MM-dd format)
     * @return true if canceled, false if session doesn't exist or has participants
     */
    public boolean cancelSessionInCourse(String courseId, LocalDate date) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        Session session = course.getSessionByDate(date);
        if (session == null || session.hasParticipants()) {
            return false;
        }
        return course.removeSession(date);
    }

    /**
     * Assigns/replaces a trainer for a session.
     * @param trainerId ID of the trainer
     * @param courseId ID of the course
     * @param date Session date (yyyy-MM-dd format)
     * @return true if successful, false if invalid IDs, session doesn't exist, or date passed
     */
    public boolean assignTrainerToSession(String trainerId, String courseId, LocalDate date) {
        Trainer trainer = trainers.get(trainerId);
        Course course = courses.get(courseId);
        if (trainer == null || course == null) {
            return false;
        }

        Session session = course.getSessionByDate(date);
        if (session == null || !session.getDate().isAfter(LocalDate.now())) {
            return false;
        }

        session.setTrainer(trainer);
        return true;
    }

    /**
     * Registers a participant for a session.
     * @param participantId ID of the participant
     * @param courseId ID of the course
     * @param date Session date (yyyy-MM-dd format)
     * @return true if registered, false if invalid IDs or duplicate registration
     */
    public boolean registerParticipantForSession(String participantId, String courseId, LocalDate date) {
        Participant participant = participants.get(participantId);
        Course course = courses.get(courseId);
        if (participant == null || course == null) {
            return false;
        }

        Session session = course.getSessionByDate(date);
        if (session == null) {
            return false;
        }
        return session.addParticipant(participant);
    }

    /**
     * Uploads a document to a course.
     * @param courseId ID of the course
     * @param documentName Name of the document
     * @return true if uploaded, false if course doesn't exist or duplicate name
     */
    public boolean uploadDocumentToCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        return course != null && course.addDocument(documentName);
    }

    /**
     * Deletes a document from a course.
     * @param courseId ID of the course
     * @param documentName Name of the document
     * @return true if deleted, false if course doesn't exist or document not found
     */
    public boolean deleteDocumentFromCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        return course != null && course.removeDocument(documentName);
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:21:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
