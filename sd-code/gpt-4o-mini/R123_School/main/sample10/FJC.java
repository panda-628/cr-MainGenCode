import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents a session for a course on a specific date.
 */
class Session {
    private String date;
    private List<Participant> participants;

    public Session(String date) {
        this.date = date;
        this.participants = new ArrayList<>();
    }

    public String getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    /**
     * Adds a participant to the session if not already enrolled.
     * @param participant The participant to enroll.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean addParticipant(Participant participant) {
        for (Participant p : participants) {
            if (p.getId().equals(participant.getId())) {
                return false; // Participant already enrolled
            }
        }
        participants.add(participant);
        return true;
    }

    /**
     * Cancels the session only if there are no participants.
     * @return true if the session is successfully canceled, false otherwise.
     */
    public boolean cancelSession() {
        if (participants.isEmpty()) {
            return true; // Session canceled
        }
        return false; // Cannot cancel, participants are enrolled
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

    public void setId(String id) {
        this.id = id;
    }
}

/**
 * Represents a sector with a unique ID and a list of courses.
 */
class Sector {
    private String id;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false; // Course already exists in the sector
    }

    public boolean removeCourse(Course course) {
        return courses.remove(course);
    }
}

/**
 * Represents a course with a unique ID, its sessions, a trainer, and a sector.
 */
class Course {
    private String id;
    private List<Session> sessions;
    private Trainer trainer;
    private Sector sector;

public Course() {
        this.sessions = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        if (this.sector != null) {
            this.sector.removeCourse(this); // Remove from current sector
        }
        this.sector = sector;
        if (sector != null) {
            sector.addCourse(this); // Add to new sector
        }
    }

    /**
     * Adds a session to the course on a specific date.
     * @param date The date of the session in format yyyy-MM-dd.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(String date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session already exists on this date
            }
        }
        sessions.add(new Session(date));
        return sessions; // Return updated sessions
    }

    /**
     * Cancels a session on a specific date if no participants are enrolled.
     * @param date The date of the session to cancel.
     * @return true if the session is successfully canceled, false otherwise.
     */
    public boolean cancelSession(String date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return session.cancelSession(); // Attempt to cancel the session
            }
        }
        return false; // No session found on this date
    }
}

/**
 * Represents the school that manages courses, sectors, trainers, and participants.
 */
class School {
    private Map<String, Course> courses;
    private Map<String, Trainer> trainers;
    private Map<String, Sector> sectors;

    public School() {
        this.courses = new HashMap<>();
        this.trainers = new HashMap<>();
        this.sectors = new HashMap<>();
    }

    /**
     * Adds a new course to the school.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        if (!courses.containsKey(id)) {
            courses.put(id, new Course(id));
            return true;
        }
        return false; // Course ID already exists
    }

    /**
     * Assigns a course to a sector. If the course is already assigned, it removes it from the current sector.
     * @param courseId The unique ID of the course.
     * @param sectorId The unique ID of the sector.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course != null && sector != null) {
            course.setSector(sector);
            return true;
        }
        return false; // Course or sector not found
    }

    /**
     * Assigns or replaces a trainer for a session before it starts.
     * @param courseId The unique ID of the course.
     * @param date The date of the session.
     * @param trainerId The unique ID of the trainer.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean assignTrainerForSession(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.get(trainerId);
        if (course != null && trainer != null) {
            course.setTrainer(trainer);
            return true;
        }
        return false; // Course or trainer not found
    }

    /**
     * Registers a participant for a session.
     * @param courseId The unique ID of the course.
     * @param date The date of the session.
     * @param participantId The unique ID of the participant.
     * @return true if the registration is successful, false otherwise.
     */
    public boolean registerParticipantForSession(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        if (course != null) {
            for (Session session : course.getSessions()) {
                if (session.getDate().equals(date)) {
                    return session.addParticipant(new Participant(participantId));
                }
            }
        }
        return false; // Course or session not found
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:15:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
