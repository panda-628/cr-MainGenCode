import java.time.LocalDate;
import java.util.*;

/**
 * Represents a session for a course on a specific date.
 */
class Session {
    private LocalDate date;
    private String trainerId;
    private Set<String> participantIds;

    /**
     * Constructs a new Session for the given date.
     *
     * @param date The date of the session (format: yyyy-MM-dd)
     */
public Session() {
        this.participantIds = new HashSet<>();
    }
    public Session(LocalDate date) {
        this.date = date;
        this.participantIds = new HashSet<>();
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public String getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }

    public Set<String> getParticipantIds() {
        return Collections.unmodifiableSet(participantIds);
    }

    /**
     * Adds a participant to the session.
     *
     * @param participantId The unique ID of the participant
     * @return true if the participant was added, false if duplicate
     */
    public boolean addParticipant(String participantId) {
        return participantIds.add(participantId);
    }

    /**
     * Gets the number of participants in the session.
     *
     * @return The participant count
     */
    public int getParticipantCount() {
        return participantIds.size();
    }
}

/**
 * Represents a sector within the school.
 */
class Sector {
    private String id;
    private Set<Course> courses;

    /**
     * Constructs a new Sector with the given ID.
     *
     * @param id The unique sector ID
     */
public Sector() {
        this.courses = new HashSet<>();
    }
    public Sector(String id) {
        this.id = id;
        this.courses = new HashSet<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public Set<Course> getCourses() {
        return Collections.unmodifiableSet(courses);
    }

    /**
     * Adds a course to this sector.
     *
     * @param course The course to add
     * @return true if added, false if duplicate
     */
    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    /**
     * Removes a course from this sector.
     *
     * @param course The course to remove
     * @return true if removed, false if not present
     */
    public boolean removeCourse(Course course) {
        return courses.remove(course);
    }
}

/**
 * Represents a course offered by the school.
 */
class Course {
    private String id;
    private Sector sector;
    private Map<LocalDate, Session> sessions;
    private Set<String> documents;

    /**
     * Constructs a new Course with the given ID.
     *
     * @param id The unique course ID (case-sensitive)
     */
public Course() {
        this.sessions = new HashMap<>();
        this.documents = new HashSet<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new HashMap<>();
        this.documents = new HashSet<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public Set<String> getDocuments() {
        return Collections.unmodifiableSet(documents);
    }

    public Map<LocalDate, Session> getSessions() {
        return Collections.unmodifiableMap(sessions);
    }

    /**
     * Adds a session on the specified date if no session exists for that date.
     *
     * @param date The session date (format: yyyy-MM-dd)
     * @return true if added, false if duplicate
     */
    public boolean addSession(LocalDate date) {
        if (sessions.containsKey(date)) {
            return false;
        }
        sessions.put(date, new Session(date));
        return true;
    }

    /**
     * Cancels a session on the specified date if it has no participants.
     *
     * @param date The session date (format: yyyy-MM-dd)
     * @return true if canceled, false if session doesn't exist or has participants
     */
    public boolean cancelSession(LocalDate date) {
        Session session = sessions.get(date);
        if (session == null || session.getParticipantCount() > 0) {
            return false;
        }
        sessions.remove(date);
        return true;
    }

    /**
     * Gets a session by date.
     *
     * @param date The session date (format: yyyy-MM-dd)
     * @return The Session object, or null if not found
     */
    public Session getSession(LocalDate date) {
        return sessions.get(date);
    }

    /**
     * Gets all session dates sorted chronologically.
     *
     * @return Sorted list of session dates
     */
    public List<LocalDate> getSessionDatesSorted() {
        List<LocalDate> dates = new ArrayList<>(sessions.keySet());
        Collections.sort(dates);
        return dates;
    }

    /**
     * Adds a document to the course.
     *
     * @param documentName The name of the document
     * @return true if added, false if duplicate
     */
    public boolean addDocument(String documentName) {
        return documents.add(documentName);
    }

    /**
     * Removes a document from the course.
     *
     * @param documentName The name of the document
     * @return true if removed, false if not present
     */
    public boolean removeDocument(String documentName) {
        return documents.remove(documentName);
    }
}

/**
 * Represents the school system managing courses, sessions, people, and sectors.
 */
 class School {
    private Set<String> personIds = new HashSet<>();
    private Set<String> trainerIds = new HashSet<>();
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();

    /**
     * Adds a new course to the school.
     *
     * @param courseId The unique course ID (case-sensitive)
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
     * Assigns a course to a new sector, removing it from its current sector.
     *
     * @param courseId The unique ID of the course
     * @param sectorId The unique ID of the target sector
     * @return true if assignment successful, false if course/sector not found
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) {
            return false;
        }

        // Remove from current sector if assigned
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }

        // Update bidirectional relationship
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }

    /**
     * Adds a session to a course and returns the updated session list.
     *
     * @param courseId The unique ID of the course
     * @param date     The session date (format: yyyy-MM-dd)
     * @return Sorted list of session dates if successful, null if course not found or duplicate session
     */
    public List<LocalDate> addSessionToCourse(String courseId, LocalDate date) {
        Course course = courses.get(courseId);
        if (course == null || !course.addSession(date)) {
            return null;
        }
        return course.getSessionDatesSorted();
    }

    /**
     * Cancels a session if it has no participants.
     *
     * @param courseId The unique ID of the course
     * @param date     The session date (format: yyyy-MM-dd)
     * @return true if canceled successfully, false otherwise
     */
    public boolean cancelSession(String courseId, LocalDate date) {
        Course course = courses.get(courseId);
        return course != null && course.cancelSession(date);
    }

    /**
     * Assigns or replaces a trainer for a session before its start date.
     *
     * @param trainerId The unique ID of the trainer
     * @param courseId  The unique ID of the course
     * @param date      The session date (format: yyyy-MM-dd)
     * @return true if assigned, false if invalid IDs, session not found, session past, or trainer not registered
     */
    public boolean assignTrainerToSession(String trainerId, String courseId, LocalDate date) {
        if (!trainerIds.contains(trainerId)) {
            return false;
        }
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        Session session = course.getSession(date);
        if (session == null || session.getDate().isBefore(LocalDate.now())) {
            return false;
        }
        session.setTrainerId(trainerId);
        return true;
    }

    /**
     * Registers a participant for a session ensuring no duplicates.
     *
     * @param participantId The unique ID of the participant
     * @param courseId      The unique ID of the course
     * @param date          The session date (format: yyyy-MM-dd)
     * @return true if registered, false if invalid IDs, session not found, or duplicate enrollment
     */
    public boolean registerParticipantForSession(String participantId, String courseId, LocalDate date) {
        if (!personIds.contains(participantId)) {
            return false;
        }
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        Session session = course.getSession(date);
        return session != null && session.addParticipant(participantId);
    }

    /**
     * Uploads a document to a course.
     *
     * @param courseId     The unique ID of the course
     * @param documentName The name of the document
     * @return true if uploaded, false if course not found or duplicate document
     */
    public boolean uploadDocumentToCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        return course != null && course.addDocument(documentName);
    }

    /**
     * Deletes a document from a course.
     *
     * @param courseId     The unique ID of the course
     * @param documentName The name of the document
     * @return true if deleted, false if course not found or document not present
     */
    public boolean deleteDocumentFromCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        return course != null && course.removeDocument(documentName);
    }

    /**
     * Registers a person in the system.
     *
     * @param personId The unique ID of the person
     * @return true if registered, false if duplicate
     */
    public boolean addPerson(String personId) {
        return personIds.add(personId);
    }

    /**
     * Registers a trainer in the system (adds person if needed).
     *
     * @param trainerId The unique ID of the trainer
     * @return true if registered as trainer, false if duplicate
     */
    public boolean addTrainer(String trainerId) {
        if (!personIds.contains(trainerId)) {
            personIds.add(trainerId);
        }
        return trainerIds.add(trainerId);
    }

    /**
     * Adds a new sector to the school.
     *
     * @param sectorId The unique sector ID
     * @return true if added, false if duplicate
     */
    public boolean addSector(String sectorId) {
        if (sectors.containsKey(sectorId)) {
            return false;
        }
        sectors.put(sectorId, new Sector(sectorId));
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:22:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
