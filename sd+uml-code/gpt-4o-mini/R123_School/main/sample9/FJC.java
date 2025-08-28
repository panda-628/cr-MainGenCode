import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a school that manages courses and sectors.
 */
class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Get the list of courses in the school.
     *
     * @return A list of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Get the list of sectors in the school.
     *
     * @return A list of sectors.
     */
    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Add a new course by providing a unique ID.
     *
     * @param id The unique ID of the course.
     * @return True if the course was added successfully, otherwise false.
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
     *
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign to.
     * @return A list of updated sessions for the course.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourse(courseId);
        Sector sector = findSector(sectorId);
        if (course != null && sector != null) {
            if (course.getSector() != null) {
                course.getSector().removeCourse(course); // Remove from current sector
            }
            course.setSector(sector); // Set new sector
            sector.addCourse(course); // Add course to new sector
            return course.getSessions();
        }
        return null; // Course or sector not found
    }

    private Course findCourse(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSector(String sectorId) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(sectorId)) {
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
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    /**
     * Get the ID of the course.
     *
     * @return The course ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the sessions for the course.
     *
     * @return A list of sessions.
     */
    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Get the sector the course belongs to.
     *
     * @return The sector.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Set the sector for the course.
     *
     * @param s The sector to set.
     */
    public void setSector(Sector s) {
        this.sector = s;
    }

    /**
     * Add a session to the course on a specific date.
     *
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session already exists for this date
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancel a session by date.
     *
     * @param date The date of the session to cancel.
     * @return True if the session was cancelled, otherwise false.
     */
    public boolean cancelSession(Date date) {
        for (int i = 0; i < sessions.size(); i++) {
            Session session = sessions.get(i);
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(i);
                return true; // Session cancelled
            }
        }
        return false; // No session found or participants exist
    }

    /**
     * Add a document to the course.
     *
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the course.
     *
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
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    /**
     * Get the date of the session.
     *
     * @return The session date.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Get the list of registered participants.
     *
     * @return A list of participants.
     */
    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    /**
     * Get the trainer for the session.
     *
     * @return The trainer.
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assign a trainer to the session.
     *
     * @param t The trainer to assign.
     * @param today The current date for validation.
     * @return True if the trainer was assigned successfully, otherwise false.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.after(today)) {
            this.trainer = t;
            return true;
        }
        return false; // Cannot assign trainer to past session
    }

    /**
     * Replace the trainer for the session.
     *
     * @param newTrainer The new trainer to replace.
     * @param today The current date for validation.
     * @return True if the trainer was replaced successfully, otherwise false.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.after(today) && this.trainer != null) {
            this.trainer = newTrainer;
            return true;
        }
        return false; // Cannot replace trainer for past session or no trainer assigned
    }

    /**
     * Register a participant for the session.
     *
     * @param p The participant to register.
     * @param today The current date for validation.
     * @return True if the participant was registered successfully, otherwise false.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.after(today) && !registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false; // Cannot register for past session or already registered
    }
}

/**
 * Represents a sector that groups courses.
 */
class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    /**
     * Get the ID of the sector.
     *
     * @return The sector ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Add a course to the sector.
     *
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Remove a course from the sector.
     *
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

    /**
     * Get the name of the document.
     *
     * @return The document name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the document.
     *
     * @param name The new name to set.
     */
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

    /**
     * Get the ID of the person.
     *
     * @return The person's ID.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in the school.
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

    /**
     * Check if the trainer is a contractor.
     *
     * @return True if the trainer is a contractor, otherwise false.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Set the contractor status of the trainer.
     *
     * @param flag True to set as contractor, false otherwise.
     */
    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:08:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R123_School_sample9\src\FJC.java:62: 错误: 不兼容的类型: List<Session>无法转换为List<Course>
            return course.getSessions();
                                     ^
1 个错误
=== END COMPILE LOG ===*/
