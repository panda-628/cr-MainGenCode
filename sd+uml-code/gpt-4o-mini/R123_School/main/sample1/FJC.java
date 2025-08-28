import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a school that manages courses, sectors, and sessions.
 */
class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course to the school.
     * @param id The unique ID of the course.
     * @return true if the course was added successfully, false if the ID is already in use.
     */
    public boolean addCourse(String id) {
        if (getCourseById(id) != null) {
            return false; // Course ID already exists
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector if applicable.
     * @param courseId The ID of the course to be assigned.
     * @param sectorId The ID of the sector to which the course will be assigned.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = getCourseById(courseId);
        Sector sector = getSectorById(sectorId);
        if (course == null || sector == null) {
            return false; // Course or Sector not found
        }
        if (course.getSector() != null) {
            course.getSector().removeCourse(course); // Remove from old sector
        }
        course.setSector(sector);
        sector.addCourse(course); // Add to new sector
        return true;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    private Course getCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    private Sector getSectorById(String id) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(id)) {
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
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

    public Course(String id) {
        this.id = id;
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
     * Adds a session to the course on the specified date.
     * @param date The date of the new session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                throw new IllegalArgumentException("Session already exists on this date.");
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session on the specified date if no participants are registered.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled, false otherwise.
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
 * Represents a session of a course that can have participants and a trainer.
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
     * Assigns a trainer to the session before it starts.
     * @param t The trainer to assign.
     * @param today The current date to compare with the session date.
     * @return true if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (today.after(date)) {
            return false; // Can't assign trainer after session has started
        }
        this.trainer = t;
        return true;
    }

    /**
     * Replaces the current trainer with a new one before the session starts.
     * @param newTrainer The new trainer to assign.
     * @param today The current date to check against the session date.
     * @return true if the trainer was replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.after(date)) {
            return false; // Can't replace trainer after session has started
        }
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for the session.
     * @param p The participant to register.
     * @param today The current date for validation.
     * @return true if registration was successful, false if the participant is already registered.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (registeredParticipants.contains(p)) {
            return false; // Participant already registered
        }
        registeredParticipants.add(p);
        return true;
    }
}

/**
 * Represents a sector that contains courses.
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
 * Represents a document that can be associated with a course.
 */
class Document {
    private String name;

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

    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in a course session.
 */
class Participant extends Person {
    // Additional participant-specific fields can be added here.
}

/**
 * Represents a trainer who can lead a session.
 */
class Trainer extends Person {
    private boolean isContractor;

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean isContractor) {
        this.isContractor = isContractor;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:28:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
