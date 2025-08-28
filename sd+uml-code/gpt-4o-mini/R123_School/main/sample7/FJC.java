import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
     * Add a new course with a unique ID.
     * @param id Unique ID for the course.
     * @return true if the course was added successfully; false if the ID already exists.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false; // Course ID already exists
            }
        }
        courses.add(new Course(id));
        return true; // Course added successfully
    }

    /**
     * Assign a course to a sector, ensuring it is removed from its current sector first.
     * @param courseId ID of the course to assign.
     * @param sectorId ID of the sector to assign the course to.
     * @return true if the assignment was successful; false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) {
            return false; // Course or sector not found
        }
        // Remove course from current sector if any
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        // Assign new sector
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
        return null; // Course not found
    }

    private Sector findSectorById(String sectorId) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(sectorId)) {
                return sector;
            }
        }
        return null; // Sector not found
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
     * Add a session to the course for a specific date.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Prevent duplicate sessions on the same date
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions; // Return updated list of sessions
    }

    /**
     * Cancel a session for the given date if no participants are registered.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled; false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    sessions.remove(session);
                    return true; // Session canceled successfully
                } else {
                    return false; // Cannot cancel, participants registered
                }
            }
        }
        return false; // Session not found
    }

    /**
     * Add a document to the course.
     * @param doc Document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the course.
     * @param doc Document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

/**
 * Represents a session of a course held on a specific date.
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
     * Assign a trainer to the session if it is before the session's start date.
     * @param t Trainer to assign.
     * @param today The current date for comparison.
     * @return true if the trainer was assigned successfully; false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (today.before(date)) {
            this.trainer = t;
            return true;
        }
        return false; // Cannot assign trainer after session starts
    }

    /**
     * Replace the current trainer with a new one if before the session's start date.
     * @param newTrainer New trainer to replace the current trainer.
     * @param today The current date for comparison.
     * @return true if the trainer was replaced successfully; false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        return assignTrainer(newTrainer, today); // Reuse the assign method
    }

    /**
     * Register a participant for the session if they are not already registered.
     * @param p Participant to register.
     * @param today The current date for validation.
     * @return true if the participant was registered successfully; false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (!registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true; // Registration successful
        }
        return false; // Participant already registered
    }
}

/**
 * Represents a sector that contains courses.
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
     * Add a course to the sector.
     * @param course Course to be added.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Remove a course from the sector.
     * @param course Course to be removed.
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
 * Abstract class representing a person in the system.
 */
abstract class Person {
    private String id;

    public String getId() {
        return id;
    }
}

/**
 * Represents a participant who can register for courses.
 */
class Participant extends Person {
    public Participant(String id) {
        this.id = id;
    }
}

/**
 * Represents a trainer who leads sessions.
 */
class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        this.id = id;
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
2025-06-30 13:08:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R123_School_sample7\src\FJC.java:298: 错误: id 在 Person 中是 private 访问控制
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R123_School_sample7\src\FJC.java:309: 错误: id 在 Person 中是 private 访问控制
        this.id = id;
            ^
2 个错误
=== END COMPILE LOG ===*/
