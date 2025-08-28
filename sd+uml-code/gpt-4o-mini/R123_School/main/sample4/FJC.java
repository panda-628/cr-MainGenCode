import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * School class manages courses and sectors within the educational institution.
 */
class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course with a unique ID.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully, otherwise false.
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
     * Assigns a course to a sector. Removes it from its current sector if applicable.
     * @param courseId The unique ID of the course.
     * @param sectorId The unique ID of the sector.
     * @return true if the course is assigned successfully, otherwise false.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        
        if (course == null || sector == null) {
            return false; // Course or sector not found
        }

        // Remove course from current sector if assigned
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        
        course.setSector(sector);
        sector.addCourse(course);
        return true;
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
 * Course class represents a course in the school.
 */
class Course {
    private String id;
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private Map<Date, Session> sessions = new HashMap<>();

    public Course(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return new ArrayList<>(sessions.values());
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector s) {
        this.sector = s;
    }

    /**
     * Adds a session for the course on a specific date.
     * @param date The date of the session.
     * @return The updated list of sessions after adding the new session.
     */
    public List<Session> addSession(Date date) {
        if (sessions.containsKey(date)) {
            return new ArrayList<>(sessions.values()); // Session already exists for this date
        }
        Session newSession = new Session(date);
        sessions.put(date, newSession);
        return new ArrayList<>(sessions.values());
    }

    /**
     * Cancels a session on a specific date if there are no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was cancelled successfully, otherwise false.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.get(date);
        if (session != null && session.getParticipants().isEmpty()) {
            sessions.remove(date);
            return true;
        }
        return false; // Session does not exist or has participants
    }

    /**
     * Adds a document to the course.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the course.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

/**
 * Session class represents a session in a course.
 */
class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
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
     * Assigns a trainer to the session.
     * @param t The trainer to assign.
     * @param today The current date for validation.
     * @return true if the trainer is assigned successfully, otherwise false.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.after(today)) {
            this.trainer = t;
            return true;
        }
        return false; // Cannot assign trainer to past sessions
    }
    
    /**
     * Replaces a current trainer with a new trainer for the session.
     * @param newTrainer The new trainer.
     * @param today The current date for validation.
     * @return true if the trainer is replaced successfully, otherwise false.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.after(today)) {
            this.trainer = newTrainer;
            return true;
        }
        return false; // Cannot replace trainer for past sessions
    }

    /**
     * Registers a participant for the session.
     * @param p The participant to register.
     * @param today The current date for validation.
     * @return true if the participant is registered successfully, otherwise false.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (!registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false; // Participant already registered
    }
}

/**
 * Sector class represents a sector that can contain multiple courses.
 */
class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Document class represents a document associated with a course.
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
 * Abstract Person class representing a person in the system.
 */
abstract class Person {
    private String id;

    public String getId() {
        return id;
    }

    public Person(String id) {
        this.id = id;
    }
}

/**
 * Participant class represents a participant in a session.
 */
class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Trainer class represents a trainer leading a session.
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
        isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:24:17
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
