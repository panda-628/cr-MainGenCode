import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Represents a participant in the school system with a unique identifier.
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Participant that = (Participant) obj;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

/**
 * Represents a trainer with a unique identifier.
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Trainer that = (Trainer) obj;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

/**
 * Represents a sector in the school system with a unique identifier and associated courses.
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
}

/**
 * Represents a session with a specific date, assigned trainer, and registered participants.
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

    public void setDate(String date) {
        this.date = date;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Session that = (Session) obj;
        return date.equals(that.date);
    }

    @Override
    public int hashCode() {
        return date.hashCode();
    }
}

/**
 * Represents a course with a unique identifier, associated sector, sessions, and documents.
 */
 class Course {
    private String id;
    private Sector sector;
    private Set<Session> sessions = new HashSet<>();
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

    public Set<Session> getSessions() {
        return sessions;
    }

    public void setSessions(Set<Session> sessions) {
        this.sessions = sessions;
    }

    public Set<String> getDocuments() {
        return documents;
    }

    public void setDocuments(Set<String> documents) {
        this.documents = documents;
    }
}

/**
 * Manages the school system including courses, sectors, trainers, participants, and sessions.
 */
 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();

    /**
     * Adds a new course with the specified unique ID.
     *
     * @param courseId The unique case-sensitive ID of the course to add.
     * @return true if the course was added successfully, false if a course with the same ID already exists.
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
     * Assigns a course to a sector, removing it from its current sector if applicable.
     *
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the target sector.
     * @return true if the assignment was successful, false if the course or sector does not exist.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector newSector = sectors.get(sectorId);
        if (course == null || newSector == null) {
            return false;
        }

        // Remove course from current sector
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.getCourses().remove(course);
        }

        // Update bidirectional relationship
        course.setSector(newSector);
        newSector.getCourses().add(course);
        return true;
    }

    /**
     * Adds a session to a course on the specified date if no session exists for that date.
     *
     * @param courseId The ID of the course to add the session to.
     * @param date The date of the session in "yyyy-MM-dd" format.
     * @return A sorted list (by date) of sessions for the course after the operation.
     */
    public List<Session> addSessionToCourse(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null) {
            return Collections.emptyList();
        }

        Session newSession = new Session(date);
        if (!course.getSessions().contains(newSession)) {
            course.getSessions().add(newSession);
        }

        // Return sorted sessions by date
        List<Session> sessionList = new ArrayList<>(course.getSessions());
        Collections.sort(sessionList, Comparator.comparing(Session::getDate));
        return sessionList;
    }

    /**
     * Cancels a session on the specified date if it has no participants.
     *
     * @param courseId The ID of the course containing the session.
     * @param date The date of the session in "yyyy-MM-dd" format.
     * @return true if the session was canceled successfully, false otherwise.
     */
    public boolean cancelSession(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        Session targetSession = null;
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                targetSession = session;
                break;
            }
        }

        if (targetSession == null || !targetSession.getParticipants().isEmpty()) {
            return false;
        }

        course.getSessions().remove(targetSession);
        return true;
    }

    /**
     * Assigns or replaces a trainer for a session if the session date is in the future.
     *
     * @param courseId The ID of the course containing the session.
     * @param date The date of the session in "yyyy-MM-dd" format.
     * @param trainerId The ID of the trainer to assign.
     * @return true if the trainer was assigned successfully, false otherwise.
     * @throws IllegalArgumentException if the date format is invalid.
     */
    public boolean assignTrainerToSession(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.get(trainerId);
        if (course == null || trainer == null) {
            return false;
        }

        // Find session by date
        Session session = null;
        for (Session s : course.getSessions()) {
            if (s.getDate().equals(date)) {
                session = s;
                break;
            }
        }
        if (session == null) {
            return false;
        }

        // Validate date and check if session is in the future
        try {
            LocalDate sessionDate = LocalDate.parse(date);
            if (!sessionDate.isAfter(LocalDate.now())) {
                return false;
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format: " + date);
        }

        session.setTrainer(trainer);
        return true;
    }

    /**
     * Registers a participant for a session if not already enrolled.
     *
     * @param courseId The ID of the course containing the session.
     * @param date The date of the session in "yyyy-MM-dd" format.
     * @param participantId The ID of the participant to register.
     * @return true if registration was successful, false otherwise.
     */
    public boolean registerParticipantForSession(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        Participant participant = participants.get(participantId);
        if (course == null || participant == null) {
            return false;
        }

        // Find session by date
        Session session = null;
        for (Session s : course.getSessions()) {
            if (s.getDate().equals(date)) {
                session = s;
                break;
            }
        }
        if (session == null) {
            return false;
        }

        // Check for duplicate enrollment
        if (session.getParticipants().contains(participant)) {
            return false;
        }

        session.getParticipants().add(participant);
        return true;
    }

    /**
     * Uploads a document to a course if not already present.
     *
     * @param courseId The ID of the course.
     * @param documentName The name of the document.
     * @return true if the document was added, false otherwise.
     */
    public boolean uploadDocumentToCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        return course.getDocuments().add(documentName);
    }

    /**
     * Deletes a document from a course.
     *
     * @param courseId The ID of the course.
     * @param documentName The name of the document.
     * @return true if the document was removed, false otherwise.
     */
    public boolean deleteDocumentFromCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        return course.getDocuments().remove(documentName);
    }

    // Getters and setters for collections
    public Map<String, Course> getCourses() {
        return courses;
    }

    public void setCourses(Map<String, Course> courses) {
        this.courses = courses;
    }

    public Map<String, Sector> getSectors() {
        return sectors;
    }

    public void setSectors(Map<String, Sector> sectors) {
        this.sectors = sectors;
    }

    public Map<String, Trainer> getTrainers() {
        return trainers;
    }

    public void setTrainers(Map<String, Trainer> trainers) {
        this.trainers = trainers;
    }

    public Map<String, Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(Map<String, Participant> participants) {
        this.participants = participants;
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:19:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
