import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a course in the school system.
 */
class Course {
    private String id;
    private Set<String> sessions;
    private Trainer trainer;
    private List<String> documents;
    private Sector sector;

public Course() {
        this.sessions = new HashSet<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new HashSet<>();
        this.documents = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Set<String> getSessions() {
        return sessions;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public boolean addSession(String date) {
        if (sessions.add(date)) {
            return true;
        }
        return false; // Session already exists for the date
    }

    public boolean cancelSession(String date) {
        return sessions.remove(date);
    }

    public boolean registerParticipant(Participant participant, String date) {
        // Logic to register a participant (not shown here)
        return true; // For demonstration purposes
    }

    public boolean assignTrainer(Trainer trainer) {
        if (trainer != null) {
            this.trainer = trainer;
            return true;
        }
        return false;
    }

    public void addDocument(String document) {
        documents.add(document);
    }

    public void removeDocument(String document) {
        documents.remove(document);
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

    public List<Course> getCourses() {
        return courses;
    }

    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setSector(this);
            return true;
        }
        return false; // Course already in sector
    }

    public boolean removeCourse(Course course) {
        if (courses.remove(course)) {
            course.setSector(null);
            return true;
        }
        return false; // Course was not found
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
 * Represents a session of a course, including participants and a trainer.
 */
class Session {
    private String date;
    private Course course;
    private Trainer trainer;
    private Set<Participant> participants;

public Session() {
        this.participants = new HashSet<>();
    }
    public Session(String date, Course course) {
        this.date = date;
        this.course = course;
        this.participants = new HashSet<>();
    }

    public String getDate() {
        return date;
    }

    public Course getCourse() {
        return course;
    }

    public boolean addParticipant(Participant participant) {
        return participants.add(participant); // Adds participant if not already enrolled
    }

    public boolean cancelParticipant(Participant participant) {
        return participants.remove(participant); // Removes participant if exists
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:25:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
