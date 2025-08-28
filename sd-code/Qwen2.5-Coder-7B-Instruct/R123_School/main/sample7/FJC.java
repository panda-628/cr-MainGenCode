import java.time.LocalDate;
import java.util.*;

/**
 * Represents a course with a unique ID, a list of sessions, a sector, and documents.
 */
 class Course {
    private String id;
    private List<Session> sessions;
    private Sector sector;
    private List<Document> documents;

    /**
     * Constructor for Course.
     * @param id The unique ID of the course.
     */
public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    // Getter and setter for id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Getter and setter for sessions
    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    // Getter and setter for sector
    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = sector;
        if (this.sector != null) {
            this.sector.addCourse(this);
        }
    }

    // Getter and setter for documents
    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    // Method to add a session to the course
    public boolean addSession(LocalDate date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return false;
            }
        }
        Session session = new Session(date, this);
        sessions.add(session);
        return true;
    }

    // Method to cancel a session from the course
    public boolean cancelSession(LocalDate date) {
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

    // Method to assign a trainer to a session
    public boolean assignTrainer(LocalDate date, Trainer trainer) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                session.setTrainer(trainer);
                return true;
            }
        }
        return false;
    }

    // Method to register a participant for a session
    public boolean registerParticipant(LocalDate date, String participantId) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                if (!session.getParticipants().contains(participantId)) {
                    session.getParticipants().add(participantId);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents a sector with a unique ID and a list of courses.
 */
 class Sector {
    private String id;
    private List<Course> courses;

    /**
     * Constructor for Sector.
     * @param id The unique ID of the sector.
     */
public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    // Getter and setter for id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Getter and setter for courses
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    // Method to add a course to the sector
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    // Method to remove a course from the sector
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a session with a date, a course, a trainer, and a list of participants.
 */
 class Session {
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private List<String> participants;

    /**
     * Constructor for Session.
     * @param date The date of the session.
     * @param course The course associated with this session.
     */
public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(LocalDate date, Course course) {
        this.date = date;
        this.course = course;
        this.participants = new ArrayList<>();
    }

    // Getter and setter for date
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    // Getter and setter for course
    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    // Getter and setter for trainer
    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    // Getter and setter for participants
    public List<String> getParticipants() {
        return participants;
    }

    public void setParticipants(List<String> participants) {
        this.participants = participants;
    }
}

/**
 * Represents a trainer with a unique ID.
 */
 class Trainer {
    private String id;

    /**
     * Constructor for Trainer.
     * @param id The unique ID of the trainer.
     */
public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    // Getter and setter for id
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents a document with a name and a course reference.
 */
 class Document {
    private String name;
    private Course course;

    /**
     * Constructor for Document.
     * @param name The name of the document.
     * @param course The course associated with this document.
     */
public Document() {
    }
    public Document(String name, Course course) {
        this.name = name;
        this.course = course;
    }

    // Getter and setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for course
    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:27:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
