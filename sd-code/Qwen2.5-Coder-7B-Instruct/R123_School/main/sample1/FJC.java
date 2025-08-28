import java.time.LocalDate;
import java.util.*;

/**
 * Represents a course with a unique ID and details.
 */
 class Course {
    private String courseId;
    private String courseName;
    private List<Session> sessions;
    private Sector sector;

public Course() {
        this.sessions = new ArrayList<>();
        this.sector = null;
    }
    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.sessions = new ArrayList<>();
        this.sector = null;
    }

    /**
     * Add a session to the course.
     * @param session The session to add.
     * @throws IllegalArgumentException If the session date conflicts with existing sessions.
     */
    public void addSession(Session session) {
        if (sessions.stream().anyMatch(s -> s.getSessionDate().equals(session.getSessionDate()))) {
            throw new IllegalArgumentException("Session date conflicts with existing sessions.");
        }
        sessions.add(session);
    }

    /**
     * Cancel a session from the course.
     * @param session The session to cancel.
     * @return true if the session was successfully canceled, false otherwise.
     */
    public boolean cancelSession(Session session) {
        return sessions.remove(session);
    }

    /**
     * Assign a course to a sector.
     * @param sector The sector to assign the course to.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignToSector(Sector sector) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = sector;
        sector.addCourse(this);
        return true;
    }

    // Getters and Setters
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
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
}

/**
 * Represents a sector with a unique ID and details.
 */
 class Sector {
    private String sectorId;
    private String sectorName;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String sectorId, String sectorName) {
        this.sectorId = sectorId;
        this.sectorName = sectorName;
        this.courses = new ArrayList<>();
    }

    /**
     * Add a course to the sector.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Remove a course from the sector.
     * @param course The course to remove.
     * @return true if the course was successfully removed, false otherwise.
     */
    public boolean removeCourse(Course course) {
        return courses.remove(course);
    }

    // Getters and Setters
    public String getSectorId() {
        return sectorId;
    }

    public void setSectorId(String sectorId) {
        this.sectorId = sectorId;
    }

    public String getSectorName() {
        return sectorName;
    }

    public void setSectorName(String sectorName) {
        this.sectorName = sectorName;
    }

    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a session of a course with a specific date.
 */
 class Session {
    private LocalDate sessionDate;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.trainer = null;
        this.participants = new ArrayList<>();
    }
    public Session(LocalDate sessionDate) {
        this.sessionDate = sessionDate;
        this.trainer = null;
        this.participants = new ArrayList<>();
    }

    /**
     * Assign or replace a trainer for the session.
     * @param trainer The trainer to assign or replace.
     */
    public void assignTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    /**
     * Register a participant for the session.
     * @param participant The participant to register.
     * @return true if the registration was successful, false otherwise.
     */
    public boolean registerParticipant(Participant participant) {
        return participants.add(participant);
    }

    // Getters and Setters
    public LocalDate getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(LocalDate sessionDate) {
        this.sessionDate = sessionDate;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public List<Participant> getParticipants() {
        return participants;
    }
}

/**
 * Represents a trainer with a unique ID and details.
 */
 class Trainer {
    private String trainerId;
    private String trainerName;
    private List<Session> sessions;

public Trainer() {
        this.sessions = new ArrayList<>();
    }
    public Trainer(String trainerId, String trainerName) {
        this.trainerId = trainerId;
        this.trainerName = trainerName;
        this.sessions = new ArrayList<>();
    }

    /**
     * Add a session to the trainer's schedule.
     * @param session The session to add.
     */
    public void addSession(Session session) {
        sessions.add(session);
    }

    // Getters and Setters
    public String getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public List<Session> getSessions() {
        return sessions;
    }
}

/**
 * Represents a participant with a unique ID and details.
 */
 class Participant {
    private String participantId;
    private String participantName;

public Participant() {
    }
    public Participant(String participantId, String participantName) {
        this.participantId = participantId;
        this.participantName = participantName;
    }

    // Getters and Setters
    public String getParticipantId() {
        return participantId;
    }

    public void setParticipantId(String participantId) {
        this.participantId = participantId;
    }

    public String getParticipantName() {
        return participantName;
    }

    public void setParticipantName(String participantName) {
        this.participantName = participantName;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:30:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
