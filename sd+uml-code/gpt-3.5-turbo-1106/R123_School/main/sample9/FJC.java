import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Add a new course to the school.
     * @param id The unique ID of the course to be added.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        Course newCourse = new Course(id);
        return courses.add(newCourse);
    }

    /**
     * Assign a course to a sector.
     * @param courseId The ID of the course to be assigned.
     * @param sectorId The ID of the sector to which the course will be assigned.
     * @return true if the assignment is successful, false otherwise.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream().filter(c -> c.getId().equals(courseId)).findFirst().orElse(null);
        Sector sector = sectors.stream().filter(s -> s.getId().equals(sectorId)).findFirst().orElse(null);
        if (course != null && sector != null) {
            course.setSector(sector);
            return courses;
        }
        return null;
    }
}

class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector s) {
        this.sector = s;
    }

    /**
     * Add a new session to the course.
     * @param date The date of the new session.
     * @return The updated list of sessions for the course.
     */
    public List<Session> addSession(Date date) {
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancel a session for the course.
     * @param date The date of the session to be cancelled.
     * @return true if the cancellation is successful, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream().filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session != null && session.getParticipants().isEmpty()) {
            sessions.remove(session);
            return true;
        }
        return false;
    }

    /**
     * Add a document to the course.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the course.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assign a trainer to lead the session.
     * @param t The trainer to be assigned.
     * @param today The current date.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (trainer == null || (today.before(date) || today.equals(date))) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replace the trainer for the session.
     * @param newTrainer The new trainer to be assigned.
     * @param today The current date.
     * @return true if the replacement is successful, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.before(date) || today.equals(date)) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Register a participant for the session.
     * @param p The participant to be registered.
     * @param today The current date.
     * @return true if the registration is successful, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (!registeredParticipants.contains(p) && (today.before(date) || today.equals(date))) {
            registeredParticipants.add(p);
            return true;
        }
        return false;
    }
}

class Sector {
    private String id;

    public String getId() {
        return id;
    }
}

class Document {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

abstract class Person {
    private String id;

    public String getId() {
        return id;
    }
}

class Participant extends Person {
}

class Trainer extends Person {
    private boolean isContractor;

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-29 04:10:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
