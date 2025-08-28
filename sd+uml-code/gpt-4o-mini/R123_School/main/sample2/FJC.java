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

    /**
     * Retrieve the list of courses.
     * @return A list of courses in the school.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Retrieve the list of sectors.
     * @return A list of sectors in the school.
     */
    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Add a new course with a unique ID.
     * @param id The unique ID of the course to be added.
     * @return true if the course was successfully added; false otherwise.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false; // Course ID must be unique
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assign a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return The updated list of courses in the school.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);

        if (course != null && sector != null) {
            // Remove course from its current sector, if any
            if (course.getSector() != null) {
                course.getSector().removeCourse(course);
            }
            course.setSector(sector);
            sector.addCourse(course);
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
 * Represents a course in the school.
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
     * Add a session for this course on a specific date.
     * @param date The date of the session to add.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session on this date already exists
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancel a session for this course on a specific date.
     * @param date The date of the session to cancel.
     * @return true if the session was successfully canceled; false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true;
            }
        }
        return false; // Session not found or has participants
    }

    /**
     * Add a document to this course.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from this course.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

/**
 * Represents a session of a course.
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
     * Assign a trainer to this session.
     * @param t The trainer to assign.
     * @param today The current date for validation purposes.
     * @return true if the trainer was successfully assigned; false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.after(today)) {
            this.trainer = t;
            return true;
        }
        return false; // Cannot assign a trainer to a past session
    }

    /**
     * Replace the current trainer for this session.
     * @param newTrainer The new trainer to assign.
     * @param today The current date for validation purposes.
     * @return true if the trainer was successfully replaced; false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.after(today)) {
            this.trainer = newTrainer;
            return true;
        }
        return false; // Cannot replace trainer for a past session
    }

    /**
     * Register a participant for this session.
     * @param p The participant to register.
     * @param today The current date for validation purposes.
     * @return true if the participant was successfully registered; false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.after(today) && !registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false; // Cannot register for a past session or duplicate registration
    }
}

/**
 * Represents a sector in the school.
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
 * Represents a document associated with a course.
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
 * Abstract class representing a person in the school.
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
 * Represents a participant in the course sessions.
 */
class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer in the school.
 */
class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        super(id);
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:24:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
