import java.util.*;

/**
 * Represents a school that manages courses, sectors, trainers, participants, and sessions.
 */
 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();

    /**
     * Adds a new course with a unique ID.
     * @param courseId The unique ID of the course.
     * @return True if the course was added successfully; otherwise, false.
     */
public School() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false;
        }
        courses.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a sector. If the course is already assigned to another sector, it is removed from the old sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return True if the assignment was successful; otherwise, false.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.computeIfAbsent(sectorId, id -> new Sector(sectorId));

        if (course == null || sector == null) {
            return false;
        }

        // Remove course from the old sector if it exists
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }

        // Assign course to the new sector
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }

    /**
     * Manages the session schedule of a course by adding or canceling sessions.
     * @param courseId The ID of the course.
     * @param action The action to perform ("add" or "cancel").
     * @param date The date of the session (format: yyyy-MM-dd).
     * @return The updated list of sessions for the course, or null if the operation fails.
     */
    public List<Session> manageSessionSchedule(String courseId, String action, String date) {
        Course course = courses.get(courseId);
        if (course == null) {
            return null;
        }

        switch (action.toLowerCase()) {
            case "add":
                return course.addSession(date) ? course.getSessions() : null;
            case "cancel":
                return course.cancelSession(date) ? course.getSessions() : null;
            default:
                return null;
        }
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param trainerId The ID of the trainer.
     * @return True if the operation was successful; otherwise, false.
     */
    public boolean assignOrReplaceTrainer(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.computeIfAbsent(trainerId, id -> new Trainer(trainerId));

        if (course == null || trainer == null) {
            return false;
        }

        Session session = course.getSessionByDate(date);
        if (session == null) {
            return false;
        }

        session.setTrainer(trainer);
        return true;
    }

    /**
     * Registers a participant for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param participantId The ID of the participant.
     * @return True if the registration was successful; otherwise, false.
     */
    public boolean registerParticipant(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        Participant participant = participants.computeIfAbsent(participantId, id -> new Participant(participantId));

        if (course == null || participant == null) {
            return false;
        }

        Session session = course.getSessionByDate(date);
        if (session == null) {
            return false;
        }

        return session.addParticipant(participant);
    }
}

/**
 * Represents a course with a unique ID, sessions, and documents.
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

    public List<Session> getSessions() {
        return new ArrayList<>(sessions.values());
    }

    public Session getSessionByDate(String date) {
        return sessions.get(date);
    }

    public boolean addSession(String date) {
        if (sessions.containsKey(date)) {
            return false;
        }
        sessions.put(date, new Session(date));
        return true;
    }

    public boolean cancelSession(String date) {
        Session session = sessions.get(date);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false;
        }
        sessions.remove(date);
        return true;
    }
}

/**
 * Represents a sector with a unique ID and a list of courses.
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

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a session of a course with a date, trainer, and participants.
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

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Set<Participant> getParticipants() {
        return participants;
    }

    public boolean addParticipant(Participant participant) {
        return participants.add(participant);
    }
}

/**
 * Represents a trainer with a unique ID.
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
 * Represents a participant with a unique ID.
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
 * Represents a document with a name.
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
2025-06-29 09:07:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
