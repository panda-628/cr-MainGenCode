import java.util.*;

/**
 * Represents a school that manages courses, sectors, and their relationships.
 */
 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course to the school.
     * @param id The unique ID of the course.
     * @return True if the course was added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(course -> course.getId().equals(id))) {
            return false; // Course ID must be unique
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);

        if (course == null || sector == null) {
            return false;
        }

        // Remove course from its current sector (if any)
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }

        // Assign course to the new sector
        course.setSector(sector);
        sector.addCourse(course);
        return true;
    }

    private Course findCourseById(String id) {
        return courses.stream().filter(course -> course.getId().equals(id)).findFirst().orElse(null);
    }

    private Sector findSectorById(String id) {
        return sectors.stream().filter(sector -> sector.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public List<Sector> getSectors() {
        return Collections.unmodifiableList(sectors);
    }

    public void addSector(Sector sector) {
        sectors.add(sector);
    }
}

/**
 * Represents a course offered by the school.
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
     * Adds a session to the course.
     * Ensures only one session per day.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            throw new IllegalArgumentException("A session already exists for this date.");
        }
        Session session = new Session(date);
        sessions.add(session);
        return sessions;
    }

    /**
     * Cancels a session if no participants are registered.
     * @param date The date of the session to cancel.
     * @return True if the session was canceled, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream().filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false;
        }
        sessions.remove(session);
        return true;
    }

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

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
     * Assigns a trainer to the session.
     * @param trainer The trainer to assign.
     * @param today The current date.
     * @return True if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer trainer, Date today) {
        if (today.after(date)) {
            return false; // Cannot assign after the session date
        }
        this.trainer = trainer;
        return true;
    }

    /**
     * Replaces the current trainer for the session.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return True if the trainer was replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.after(date)) {
            return false; // Cannot replace after the session date
        }
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for the session.
     * Ensures no duplicate enrollments.
     * @param participant The participant to register.
     * @param today The current date.
     * @return True if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant participant, Date today) {
        if (today.after(date)) {
            return false; // Cannot register after the session date
        }
        if (registeredParticipants.contains(participant)) {
            return false; // Prevent duplicate registrations
        }
        registeredParticipants.add(participant);
        return true;
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(registeredParticipants);
    }

    public Trainer getTrainer() {
        return trainer;
    }
}

/**
 * Represents a sector in the school.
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

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a document associated with a course.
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
 * Abstract class representing a person.
 */
public abstract class Person {
    private String id;

    public String getId() {
        return id;
    }

    public Person(String id) {
        this.id = id;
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

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:31:18
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R123_School_sample12\src\FJC.java:253: 错误: 类 Person 是公共的, 应在名为 Person.java 的文件中声明
public abstract class Person {
                ^
1 个错误
=== END COMPILE LOG ===*/
