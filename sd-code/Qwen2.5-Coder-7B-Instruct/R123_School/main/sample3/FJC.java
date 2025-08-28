import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a course with unique ID and session schedule.
 */
 class Course {
    private String id;
    private List<Session> sessions;
    private Sector sector;
    private List<Document> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.sector = null;
        this.documents = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
        this.sector = null;
        this.documents = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public Sector getSector() {
        return sector;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    /**
     * Adds a session to the course, ensuring no duplicate sessions on the same date.
     * @param date The date of the session.
     * @return True if the session is added successfully; false otherwise.
     */
    public boolean addSession(String date) {
        LocalDate sessionDate = LocalDate.parse(date);
        if (sessions.stream().anyMatch(session -> session.getDate().equals(sessionDate))) {
            return false;
        }
        sessions.add(new Session(date));
        return true;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session to cancel.
     * @return True if the session is canceled successfully; false otherwise.
     */
    public boolean cancelSession(String date) {
        LocalDate sessionDate = LocalDate.parse(date);
        Session session = sessions.stream().filter(s -> s.getDate().equals(sessionDate)).findFirst().orElse(null);
        if (session != null && session.getParticipants().isEmpty()) {
            sessions.remove(session);
            return true;
        }
        return false;
    }

    /**
     * Assigns a trainer to a session.
     * @param date The date of the session.
     * @param trainer The trainer to assign.
     * @return True if the trainer is assigned successfully; false otherwise.
     */
    public boolean assignTrainer(String date, Trainer trainer) {
        LocalDate sessionDate = LocalDate.parse(date);
        Session session = sessions.stream().filter(s -> s.getDate().equals(sessionDate)).findFirst().orElse(null);
        if (session != null) {
            session.setTrainer(trainer);
            return true;
        }
        return false;
    }

    /**
     * Registers a participant in a session.
     * @param date The date of the session.
     * @param participant The participant to register.
     * @return True if the participant is registered successfully; false otherwise.
     */
    public boolean registerParticipant(String date, Participant participant) {
        LocalDate sessionDate = LocalDate.parse(date);
        Session session = sessions.stream().filter(s -> s.getDate().equals(sessionDate)).findFirst().orElse(null);
        if (session != null && !session.getParticipants().contains(participant)) {
            session.getParticipants().add(participant);
            return true;
        }
        return false;
    }

    /**
     * Assigns a course to a sector.
     * @param sector The sector to assign the course to.
     * @return True if the course is assigned successfully; false otherwise.
     */
    public boolean assignToSector(Sector sector) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = sector;
        sector.addCourse(this);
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
 * Represents a sector with unique ID and a list of courses.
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

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Assigns a course to the sector.
     * @param course The course to assign.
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
 * Represents a session with a date and a trainer.
 */
 class Session {
    private LocalDate date;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.trainer = null;
        this.participants = new ArrayList<>();
    }
    public Session(String date) {
        this.date = LocalDate.parse(date);
        this.trainer = null;
        this.participants = new ArrayList<>();
    }

    public LocalDate getDate() {
        return date;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    /**
     * Adds a participant to the session.
     * @param participant The participant to add.
     */
    public void addParticipant(Participant participant) {
        participants.add(participant);
    }

    /**
     * Removes a participant from the session.
     * @param participant The participant to remove.
     */
    public void removeParticipant(Participant participant) {
        participants.remove(participant);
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

    /**
     * Leads a session.
     * @param session The session to lead.
     */
    public void leadSession(Session session) {
        session.setTrainer(this);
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
/*=== COMPILE LOG ===
2025-06-29 23:26:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
