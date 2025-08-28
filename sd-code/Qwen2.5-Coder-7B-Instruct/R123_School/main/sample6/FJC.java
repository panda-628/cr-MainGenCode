import java.util.*;

/**
 * Represents a Course in the school.
 */
 class Course {
    private String courseId;
    private String courseName;
    private Sector sector;
    private List<Session> sessions;
    private List<Document> documents;

    /**
     * Constructor for Course.
     * @param courseId The unique ID of the course.
     * @param courseName The name of the course.
     */
public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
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

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        if (this.sector != null) {
            this.sector.getCourses().remove(this);
        }
        this.sector = sector;
        if (sector != null) {
            sector.getCourses().add(this);
        }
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
     * Adds a document to the course.
     * @param document The document to add.
     * @return True if the document was added successfully, false otherwise.
     */
    public boolean addDocument(Document document) {
        if (!documents.contains(document)) {
            documents.add(document);
            document.setCourse(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a document from the course.
     * @param document The document to remove.
     * @return True if the document was removed successfully, false otherwise.
     */
    public boolean removeDocument(Document document) {
        if (documents.contains(document)) {
            documents.remove(document);
            document.setCourse(null);
            return true;
        }
        return false;
    }
}

/**
 * Represents a Sector in the school.
 */
 class Sector {
    private String sectorId;
    private List<Course> courses;

    /**
     * Constructor for Sector.
     * @param sectorId The unique ID of the sector.
     */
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
}

/**
 * Represents a Session in the school.
 */
 class Session {
    private String sessionId;
    private Date sessionDate;
    private Course course;
    private Trainer trainer;
    private List<Participant> participants;

    /**
     * Constructor for Session.
     * @param sessionId The unique ID of the session.
     * @param sessionDate The date of the session.
     * @param course The course associated with the session.
     */
public Session() {
        this.trainer = null;
        this.participants = new ArrayList<>();
    }
    public Session(String sessionId, Date sessionDate, Course course) {
        this.sessionId = sessionId;
        this.sessionDate = sessionDate;
        this.course = course;
        this.trainer = null;
        this.participants = new ArrayList<>();
        course.getSessions().add(this);
    }

    // Getters and Setters
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Date getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(Date sessionDate) {
        this.sessionDate = sessionDate;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        if (this.course != null) {
            this.course.getSessions().remove(this);
        }
        this.course = course;
        if (course != null) {
            course.getSessions().add(this);
        }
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
     * Registers a participant for the session.
     * @param participant The participant to register.
     * @return True if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant participant) {
        if (!participants.contains(participant)) {
            participants.add(participant);
            return true;
        }
        return false;
    }

    /**
     * Unregisters a participant from the session.
     * @param participant The participant to unregister.
     * @return True if the participant was unregistered successfully, false otherwise.
     */
    public boolean unregisterParticipant(Participant participant) {
        if (participants.contains(participant)) {
            participants.remove(participant);
            return true;
        }
        return false;
    }
}

/**
 * Represents a Trainer in the school.
 */
 class Trainer {
    private String trainerId;
    private String trainerName;

    /**
     * Constructor for Trainer.
     * @param trainerId The unique ID of the trainer.
     * @param trainerName The name of the trainer.
     */
public Trainer() {
    }
    public Trainer(String trainerId, String trainerName) {
        this.trainerId = trainerId;
        this.trainerName = trainerName;
    }

    // Getters and Setters
    public String getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }
}

/**
 * Represents a Participant in the school.
 */
 class Participant {
    private String participantId;
    private String participantName;

    /**
     * Constructor for Participant.
     * @param participantId The unique ID of the participant.
     * @param participantName The name of the participant.
     */
public Participant() {
    }
    public Participant(String participantId, String participantName) {
        this.participantId = participantId;
        this.participantName = participantName;
    }

    // Getters and Setters
    public String getParticipantId() {
        return participantId;
    }

    public void setParticipantId(String participantId) {
        this.participantId = participantId;
    }

    public String getParticipantName() {
        return participantName;
    }

    public void setParticipantName(String participantName) {
        this.participantName = participantName;
    }
}

/**
 * Represents a Document in the school.
 */
 class Document {
    private String documentId;
    private String documentName;
    private Course course;

    /**
     * Constructor for Document.
     * @param documentId The unique ID of the document.
     * @param documentName The name of the document.
     */
public Document() {
        this.course = null;
    }
    public Document(String documentId, String documentName) {
        this.documentId = documentId;
        this.documentName = documentName;
        this.course = null;
    }

    // Getters and Setters
    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:33:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
