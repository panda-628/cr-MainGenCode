import java.util.*;

/**
 * Represents a course with sessions, sector assignment, and participant management.
 */
 class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions;
    private Map<String, Document> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new HashMap<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
        this.documents = new HashMap<>();
    }

    /**
     * Adds a session to the course if it doesn't already exist for that date.
     * @param date The date of the session.
     * @return True if the session was added successfully, false otherwise.
     */
    public boolean addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return false;
        }
        sessions.add(new Session(date));
        return true;
    }

    /**
     * Cancels a session if it exists and has no participants.
     * @param date The date of the session.
     * @return True if the session was canceled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream()
                .filter(s -> s.getDate().equals(date) && s.getParticipants().isEmpty())
                .findFirst()
                .orElse(null);
        if (session != null) {
            sessions.remove(session);
            return true;
        }
        return false;
    }

    /**
     * Assigns the course to a sector, removing it from the current sector if any.
     * @param sector The new sector for the course.
     * @return True if the course was assigned successfully, false otherwise.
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
     * Registers a participant for a session.
     * @param participant The participant to register.
     * @param date The date of the session.
     * @return True if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant participant, Date date) {
        Session session = sessions.stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst()
                .orElse(null);
        if (session != null && !session.getParticipants().contains(participant)) {
            session.getParticipants().add(participant);
            return true;
        }
        return false;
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

    public List<Session> getSessions() {
        return sessions;
    }

    public Map<String, Document> getDocuments() {
        return documents;
    }

    public boolean ensureUniqueID(String id) {
        // Implement unique ID check logic
        return true; // Placeholder
    }
}

/**
 * Represents a sector that can hold multiple courses.
 */
 class Sector {
    private String id;
    private Set<Course> courses;

public Sector() {
        this.courses = new HashSet<>();
    }
    public Sector(String id) {
        this.id = id;
        this.courses = new HashSet<>();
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a session associated with a course.
 */
 class Session {
    private Date date;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(Date date) {
        this.date = date;
        this.participants = new ArrayList<>();
    }

    /**
     * Assigns a trainer to the session.
     * @param trainer The trainer to assign.
     */
    public void assignTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    /**
     * Removes the trainer from the session.
     */
    public void cancelTrainer() {
        this.trainer = null;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public List<Participant> getParticipants() {
        return participants;
    }
}

/**
 * Represents a trainer who can lead sessions.
 */
 class Trainer {
    private String id;
    private Set<Session> sessions;

public Trainer() {
        this.sessions = new HashSet<>();
    }
    public Trainer(String id) {
        this.id = id;
        this.sessions = new HashSet<>();
    }

    /**
     * Assigns the trainer to lead a session.
     * @param session The session to lead.
     */
    public void leadSession(Session session) {
        sessions.add(session);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<Session> getSessions() {
        return sessions;
    }
}

/**
 * Represents a document associated with a course.
 */
 class Document {
    private String name;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    /**
     * Uploads the document to the course.
     * @param course The course to upload to.
     */
    public void uploadToCourse(Course course) {
        course.getDocuments().put(name, this);
    }

    /**
     * Deletes the document from the course.
     * @param course The course to delete from.
     */
    public void deleteFromCourse(Course course) {
        course.getDocuments().remove(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a participant who can enroll in sessions.
 */
 class Participant {
    private String id;

public Participant() {
    }
    public Participant(String id) {
        this.id = id;
    }

    /**
     * Enrolls the participant in a session.
     * @param session The session to enroll in.
     */
    public void enrollInSession(Session session) {
        session.getParticipants().add(this);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:30:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
