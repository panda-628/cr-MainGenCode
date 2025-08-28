import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a course in the school system.
 */
class Course {
    private String id;
    private List<Session> sessions;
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

    public boolean addSession(String date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return false; // Session already exists for this date
            }
        }
        sessions.add(new Session(date));
        return true;
    }

    public boolean cancelSession(String date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true; // Session canceled successfully
            }
        }
        return false; // Session cannot be canceled
    }
    
    public List<Session> getSessions() {
        return sessions;
    }
}

/**
 * Represents a session in a course.
 */
class Session {
    private String date;
    private List<Participant> participants;
    private Trainer trainer;

public Session() {
        this.participants = new ArrayList<>();
    }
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

    public boolean addParticipant(Participant participant) {
        if (participants.contains(participant)) {
            return false; // Participant already registered
        }
        participants.add(participant);
        return true;
    }

    public boolean removeParticipant(Participant participant) {
        return participants.remove(participant);
    }

    public boolean assignTrainer(Trainer trainer) {
        this.trainer = trainer;
        return true; // Trainer assigned successfully
    }

    public Trainer getTrainer() {
        return trainer;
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
 * Represents a participant in a session.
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
 * Represents a sector in the school system.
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

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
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
2025-06-30 09:31:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
