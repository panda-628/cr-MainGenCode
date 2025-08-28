import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a course with unique ID, sector ID, and a list of sessions.
 */
 class Course {
    private String courseId;
    private String sectorId;
    private List<Session> sessions;

public Course() {
        this.sessions = new ArrayList<>();
    }
    public Course(String courseId) {
        this.courseId = courseId;
        this.sessions = new ArrayList<>();
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getSectorId() {
        return sectorId;
    }

    public void setSectorId(String sectorId) {
        this.sectorId = sectorId;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    /**
     * Adds a new session to the course.
     * @param date The session date.
     * @param trainer The trainer leading the session.
     * @return The updated list of sessions.
     */
    public List<Session> add(LocalDate date, Trainer trainer) {
        sessions.add(new Session(this, date, trainer));
        return sessions;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The session date to cancel.
     * @return True if the session was canceled; otherwise, false.
     */
    public boolean cancel(LocalDate date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true;
            }
        }
        return false;
    }

    /**
     * Assigns a trainer to the session.
     * @param date The session date.
     * @param trainer The trainer to assign.
     * @return True if the trainer was assigned; otherwise, false.
     */
    public boolean assignTrainer(LocalDate date, Trainer trainer) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                session.setTrainer(trainer);
                return true;
            }
        }
        return false;
    }

    /**
     * Registers a participant for a session.
     * @param date The session date.
     * @param participant The participant to register.
     * @return True if the participant was registered; otherwise, false.
     */
    public boolean registerParticipant(LocalDate date, Participant participant) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                if (!session.getParticipants().contains(participant)) {
                    session.getParticipants().add(participant);
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents a sector with unique ID and a list of courses.
 */
 class Sector {
    private String sectorId;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String sectorId) {
        this.sectorId = sectorId;
        this.courses = new ArrayList<>();
    }

    public String getSectorId() {
        return sectorId;
    }

    public void setSectorId(String sectorId) {
        this.sectorId = sectorId;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Adds a course to the sector.
     * @param course The course to add.
     * @return True if the course was added; otherwise, false.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Removes a course from the sector.
     * @param course The course to remove.
     * @return True if the course was removed; otherwise, false.
     */
    public boolean removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            return true;
        }
        return false;
    }
}

/**
 * Represents a session with a date, course, trainer, and a list of participants.
 */
 class Session {
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(Course course, LocalDate date, Trainer trainer) {
        this.course = course;
        this.date = date;
        this.trainer = trainer;
        this.participants = new ArrayList<>();
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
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

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }
}

/**
 * Represents a trainer with a unique ID.
 */
 class Trainer {
    private String trainerId;

public Trainer() {
    }
    public Trainer(String trainerId) {
        this.trainerId = trainerId;
    }

    public String getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }

    /**
     * Assigns a session to the trainer.
     * @param session The session to assign.
     */
    public void assignSession(Session session) {
        // Logic to manage trainer's sessions
    }
}

/**
 * Represents a participant with a unique ID.
 */
 class Participant {
    private String participantId;

public Participant() {
    }
    public Participant(String participantId) {
        this.participantId = participantId;
    }

    public String getParticipantId() {
        return participantId;
    }

    public void setParticipantId(String participantId) {
        this.participantId = participantId;
    }

    /**
     * Enrolls a participant in a session.
     * @param session The session to enroll in.
     */
    public void enrollInSession(Session session) {
        // Logic to manage participant's sessions
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:29:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
