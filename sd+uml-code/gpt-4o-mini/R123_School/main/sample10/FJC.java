import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Main School class managing courses and sectors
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
     * Add a new course to the school by providing a unique ID.
     * @param id Unique ID of the course
     * @return true if the course was added successfully, false if the ID already exists.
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
     * Assign a course to a sector. If the course is already in a sector, it will be removed from that sector first.
     * @param courseId The ID of the course to assign
     * @param sectorId The ID of the sector to assign to
     * @return true if the assignment was successful, false if course or sector does not exist.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = getCourseById(courseId);
        Sector sector = getSectorById(sectorId);
        if (course == null || sector == null) return false;

        // Remove course from current sector
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        course.setSector(sector);
        sector.addCourse(course);
        return true;
    }

    private Course getCourseById(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    private Sector getSectorById(String sectorId) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(sectorId)) {
                return sector;
            }
        }
        return null;
    }
}

// Course class managing sessions and documents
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
     * Add a session to the course on a specific date.
     * Ensures only one session per course per day.
     * @param date The date of the session to add
     * @return The updated list of sessions
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session already exists for this date
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions; // Return updated list of sessions
    }

    /**
     * Cancel a session on a specific date.
     * Only sessions without participants can be canceled.
     * @param date The date of the session to cancel
     * @return true if the session was canceled, false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true; // Session canceled successfully
            }
        }
        return false; // Session cannot be canceled
    }

    /**
     * Add a document to the course.
     * @param doc The Document to add
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the course.
     * @param doc The Document to remove
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

// Session class managing participants and trainer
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
     * Assign a trainer to the session before the session starts.
     * @param t The Trainer to assign
     * @param today The current date to check against
     * @return true if the trainer was assigned, false if the session has already started.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.before(today)) {
            return false; // Can't assign trainer to a past session
        }
        this.trainer = t;
        return true; // Trainer assigned successfully
    }

    /**
     * Replace the current trainer with a new trainer.
     * @param newTrainer The new Trainer to replace
     * @param today The current date to check against
     * @return true if the trainer was replaced, false if the session has already started.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false; // Can't replace trainer for a past session
        }
        this.trainer = newTrainer;
        return true; // Trainer replaced successfully
    }

    /**
     * Register a participant for the session.
     * @param p The Participant to register
     * @param today The current date to check against
     * @return true if the participant was registered, false if already registered or session has started.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.before(today)) {
            return false; // Can't register for a past session
        }
        for (Participant participant : registeredParticipants) {
            if (participant.getId().equals(p.getId())) {
                return false; // Duplicate registration
            }
        }
        registeredParticipants.add(p);
        return true; // Participant registered successfully
    }
}

// Sector class representing a course sector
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

// Document class representing a document related to a course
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

// Abstract Person class
abstract class Person {
    private String id;

    public String getId() {
        return id;
    }
}

// Participant class representing a registered participant
class Participant extends Person {
    public Participant(String id) {
        this.id = id;
    }
}

// Trainer class representing a session trainer
class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        this.id = id;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:08:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R123_School_sample10\src\FJC.java:270: 错误: id 在 Person 中是 private 访问控制
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R123_School_sample10\src\FJC.java:279: 错误: id 在 Person 中是 private 访问控制
        this.id = id;
            ^
2 个错误
=== END COMPILE LOG ===*/
