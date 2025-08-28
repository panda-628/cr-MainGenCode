import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a school that manages courses and sectors.
 */
class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Add a new course by providing a unique ID.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully; false otherwise.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false; // Course ID already exists
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assign a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign to.
     * @return true if the course is assigned successfully; false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) {
            return false; // Course or sector does not exist
        }
        // Remove from current sector
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        // Assign to new sector
        course.setSector(sector);
        sector.addCourse(course);
        return true;
    }

    private Course findCourseById(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSectorById(String sectorId) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(sectorId)) {
                return sector;
            }
        }
        return null;
    }
}

/**
 * Represents a course with sessions and documents.
 */
class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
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

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Add a session for the course on a specific date.
     * @param date The date of the session to add.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        // Check for existing session on the same date
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session already exists on this date
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancel a session on a specific date.
     * @param date The date of the session to cancel.
     * @return true if the session is canceled successfully; false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true; // Successfully canceled
            }
        }
        return false; // Session cannot be canceled
    }

    /**
     * Add a document to the course.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the course.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

/**
 * Represents a session for a course on a specific date.
 */
class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assign a trainer to the session.
     * @param t The trainer to assign.
     * @param today The current date for validation.
     * @return true if the trainer is assigned successfully; false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.after(today)) {
            this.trainer = t;
            return true;
        }
        return false; // Cannot assign trainer if the session has already started
    }

    /**
     * Replace the current trainer with a new trainer.
     * @param newTrainer The new trainer to assign.
     * @param today The current date for validation.
     * @return true if the trainer is replaced successfully; false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.after(today)) {
            this.trainer = newTrainer;
            return true;
        }
        return false; // Cannot replace trainer if the session has already started
    }

    /**
     * Register a participant for the session.
     * @param p The participant to register.
     * @param today The current date for validation.
     * @return true if the participant is registered successfully; false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.after(today) && !registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false; // Cannot register participant if the session has started or already registered
    }
}

/**
 * Represents a sector that can contain multiple courses.
 */
class Sector {
    private String id;
    private List<Course> courses;

    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    /**
     * Add a course to this sector.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Remove a course from this sector.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a document that can be associated with a course.
 */
class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract class representing a person with an ID.
 */
abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in the sessions.
 */
class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer leading the sessions.
 */
class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        super(id);
        this.isContractor = false;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:26:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
