import java.util.*;

/**
 * Represents a school that manages courses, sectors, and sessions.
 */
 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Get the list of courses.
     * @return List of courses.
     */
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Get the list of sectors.
     * @return List of sectors.
     */
    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
    }

    /**
     * Add a new course with a unique ID.
     * @param id Unique ID for the course.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        if (id == null || id.isEmpty()) {
            return false;
        }
        Course course = new Course(id);
        courses.add(course);
        return true;
    }

    /**
     * Assign a course to a sector.
     * @param courseId ID of the course to be assigned.
     * @param sectorId ID of the sector to assign the course to.
     * @return List of courses after assignment.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);

        if (course != null && sector != null) {
            course.setSector(sector);
        }

        return courses;
    }

    private Course findCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSectorById(String id) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(id)) {
                return sector;
            }
        }
        return null;
    }
}

/**
 * Represents a course with unique ID, documents, sector, and sessions.
 */
 class Course {
    private String id;
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    /**
     * Get the unique ID of the course.
     * @return Unique ID of the course.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the list of sessions for the course.
     * @return List of sessions.
     */
    public List<Session> getSessions() {
        return new ArrayList<>(sessions);
    }

    /**
     * Get the sector the course belongs to.
     * @return Sector the course belongs to.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Set the sector the course belongs to.
     * @param s Sector to assign to the course.
     */
    public void setSector(Sector s) {
        this.sector = s;
    }

    /**
     * Add a session to the course on a specific date.
     * @param date Date of the session.
     * @return List of updated sessions.
     */
    public List<Session> addSession(Date date) {
        Session session = new Session(date);
        sessions.add(session);
        return sessions;
    }

    /**
     * Cancel a session on a specific date if there are no participants.
     * @param date Date of the session to cancel.
     * @return true if the session is cancelled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true;
            }
        }
        return false;
    }

    /**
     * Add a document to the course.
     * @param doc Document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the course.
     * @param doc Document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

/**
 * Represents a session with a date, participants, and a trainer.
 */
 class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    /**
     * Get the date of the session.
     * @return Date of the session.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Get the list of participants registered for the session.
     * @return List of participants.
     */
    public List<Participant> getParticipants() {
        return new ArrayList<>(registeredParticipants);
    }

    /**
     * Get the trainer assigned to the session.
     * @return Trainer assigned to the session.
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assign a trainer to the session if the session has not started.
     * @param t Trainer to assign.
     * @param today Today's date to check if the session has started.
     * @return true if the trainer is assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (t != null && date.after(today)) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replace the current trainer with a new trainer if the session has not started.
     * @param newTrainer New trainer to replace the current trainer.
     * @param today Today's date to check if the session has started.
     * @return true if the trainer is replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (newTrainer != null && date.after(today)) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Register a participant for the session if the session has not started.
     * @param p Participant to register.
     * @param today Today's date to check if the session has started.
     * @return true if the participant is registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (p != null && date.after(today) && !registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false;
    }
}

/**
 * Represents a sector with a unique ID.
 */
 class Sector {
    private String id;

    public Sector(String id) {
        this.id = id;
    }

    /**
     * Get the unique ID of the sector.
     * @return Unique ID of the sector.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a document with a name.
 */
 class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    /**
     * Get the name of the document.
     * @return Name of the document.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the document.
     * @param name New name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a person with a unique ID.
 */
abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    /**
     * Get the unique ID of the person.
     * @return Unique ID of the person.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in a session.
 */
 class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer with a unique ID and a contractor status.
 */
 class Trainer extends Person {
    private boolean isContractor;

    /**
     * Get the contractor status of the trainer.
     * @return true if the trainer is a contractor, false otherwise.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Set the contractor status of the trainer.
     * @param flag New contractor status.
     */
    public void setContractor(boolean flag) {
        isContractor = flag;
    }

    public Trainer(String id) {
        super(id);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:33:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
