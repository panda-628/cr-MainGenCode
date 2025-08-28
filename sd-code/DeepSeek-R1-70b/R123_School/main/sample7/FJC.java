import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a school that manages courses, sessions, participants, trainers, and sectors.
 */
class School {
    private Map<String, Course> courses;
    private Map<String, Sector> sectors;
    private Map<String, Participant> participants;
    private Map<String, Trainer> trainers;

    public School() {
        this.courses = new HashMap<>();
        this.sectors = new HashMap<>();
        this.participants = new HashMap<>();
        this.trainers = new HashMap<>();
    }

    /**
     * Adds a new course to the school.
     * @param course The course to be added.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.containsKey(course.getId())) {
            return false;
        }
        courses.put(course.getId(), course);
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign to.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        if (!courses.containsKey(courseId)) {
            return false;
        }
        Course course = courses.get(courseId);
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }
        Sector targetSector = sectors.get(sectorId);
        if (targetSector == null) {
            targetSector = new Sector(sectorId);
            sectors.put(sectorId, targetSector);
        }
        targetSector.addCourse(course);
        course.setSector(targetSector);
        return true;
    }
}

/**
 * Represents a course with sessions and associated documents.
 */
class Course {
    private String id;
    private String name;
    private Sector sector;
    private List<Session> sessions;
    private List<Document> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id, String name) {
        this.id = id;
        this.name = name;
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
    public List<Session> getSessions() { return sessions; }
    public List<Document> getDocuments() { return documents; }

    /**
     * Adds a new session to the course.
     * @param date The date of the session in "yyyy-MM-dd" format.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(String date) {
        LocalDate sessionDate = LocalDate.parse(date);
        if (sessions.stream().anyMatch(s -> s.getDate().equals(sessionDate))) {
            return sessions;
        }
        Session newSession = new Session(sessionDate);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled, false otherwise.
     */
    public boolean cancelSession(String date) {
        LocalDate sessionDate = LocalDate.parse(date);
        Session sessionToRemove = null;
        for (Session session : sessions) {
            if (session.getDate().equals(sessionDate)) {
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

    /**
     * Assigns a trainer to a session.
     * @param date The date of the session.
     * @param trainer The trainer to assign.
     * @return true if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainerToSession(String date, Trainer trainer) {
        LocalDate sessionDate = LocalDate.parse(date);
        for (Session session : sessions) {
            if (session.getDate().equals(sessionDate)) {
                session.setTrainer(trainer);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a document to the course.
     * @param document The document to add.
     */
    public void addDocument(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the course.
     * @param document The document to remove.
     * @return true if the document was removed, false otherwise.
     */
    public boolean removeDocument(Document document) {
        return documents.remove(document);
    }

    /**
     * Registers a participant for a session.
     * @param participant The participant to register.
     * @param date The date of the session.
     * @return true if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant participant, String date) {
        LocalDate sessionDate = LocalDate.parse(date);
        for (Session session : sessions) {
            if (session.getDate().equals(sessionDate)) {
                if (session.getParticipants().contains(participant)) {
                    return false;
                }
                session.getParticipants().add(participant);
                participant.get Sessions().add(session);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a session with a specific date and trainer.
 */
class Session {
    private LocalDate date;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(LocalDate date) {
        this.date = date;
        this.participants = new ArrayList<>();
    }

    // Getters and Setters
    public LocalDate getDate() { return date; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }
    public Trainer getTrainer() { return trainer; }
    public List<Participant> getParticipants() { return participants; }
}

/**
 * Represents a participant who can enroll in sessions.
 */
class Participant {
    private String id;
    private List<Session> sessions;

public Participant() {
        this.sessions = new ArrayList<>();
    }
    public Participant(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public List<Session> getSessions() { return sessions; }
}

/**
 * Represents a trainer who can lead sessions.
 */
class Trainer {
    private String id;

public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() { return id; }
}

/**
 * Represents a sector that organizes courses.
 */
class Sector {
    private String id;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public List<Course> getCourses() { return courses; }
    
    /**
     * Adds a course to this sector.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from this sector.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a document referenced by a course.
 */
class Document {
    private String name;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() { return name; }
}
/*=== COMPILE LOG ===
2025-06-29 19:45:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R123_School_sample7\src\FJC.java:172: 错误: 需要';'
                participant.get Sessions().add(session);
                                        ^
1 个错误
=== END COMPILE LOG ===*/
