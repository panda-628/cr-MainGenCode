import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Represents a course in the school system.
 */
class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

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
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = sector;
        if (sector != null) {
            sector.addCourse(this);
        }
    }

    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Adds a session to the course if the date is not already taken.
     * @param date the date of the session in yyyy-MM-dd format
     * @return updated list of sessions
     */
    public List<Session> addSession(String date) {
        if (sessions.stream().noneMatch(s -> s.getDate().equals(date))) {
            Session newSession = new Session(date, this);
            sessions.add(newSession);
            return sessions;
        }
        return null; // or throw an exception
    }

    /**
     * Cancels a session if there are no participants registered.
     * @param date the date of the session to cancel
     * @return true if cancellation was successful, otherwise false
     */
    public boolean cancelSession(String date) {
        Optional<Session> sessionToCancel = sessions.stream()
                .filter(s -> s.getDate().equals(date) && s.getParticipants().isEmpty())
                .findFirst();
        if (sessionToCancel.isPresent()) {
            sessions.remove(sessionToCancel.get());
            return true;
        }
        return false;
    }
}

/**
 * Represents a sector that contains courses.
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
 * Represents a trainer who can lead sessions.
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
 * Represents a participant who can register for sessions.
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
 * Represents a session of a course.
 */
class Session {
    private String date;
    private Course course;
    private Trainer trainer;
    private List<Participant> participants = new ArrayList<>();

public Session() {
    }
    public Session(String date, Course course) {
        this.date = date;
        this.course = course;
    }

    public String getDate() {
        return date;
    }

    public Course getCourse() {
        return course;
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

    /**
     * Registers a participant for the session.
     * @param participant the participant to register
     * @return true if registration was successful, otherwise false
     */
    public boolean registerParticipant(Participant participant) {
        if (!participants.contains(participant)) {
            participants.add(participant);
            return true;
        }
        return false;
    }
}

// Example usage
 class SchoolSystem {
public SchoolSystem() {
    }
    public static void main(String[] args) {
        // Example code to demonstrate the system can be added here.
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:26:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
