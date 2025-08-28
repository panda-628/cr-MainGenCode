import java.util.*;

/**
 * Represents a course in the school.
 */
class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();
    private Set<String> documents = new HashSet<>();

public Course() {
    }
    public Course(String id) {
        this.id = id;
    }

    /**
     * Adds a session to the course if no session exists on the same date.
     * @param session The session to be added.
     * @return True if the session was added successfully, false otherwise.
     */
    public boolean addSession(Session session) {
        for (Session existingSession : sessions) {
            if (existingSession.getDate().equals(session.getDate())) {
                return false; // Session already exists on this date
            }
        }
        sessions.add(session);
        return true;
    }

    /**
     * Removes a session from the course if it has no participants.
     * @param session The session to be canceled.
     * @return True if the session was canceled successfully, false otherwise.
     */
    public boolean cancelSession(Session session) {
        if (!session.getParticipants().isEmpty()) {
            return false; // Cannot cancel a session with participants
        }
        return sessions.remove(session);
    }

    /**
     * Assigns the course to a new sector.
     * @param newSector The sector to assign the course to.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignToSector(Sector newSector) {
        if (sector != null) {
            sector.removeCourse(this); // Remove from current sector
        }
        this.sector = newSector;
        return newSector.addCourse(this); // Add to new sector
    }

    /**
     * Uploads a document to the course.
     * @param documentName The name of the document to upload.
     * @return True if the document was uploaded successfully, false if it already exists.
     */
    public boolean uploadDocument(String documentName) {
        return documents.add(documentName);
    }

    /**
     * Deletes a document from the course.
     * @param documentName The name of the document to delete.
     * @return True if the document was deleted successfully, false if it does not exist.
     */
    public boolean deleteDocument(String documentName) {
        return documents.remove(documentName);
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public Sector getSector() {
        return sector;
    }

    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    public Set<String> getDocuments() {
        return Collections.unmodifiableSet(documents);
    }
}

/**
 * Represents a session of a course.
 */
class Session {
    private String date;
    private Course course;
    private Trainer trainer;
    private Set<Participant> participants = new HashSet<>();

public Session() {
    }
    public Session(String date, Course course) {
        this.date = date;
        this.course = course;
    }

    /**
     * Assigns or replaces a trainer for the session.
     * @param trainer The trainer to assign.
     * @return True if the trainer was assigned successfully.
     */
    public boolean assignTrainer(Trainer trainer) {
        this.trainer = trainer;
        return true;
    }

    /**
     * Registers a participant for the session.
     * @param participant The participant to register.
     * @return True if the participant was registered successfully, false if already registered.
     */
    public boolean registerParticipant(Participant participant) {
        return participants.add(participant);
    }

    // Getters
    public String getDate() {
        return date;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public Set<Participant> getParticipants() {
        return Collections.unmodifiableSet(participants);
    }
}

/**
 * Represents a sector in the school.
 */
class Sector {
    private String id;
    private Set<Course> courses = new HashSet<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    /**
     * Adds a course to the sector.
     * @param course The course to add.
     * @return True if the course was added successfully, false if it already exists.
     */
    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    /**
     * Removes a course from the sector.
     * @param course The course to remove.
     * @return True if the course was removed successfully, false if it does not exist.
     */
    public boolean removeCourse(Course course) {
        return courses.remove(course);
    }

    // Getters
    public String getId() {
        return id;
    }

    public Set<Course> getCourses() {
        return Collections.unmodifiableSet(courses);
    }
}

/**
 * Represents a trainer in the school.
 */
class Trainer {
    private String id;

public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    // Getters
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in the school.
 */
class Participant {
    private String id;

public Participant() {
    }
    public Participant(String id) {
        this.id = id;
    }

    // Getters
    public String getId() {
        return id;
    }
}

/**
 * Represents the school managing courses, sectors, trainers, and participants.
 */
class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();

    /**
     * Adds a new course to the school.
     * @param courseId The unique ID of the course.
     * @return True if the course was added successfully, false if it already exists.
     */
public School() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false; // Course ID must be unique
        }
        courses.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course.
     * @param sectorId The ID of the sector.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) {
            return false; // Invalid course or sector
        }
        return course.assignToSector(sector);
    }

    /**
     * Manages the session schedule of a course.
     * @param courseId The ID of the course.
     * @param action "add" or "cancel".
     * @param date The date of the session (format: yyyy-MM-dd).
     * @return The updated list of sessions for the course.
     */
    public List<Session> manageSessionSchedule(String courseId, String action, String date) {
        Course course = courses.get(courseId);
        if (course == null) {
            return Collections.emptyList(); // Invalid course
        }

        if ("add".equalsIgnoreCase(action)) {
            Session session = new Session(date, course);
            course.addSession(session);
        } else if ("cancel".equalsIgnoreCase(action)) {
            for (Session session : course.getSessions()) {
                if (session.getDate().equals(date)) {
                    course.cancelSession(session);
                    break;
                }
            }
        }

        return course.getSessions();
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param trainerId The ID of the trainer.
     * @return True if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainerToSession(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.get(trainerId);
        if (course == null || trainer == null) {
            return false; // Invalid course or trainer
        }

        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                return session.assignTrainer(trainer);
            }
        }

        return false; // Session not found
    }

    /**
     * Registers a participant for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param participantId The ID of the participant.
     * @return True if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipantForSession(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        Participant participant = participants.get(participantId);
        if (course == null || participant == null) {
            return false; // Invalid course or participant
        }

        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                return session.registerParticipant(participant);
            }
        }

        return false; // Session not found
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:16:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
