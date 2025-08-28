import java.util.*;

/**
 * Represents a school that manages courses, sectors, trainers, and participants.
 */
 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();

    /**
     * Adds a new course to the school.
     * @param courseId The unique ID of the course to add.
     * @return true if the course was successfully added, false if a course with the same ID already exists.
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
     * Assigns a course to a sector. If the course is already assigned to another sector, it is removed from the previous sector.
     * @param courseId The unique ID of the course to assign.
     * @param sectorId The unique ID of the sector to assign the course to.
     * @return true if the assignment was successful, false if the course or sector does not exist.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);

        if (course == null || sector == null) {
            return false;
        }

        // Remove course from its current sector if assigned
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }

        // Assign course to the new sector
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }

    /**
     * Adds or cancels a session for a course.
     * @param courseId The unique ID of the course.
     * @param date The session date in "yyyy-MM-dd" format.
     * @param action "add" to add a session, "cancel" to cancel a session.
     * @return A list of updated sessions for the course, or null if the operation fails.
     */
    public List<String> manageSessionSchedule(String courseId, String date, String action) {
        Course course = courses.get(courseId);
        if (course == null) {
            return null;
        }

        if ("add".equalsIgnoreCase(action)) {
            return course.addSession(date) ? course.getSessions() : null;
        } else if ("cancel".equalsIgnoreCase(action)) {
            return course.cancelSession(date) ? course.getSessions() : null;
        }
        return null;
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param courseId The unique ID of the course.
     * @param date The session date in "yyyy-MM-dd" format.
     * @param trainerId The unique ID of the trainer.
     * @return true if the trainer was successfully assigned, false otherwise.
     */
    public boolean assignOrReplaceTrainer(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        return course.assignTrainer(date, trainerId);
    }

    /**
     * Registers a participant for a session.
     * @param courseId The unique ID of the course.
     * @param date The session date in "yyyy-MM-dd" format.
     * @param participantId The unique ID of the participant.
     * @return true if the participant was successfully registered, false otherwise.
     */
    public boolean registerParticipant(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        return course.registerParticipant(date, participantId);
    }
}

/**
 * Represents a course with a unique ID, sessions, and associated documents.
 */
class Course {
    private String id;
    private Sector sector;
    private Map<String, Session> sessions = new HashMap<>();
    private Set<String> documents = new HashSet<>();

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

    public List<String> getSessions() {
        return new ArrayList<>(sessions.keySet());
    }

    /**
     * Adds a session to the course.
     * @param date The session date in "yyyy-MM-dd" format.
     * @return true if the session was successfully added, false if a session already exists on the given date.
     */
    public boolean addSession(String date) {
        if (sessions.containsKey(date)) {
            return false;
        }
        sessions.put(date, new Session(date));
        return true;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The session date in "yyyy-MM-dd" format.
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
     * @param date The session date in "yyyy-MM-dd" format.
     * @param trainerId The unique ID of the trainer.
     * @return true if the trainer was successfully assigned, false if the session does not exist.
     */
    public boolean assignTrainer(String date, String trainerId) {
        Session session = sessions.get(date);
        if (session == null) {
            return false;
        }
        session.setTrainer(new Trainer(trainerId));
        return true;
    }

    /**
     * Registers a participant for a session.
     * @param date The session date in "yyyy-MM-dd" format.
     * @param participantId The unique ID of the participant.
     * @return true if the participant was successfully registered, false otherwise.
     */
    public boolean registerParticipant(String date, String participantId) {
        Session session = sessions.get(date);
        if (session == null) {
            return false;
        }
        return session.addParticipant(new Participant(participantId));
    }
}

/**
 * Represents a sector with a unique ID and a list of courses.
 */
class Sector {
    private String id;
    private Set<Course> courses = new HashSet<>();

public Sector() {
    }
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
 * Represents a session with a date, trainer, and participants.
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
/*=== COMPILE LOG ===
2025-06-29 09:08:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
