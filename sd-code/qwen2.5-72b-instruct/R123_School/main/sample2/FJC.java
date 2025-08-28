import java.util.*;

/**
 * Represents a course offered by the school.
 */
class Course {
    private String id;
    private String name;
    private Sector sector;
    private Set<String> sessions = new TreeSet<>(); // Sorted set of session dates
    private List<String> documents = new ArrayList<>();

public Course() {
    }
    public Course(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public Set<String> getSessions() {
        return Collections.unmodifiableSet(sessions);
    }

    public boolean addSession(String date) {
        if (sessions.contains(date)) {
            return false; // Session already exists
        }
        return sessions.add(date);
    }

    public boolean removeSession(String date) {
        return sessions.remove(date);
    }

    public List<String> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    public boolean addDocument(String documentName) {
        if (documents.contains(documentName)) {
            return false; // Document already exists
        }
        return documents.add(documentName);
    }

    public boolean deleteDocument(String documentName) {
        return documents.remove(documentName);
    }
}

/**
 * Represents a sector in the school.
 */
class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public boolean addCourse(Course course) {
        if (course.getSector() != null && course.getSector().getId().equals(this.id)) {
            return false; // Already in this sector
        }
        if (course.getSector() != null) {
            course.getSector().removeCourse(course); // Remove from previous sector
        }
        course.setSector(this);
        return courses.add(course);
    }

    public boolean removeCourse(Course course) {
        course.setSector(null);
        return courses.remove(course);
    }
}

/**
 * Represents a session of a course.
 */
class Session {
    private String date;
    private String courseId;
    private Trainer trainer;
    private Set<String> participants = new HashSet<>();

public Session() {
    }
    public Session(String date, String courseId) {
        this.date = date;
        this.courseId = courseId;
    }

    public String getDate() {
        return date;
    }

    public String getCourseId() {
        return courseId;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public boolean assignTrainer(Trainer trainer) {
        this.trainer = trainer;
        return true;
    }

    public boolean registerParticipant(String participantId) {
        if (participants.contains(participantId)) {
            return false; // Participant already registered
        }
        return participants.add(participantId);
    }

    public boolean removeParticipant(String participantId) {
        return participants.remove(participantId);
    }

    public Set<String> getParticipants() {
        return Collections.unmodifiableSet(participants);
    }
}

/**
 * Represents a trainer in the school.
 */
class Trainer {
    private String id;
    private String name;

public Trainer() {
    }
    public Trainer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents a participant in the school.
 */
class Participant {
    private String id;
    private String name;

public Participant() {
    }
    public Participant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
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
    private Map<String, Map<String, Session>> courseSessions = new HashMap<>(); // courseId -> date -> Session

    /**
     * Adds a new course to the school.
     * @param id The unique ID of the course.
     * @param name The name of the course.
     * @return True if the course was added successfully, false otherwise.
     */
public School() {
    }
    public boolean addCourse(String id, String name) {
        if (courses.containsKey(id)) {
            return false; // Course ID must be unique
        }
        courses.put(id, new Course(id, name));
        courseSessions.put(id, new HashMap<>());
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
        return sector.addCourse(course);
    }

    /**
     * Manages the session schedule of a course.
     * @param courseId The ID of the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @param action "add" to add a session, "cancel" to cancel a session.
     * @return The updated list of sessions for the course, or null if the operation failed.
     */
    public Set<String> manageSessionSchedule(String courseId, String date, String action) {
        Course course = courses.get(courseId);
        if (course == null) {
            return null; // Invalid course
        }
        Map<String, Session> sessions = courseSessions.get(courseId);
        if ("add".equalsIgnoreCase(action)) {
            if (sessions.containsKey(date)) {
                return null; // Session already exists
            }
            sessions.put(date, new Session(date, courseId));
            course.addSession(date);
        } else if ("cancel".equalsIgnoreCase(action)) {
            Session session = sessions.get(date);
            if (session == null || !session.getParticipants().isEmpty()) {
                return null; // Cannot cancel sessions with participants
            }
            sessions.remove(date);
            course.removeSession(date);
        } else {
            return null; // Invalid action
        }
        return course.getSessions();
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param trainerId The ID of the trainer.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignTrainerToSession(String courseId, String date, String trainerId) {
        Trainer trainer = trainers.get(trainerId);
        Map<String, Session> sessions = courseSessions.get(courseId);
        if (trainer == null || sessions == null) {
            return false; // Invalid trainer or course
        }
        Session session = sessions.get(date);
        if (session == null) {
            return false; // Invalid session
        }
        return session.assignTrainer(trainer);
    }

    /**
     * Registers a participant for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param participantId The ID of the participant.
     * @return True if the registration was successful, false otherwise.
     */
    public boolean registerParticipantForSession(String courseId, String date, String participantId) {
        Participant participant = participants.get(participantId);
        Map<String, Session> sessions = courseSessions.get(courseId);
        if (participant == null || sessions == null) {
            return false; // Invalid participant or course
        }
        Session session = sessions.get(date);
        if (session == null) {
            return false; // Invalid session
        }
        return session.registerParticipant(participantId);
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:15:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
