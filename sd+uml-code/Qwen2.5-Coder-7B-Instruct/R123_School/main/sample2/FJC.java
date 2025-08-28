import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a school that manages courses, sectors, and session schedules.
 */
 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Retrieves the list of courses.
     * @return List of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Retrieves the list of sectors.
     * @return List of sectors.
     */
    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course with a unique ID.
     * @param id The unique ID of the course.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equalsIgnoreCase(id)) {
                return false;
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return The updated list of courses.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);

        if (course == null || sector == null) {
            return courses;
        }

        if (course.getSector() != null) {
            course.getSector().getCourses().remove(course);
        }

        course.setSector(sector);
        sector.getCourses().add(course);
        return courses;
    }

    /**
     * Finds a course by its ID.
     * @param id The ID of the course.
     * @return The course if found, null otherwise.
     */
    private Course findCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equalsIgnoreCase(id)) {
                return course;
            }
        }
        return null;
    }

    /**
     * Finds a sector by its ID.
     * @param id The ID of the sector.
     * @return The sector if found, null otherwise.
     */
    private Sector findSectorById(String id) {
        for (Sector sector : sectors) {
            if (sector.getId().equalsIgnoreCase(id)) {
                return sector;
            }
        }
        return null;
    }
}

/**
 * Represents a course with sessions, documents, and a sector.
 */
class Course {
    private String id;
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

    /**
     * Constructs a new course with a unique ID.
     * @param id The unique ID of the course.
     */
    public Course(String id) {
        this.id = id;
    }

    /**
     * Retrieves the course ID.
     * @return The course ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Retrieves the list of sessions for this course.
     * @return List of sessions.
     */
    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Retrieves the sector this course belongs to.
     * @return The sector.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector for this course.
     * @param sector The sector to set.
     */
    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Adds a session to this course.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return sessions;
        }
        sessions.add(new Session(date));
        return sessions;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream().filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session != null && session.getParticipants().isEmpty()) {
            sessions.remove(session);
            return true;
        }
        return false;
    }

    /**
     * Adds a document to this course.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from this course.
     * @param doc The document to remove.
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

    /**
     * Constructs a new session with a specific date.
     * @param date The date of the session.
     */
    public Session(Date date) {
        this.date = date;
    }

    /**
     * Retrieves the session date.
     * @return The session date.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Retrieves the list of participants in this session.
     * @return List of participants.
     */
    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    /**
     * Retrieves the trainer assigned to this session.
     * @return The trainer.
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session if the session is not yet started.
     * @param t The trainer to assign.
     * @param today The current date.
     * @return true if the trainer was assigned, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.after(today)) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces the trainer assigned to this session if the session is not yet started.
     * @param newTrainer The new trainer to replace.
     * @param today The current date.
     * @return true if the trainer was replaced, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.after(today)) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant for this session if the session is not yet started.
     * @param p The participant to register.
     * @param today The current date.
     * @return true if the participant was registered, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.after(today) && !registeredParticipants.contains(p)) {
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

    /**
     * Constructs a new sector with a unique ID.
     * @param id The unique ID of the sector.
     */
    public Sector(String id) {
        this.id = id;
    }

    /**
     * Retrieves the sector ID.
     * @return The sector ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Retrieves the list of courses in this sector.
     * @return List of courses.
     */
    public List<Course> getCourses() {
        // Implement get courses method
        return new ArrayList<>();
    }
}

/**
 * Represents a document with a name.
 */
class Document {
    private String name;

    /**
     * Constructs a new document with a name.
     * @param name The name of the document.
     */
    public Document(String name) {
        this.name = name;
    }

    /**
     * Retrieves the document name.
     * @return The document name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the document name.
     * @param name The new document name.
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

    /**
     * Constructs a new person with a unique ID.
     * @param id The unique ID of the person.
     */
    public Person(String id) {
        this.id = id;
    }

    /**
     * Retrieves the person ID.
     * @return The person ID.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant with a unique ID.
 */
class Participant extends Person {
    // Implement participant class
}

/**
 * Represents a trainer with a unique ID and a contractor status.
 */
class Trainer extends Person {
    private boolean isContractor;

    /**
     * Constructs a new trainer with a unique ID and a contractor status.
     * @param id The unique ID of the trainer.
     * @param isContractor The contractor status of the trainer.
     */
    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    /**
     * Retrieves the contractor status of the trainer.
     * @return The contractor status.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Sets the contractor status of the trainer.
     * @param contractor The new contractor status.
     */
    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:19:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample2\src\FJC.java:360: 错误: 无法将类 Person中的构造器 Person应用到给定类型;
class Participant extends Person {
^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
1 个错误
=== END COMPILE LOG ===*/
