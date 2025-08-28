import java.util.*;

/**
 * Represents a course with sessions and documents.
 */
 class Course {
    private String courseId;
    private String title;
    private String assignedSectorId;
    private List<Session> sessions;
    private List<Document> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String courseId, String title) {
        this.courseId = courseId;
        this.title = title;
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    // Getters and Setters
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAssignedSectorId() {
        return assignedSectorId;
    }

    public void setAssignedSectorId(String assignedSectorId) {
        this.assignedSectorId = assignedSectorId;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    /**
     * Adds a session to the course.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(String date) {
        if (!sessions.stream().anyMatch(s -> s.getDate().equals(date))) {
            sessions.add(new Session(date, this));
        }
        return sessions;
    }

    /**
     * Cancels a session from the course.
     * @param date The date of the session to cancel.
     * @return True if the session was canceled successfully, false otherwise.
     */
    public boolean cancelSession(String date) {
        Iterator<Session> iterator = sessions.iterator();
        while (iterator.hasNext()) {
            Session session = iterator.next();
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    iterator.remove();
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    /**
     * Assigns a course to a sector.
     * @param sectorId The ID of the sector.
     * @return True if the course was assigned successfully, false otherwise.
     */
    public boolean assignToSector(String sectorId) {
        if (this.assignedSectorId != null) {
            Sector currentSector = SectorManager.getInstance().getSector(this.assignedSectorId);
            if (currentSector != null) {
                currentSector.removeCourse(this);
            }
        }
        this.assignedSectorId = sectorId;
        Sector sector = SectorManager.getInstance().getSector(sectorId);
        if (sector != null) {
            sector.addCourse(this);
        }
        return true;
    }

    /**
     * Uploads a document to the course.
     * @param document The document to upload.
     */
    public void uploadDocument(Document document) {
        documents.add(document);
    }

    /**
     * Deletes a document from the course.
     * @param document The document to delete.
     */
    public void deleteDocument(Document document) {
        documents.remove(document);
    }
}

/**
 * Represents a sector with courses.
 */
 class Sector {
    private String sectorId;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String sectorId) {
        this.sectorId = sectorId;
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public String getSectorId() {
        return sectorId;
    }

    public void setSectorId(String sectorId) {
        this.sectorId = sectorId;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Adds a course to the sector.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the sector.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a trainer with assigned sessions.
 */
 class Trainer {
    private String trainerId;
    private List<Session> assignedSessions;

public Trainer() {
        this.assignedSessions = new ArrayList<>();
    }
    public Trainer(String trainerId) {
        this.trainerId = trainerId;
        this.assignedSessions = new ArrayList<>();
    }

    // Getters and Setters
    public String getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }

    public List<Session> getAssignedSessions() {
        return assignedSessions;
    }

    public void setAssignedSessions(List<Session> assignedSessions) {
        this.assignedSessions = assignedSessions;
    }

    /**
     * Assigns a session to the trainer.
     * @param session The session to assign.
     * @return True if the session was assigned successfully, false otherwise.
     */
    public boolean assignSession(Session session) {
        if (!assignedSessions.contains(session)) {
            assignedSessions.add(session);
            return true;
        }
        return false;
    }

    /**
     * Replaces a session for the trainer.
     * @param oldSession The old session to replace.
     * @param newSession The new session to assign.
     * @return True if the session was replaced successfully, false otherwise.
     */
    public boolean replaceSession(Session oldSession, Session newSession) {
        if (assignedSessions.contains(oldSession)) {
            assignedSessions.remove(oldSession);
            assignedSessions.add(newSession);
            return true;
        }
        return false;
    }
}

/**
 * Represents a participant with enrolled sessions.
 */
 class Participant {
    private String participantId;
    private List<Session> enrolledSessions;

public Participant() {
        this.enrolledSessions = new ArrayList<>();
    }
    public Participant(String participantId) {
        this.participantId = participantId;
        this.enrolledSessions = new ArrayList<>();
    }

    // Getters and Setters
    public String getParticipantId() {
        return participantId;
    }

    public void setParticipantId(String participantId) {
        this.participantId = participantId;
    }

    public List<Session> getEnrolledSessions() {
        return enrolledSessions;
    }

    public void setEnrolledSessions(List<Session> enrolledSessions) {
        this.enrolledSessions = enrolledSessions;
    }

    /**
     * Enrolls the participant in a session.
     * @param session The session to enroll in.
     * @return True if the session was enrolled successfully, false otherwise.
     */
    public boolean enrollSession(Session session) {
        if (!enrolledSessions.contains(session)) {
            enrolledSessions.add(session);
            return true;
        }
        return false;
    }
}

/**
 * Represents a session with a course, trainer, and participants.
 */
 class Session {
    private String sessionId;
    private String date;
    private Course course;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.sessionId = UUID.randomUUID().toString();
        this.trainer = null;
        this.participants = new ArrayList<>();
    }
    public Session(String date, Course course) {
        this.sessionId = UUID.randomUUID().toString();
        this.date = date;
        this.course = course;
        this.trainer = null;
        this.participants = new ArrayList<>();
        course.addSession(this);
    }

    // Getters and Setters
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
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

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    /**
     * Adds a trainer to the session.
     * @param trainer The trainer to add.
     * @return True if the trainer was added successfully, false otherwise.
     */
    public boolean addTrainer(Trainer trainer) {
        if (this.trainer == null) {
            this.trainer = trainer;
            return true;
        }
        return false;
    }

    /**
     * Replaces the trainer for the session.
     * @param newTrainer The new trainer to assign.
     * @return True if the trainer was replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer) {
        if (this.trainer != null) {
            this.trainer = newTrainer;
            return true;
        }
        return false;
    }
}

/**
 * Manages sectors and courses.
 */
 class SectorManager {
    private static SectorManager instance;
    private Map<String, Sector> sectors;

    private SectorManager() {
        sectors = new HashMap<>();
    }

    public static SectorManager getInstance() {
        if (instance == null) {
            instance = new SectorManager();
        }
        return instance;
    }

    /**
     * Adds a sector.
     * @param sector The sector to add.
     */
    public void addSector(Sector sector) {
        sectors.put(sector.getSectorId(), sector);
    }

    /**
     * Removes a sector.
     * @param sectorId The ID of the sector to remove.
     */
    public void removeSector(String sectorId) {
        sectors.remove(sectorId);
    }

    /**
     * Gets a sector by ID.
     * @param sectorId The ID of the sector.
     * @return The sector if found, null otherwise.
     */
    public Sector getSector(String sectorId) {
        return sectors.get(sectorId);
    }
}

/**
 * Represents a document associated with a course.
 */
 class Document {
    private String documentId;
    private String name;

public Document() {
        this.documentId = UUID.randomUUID().toString();
    }
    public Document(String name) {
        this.documentId = UUID.randomUUID().toString();
        this.name = name;
    }

    // Getters and Setters
    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:11:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample4\src\FJC.java:294: 错误: 不兼容的类型: Session无法转换为String
        course.addSession(this);
                          ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
1 个错误
=== END COMPILE LOG ===*/
