import java.util.*;

/**
 * Represents a school system for managing courses, sectors, and sessions.
 */
 class SchoolSystem {

    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();

    /**
     * Adds a new course with a unique ID.
     * @param courseId The unique ID of the course.
     * @return true if the course was successfully added, false if the ID is not unique.
     */
public SchoolSystem() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false;
        }
        courses.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a sector. If the course is already assigned to another sector, it is removed first.
     * @param courseId The unique ID of the course.
     * @param sectorId The unique ID of the sector.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.computeIfAbsent(sectorId, k -> new Sector(sectorId));

        if (course == null || sector == null) {
            return false;
        }

        // Remove course from its current sector if any
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }

        // Assign course to the new sector
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }
}

/**
 * Represents a course in the school system.
 */
class Course {
    private String id;
    private Sector sector;
    private Map<String, Session> sessions = new HashMap<>();
    private List<Document> documents = new ArrayList<>();

public Course() {
    }
    public Course(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Adds a session to the course if no session exists for the given date.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @return The updated list of sessions.
     */
    public List<String> addSession(String date) {
        if (!sessions.containsKey(date)) {
            sessions.put(date, new Session(date));
        }
        return new ArrayList<>(sessions.keySet());
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was successfully canceled, false otherwise.
     */
    public boolean cancelSession(String date) {
        Session session = sessions.get(date);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false;
        }
        sessions.remove(date);
        return true;
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param date The date of the session.
     * @param trainer The trainer to assign.
     * @return true if the trainer was successfully assigned, false otherwise.
     */
    public boolean assignTrainer(String date, Trainer trainer) {
        Session session = sessions.get(date);
        if (session == null) {
            return false;
        }
        session.assignTrainer(trainer);
        return true;
    }

    /**
     * Registers a participant for a session.
     * @param date The date of the session.
     * @param participant The participant to register.
     * @return true if the participant was successfully registered, false otherwise.
     */
    public boolean registerParticipant(String date, Participant participant) {
        Session session = sessions.get(date);
        if (session == null || session.getParticipants().contains(participant)) {
            return false;
        }
        session.addParticipant(participant);
        return true;
    }

    // Getter and Setter methods
    public Map<String, Session> getSessions() {
        return sessions;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

/**
 * Represents a sector in the school system.
 */
class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    /**
     * Adds a course to the sector.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the sector.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    // Getter and Setter methods
    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a session in a course.
 */
class Session {
    private String date;
    private Trainer trainer;
    private Set<Participant> participants = new HashSet<>();

public Session() {
    }
    public Session(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to the session.
     * @param trainer The trainer to assign.
     */
    public void assignTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Set<Participant> getParticipants() {
        return participants;
    }

    /**
     * Adds a participant to the session.
     * @param participant The participant to add.
     */
    public void addParticipant(Participant participant) {
        participants.add(participant);
    }

    /**
     * Removes a participant from the session.
     * @param participant The participant to remove.
     */
    public void removeParticipant(Participant participant) {
        participants.remove(participant);
    }
}

/**
 * Represents a trainer in the school system.
 */
class Trainer {
    private String id;

public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in the school system.
 */
class Participant {
    private String id;

public Participant() {
    }
    public Participant(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

/**
 * Represents a document used in a course.
 */
class Document {
    private String name;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:12:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
