import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a course in the school.
 */
class Course {
    private String id;
    private Sector sector;
    private Map<String, Session> sessions; // Date as key
    private List<String> documents; // List of document names

public Course() {
        this.sessions = new HashMap<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new HashMap<>();
        this.documents = new ArrayList<>();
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
        if (sessions.containsKey(date)) {
            return false; // Session already exists
        }
        Session session = new Session(date);
        sessions.put(date, session);
        return true;
    }

    public boolean cancelSession(String date) {
        Session session = sessions.get(date);
        if (session != null && session.getParticipants().isEmpty()) {
            sessions.remove(date);
            return true;
        }
        return false; // Cannot cancel if participants are registered
    }

    public List<String> getSessions() {
        return new ArrayList<>(sessions.keySet());
    }

    public boolean uploadDocument(String documentName) {
        if (!documents.contains(documentName)) {
            documents.add(documentName);
            return true;
        }
        return false; // Document already exists
    }

    public boolean deleteDocument(String documentName) {
        return documents.remove(documentName);
    }
}

/**
 * Represents a sector that contains multiple courses.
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
 * Represents a session of a course.
 */
class Session {
    private String date;
    private Trainer trainer;
    private List<Participant> participants;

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

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public boolean registerParticipant(Participant participant) {
        if (!participants.contains(participant)) {
            participants.add(participant);
            return true;
        }
        return false; // Participant already registered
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

// School management methods can be added to a separate School class as needed
/*=== COMPILE LOG ===
2025-06-30 09:30:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
