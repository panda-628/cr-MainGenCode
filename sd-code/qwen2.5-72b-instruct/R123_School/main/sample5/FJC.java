import java.util.*;

/**
 * Represents a school that manages courses, sectors, trainers, and participants.
 */
 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();

    /**
     * Adds a new course with a unique ID.
     * @param courseId The unique ID of the course.
     * @return True if the course was added successfully; false if the ID is not unique.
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
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return True if the assignment was successful; false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) {
            return false;
        }
        return course.assignSector(sector);
    }

    /**
     * Manages the session schedule of a course by adding or canceling sessions.
     * @param courseId The ID of the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @param add True to add a session; false to cancel a session.
     * @return The updated list of session dates for the course.
     */
    public List<String> manageSessionSchedule(String courseId, String date, boolean add) {
        Course course = courses.get(courseId);
        if (course == null) {
            return Collections.emptyList();
        }
        if (add) {
            course.addSession(date);
        } else {
            course.cancelSession(date);
        }
        return course.getSessionDates();
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param trainerId The ID of the trainer.
     * @return True if the trainer was assigned or replaced successfully; false otherwise.
     */
    public boolean assignOrReplaceTrainer(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.get(trainerId);
        if (course == null || trainer == null) {
            return false;
        }
        Session session = course.getSessionByDate(date);
        if (session == null) {
            return false;
        }
        return session.assignTrainer(trainer);
    }

    /**
     * Registers a participant for a session.
     * @param participantId The ID of the participant.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @return True if the participant was registered successfully; false otherwise.
     */
    public boolean registerParticipantForSession(String participantId, String courseId, String date) {
        Course course = courses.get(courseId);
        Participant participant = participants.get(participantId);
        if (course == null || participant == null) {
            return false;
        }
        Session session = course.getSessionByDate(date);
        if (session == null) {
            return false;
        }
        return session.registerParticipant(participant);
    }

    // Getters and setters for courses, sectors, trainers, and participants
    public Map<String, Course> getCourses() {
        return courses;
    }

    public Map<String, Sector> getSectors() {
        return sectors;
    }

    public Map<String, Trainer> getTrainers() {
        return trainers;
    }

    public Map<String, Participant> getParticipants() {
        return participants;
    }
}

/**
 * Represents a course offered by the school.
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

    /**
     * Assigns the course to a sector.
     * @param sector The sector to assign the course to.
     * @return True if the assignment was successful; false otherwise.
     */
    public boolean assignSector(Sector sector) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = sector;
        return sector.addCourse(this);
    }

    /**
     * Adds a session to the course.
     * @param date The date of the session.
     * @return True if the session was added successfully; false otherwise.
     */
    public boolean addSession(String date) {
        if (sessions.containsKey(date)) {
            return false;
        }
        sessions.put(date, new Session(date, this));
        return true;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session.
     * @return True if the session was canceled successfully; false otherwise.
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
     * Uploads a document to the course.
     * @param documentName The name of the document.
     */
    public void uploadDocument(String documentName) {
        documents.add(documentName);
    }

    /**
     * Deletes a document from the course.
     * @param documentName The name of the document.
     */
    public void deleteDocument(String documentName) {
        documents.remove(documentName);
    }

    public Session getSessionByDate(String date) {
        return sessions.get(date);
    }

    public List<String> getSessionDates() {
        return new ArrayList<>(sessions.keySet());
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public Sector getSector() {
        return sector;
    }

    public Set<String> getDocuments() {
        return documents;
    }
}

/**
 * Represents a sector in the school.
 */
class Sector {
    private String id;
    private Set<Course> courses = new HashSet<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    /**
     * Adds a course to the sector.
     * @param course The course to add.
     * @return True if the course was added successfully; false otherwise.
     */
    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    /**
     * Removes a course from the sector.
     * @param course The course to remove.
     * @return True if the course was removed successfully; false otherwise.
     */
    public boolean removeCourse(Course course) {
        return courses.remove(course);
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public Set<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a session of a course.
 */
class Session {
    private String date;
    private Course course;
    private Trainer trainer;
    private Set<Participant> participants = new HashSet<>();

public Session() {
    }
    public Session(String date, Course course) {
        this.date = date;
        this.course = course;
    }

    /**
     * Assigns or replaces a trainer for the session.
     * @param trainer The trainer to assign.
     * @return True if the trainer was assigned or replaced successfully.
     */
    public boolean assignTrainer(Trainer trainer) {
        this.trainer = trainer;
        return true;
    }

    /**
     * Registers a participant for the session.
     * @param participant The participant to register.
     * @return True if the participant was registered successfully; false otherwise.
     */
    public boolean registerParticipant(Participant participant) {
        return participants.add(participant);
    }

    // Getters and setters
    public String getDate() {
        return date;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public Set<Participant> getParticipants() {
        return participants;
    }
}

/**
 * Represents a trainer in the school.
 */
class Trainer {
    private String id;

public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant in the school.
 */
class Participant {
    private String id;

public Participant() {
    }
    public Participant(String id) {
        this.id = id;
    }

    // Getters and setters
    public String getId() {
        return id;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:16:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
