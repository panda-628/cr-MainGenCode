import java.util.*;
import java.util.stream.Collectors;

 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Returns the list of courses.
     * @return List of courses
     */
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    /**
     * Returns the list of sectors.
     * @return List of sectors
     */
    public List<Sector> getSectors() {
        return Collections.unmodifiableList(sectors);
    }

    /**
     * Adds a course with the given unique ID. Returns true if successful, otherwise false.
     * @param id Unique ID of the course
     * @return true if successful, false otherwise
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(course -> course.getId().equalsIgnoreCase(id))) {
            return false;
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector. Removes the course from its current sector if any. Returns the updated list of courses.
     * @param courseId ID of the course
     * @param sectorId ID of the sector
     * @return Updated list of courses
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream()
                .filter(c -> c.getId().equalsIgnoreCase(courseId))
                .findFirst()
                .orElse(null);
        if (course == null) {
            return courses;
        }

        Sector sector = sectors.stream()
                .filter(s -> s.getId().equalsIgnoreCase(sectorId))
                .findFirst()
                .orElse(null);
        if (sector == null) {
            return courses;
        }

        course.setSector(sector);
        return courses;
    }
}

class Course {
    private String id;
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    /**
     * Returns the course ID.
     * @return Course ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the list of sessions.
     * @return List of sessions
     */
    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    /**
     * Returns the sector the course belongs to.
     * @return Sector
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector for the course.
     * @param s Sector
     */
    public void setSector(Sector s) {
        if (sector != null) {
            sector.getCourses().remove(this);
        }
        sector = s;
        if (sector != null) {
            sector.getCourses().add(this);
        }
    }

    /**
     * Adds a new session on the given date if it doesn't already exist. Returns the updated list of sessions.
     * @param date Date of the session
     * @return Updated list of sessions
     */
    public List<Session> addSession(Date date) {
        return sessions.stream()
                .filter(session -> session.getDate().equals(date))
                .findAny()
                .map(session -> sessions)
                .orElseGet(() -> {
                    sessions.add(new Session(date));
                    return sessions;
                });
    }

    /**
     * Cancels a session if it has no participants. Returns true if successful, otherwise false.
     * @param date Date of the session
     * @return true if successful, false otherwise
     */
    public boolean cancelSession(Date date) {
        Optional<Session> sessionOpt = sessions.stream()
                .filter(session -> session.getDate().equals(date))
                .findFirst();
        if (sessionOpt.isPresent() && sessionOpt.get().getParticipants().isEmpty()) {
            sessions.remove(sessionOpt.get());
            return true;
        }
        return false;
    }

    /**
     * Adds a document to the course.
     * @param doc Document
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the course.
     * @param doc Document
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    /**
     * Returns the session date.
     * @return Session date
     */
    public Date getDate() {
        return date;
    }

    /**
     * Returns the list of registered participants.
     * @return List of participants
     */
    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(registeredParticipants);
    }

    /**
     * Returns the trainer leading the session.
     * @return Trainer
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to the session if the session date is not today. Returns true if successful, otherwise false.
     * @param t Trainer
     * @param today Today's date
     * @return true if successful, false otherwise
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (!date.equals(today)) {
            this.trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces the trainer if the session date is not today. Returns true if successful, otherwise false.
     * @param newTrainer New trainer
     * @param today Today's date
     * @return true if successful, false otherwise
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (!date.equals(today)) {
            if (this.trainer != null) {
                this.trainer.getManagedSessions().remove(this);
            }
            this.trainer = newTrainer;
            newTrainer.getManagedSessions().add(this);
            return true;
        }
        return false;
    }

    /**
     * Registers a participant in the session if the session date is not today. Returns true if successful, otherwise false.
     * @param p Participant
     * @param today Today's date
     * @return true if successful, false otherwise
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (!date.equals(today) && !registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            p.getEnrolledSessions().add(this);
            return true;
        }
        return false;
    }
}

class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    /**
     * Returns the sector ID.
     * @return Sector ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the list of courses.
     * @return List of courses
     */
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }
}

class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    /**
     * Returns the document name.
     * @return Document name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the document name.
     * @param name Document name
     */
    public void setName(String name) {
        this.name = name;
    }
}

abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    /**
     * Returns the person's unique ID.
     * @return Person ID
     */
    public String getId() {
        return id;
    }
}

class Participant extends Person {
    private List<Session> enrolledSessions = new ArrayList<>();

    public Participant(String id) {
        super(id);
    }

    /**
     * Returns the list of enrolled sessions.
     * @return List of enrolled sessions
     */
    public List<Session> getEnrolledSessions() {
        return Collections.unmodifiableList(enrolledSessions);
    }
}

class Trainer extends Person {
    private List<Session> managedSessions = new ArrayList<>();
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    /**
     * Returns whether the trainer is a contractor.
     * @return true if contractor, false otherwise
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Sets whether the trainer is a contractor.
     * @param flag true if contractor, false otherwise
     */
    public void setContractor(boolean flag) {
        isContractor = flag;
    }

    /**
     * Returns the list of managed sessions.
     * @return List of managed sessions
     */
    public List<Session> getManagedSessions() {
        return Collections.unmodifiableList(managedSessions);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:29:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
