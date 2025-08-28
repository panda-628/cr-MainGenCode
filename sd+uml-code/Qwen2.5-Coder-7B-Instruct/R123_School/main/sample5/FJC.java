import java.util.*;
import java.util.stream.Collectors;

 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course to the school.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        return courses.add(new Course(id));
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The unique ID of the course.
     * @param sectorId The unique ID of the sector.
     * @return The updated list of courses.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream().filter(c -> c.getId().equals(courseId)).findFirst().orElse(null);
        if (course != null) {
            Sector sector = sectors.stream().filter(s -> s.getId().equals(sectorId)).findFirst().orElse(null);
            if (sector != null) {
                Course oldSectorCourse = sectors.stream()
                        .flatMap(s -> s.getCourses().stream())
                        .filter(c -> c.getId().equals(courseId))
                        .findFirst()
                        .orElse(null);
                if (oldSectorCourse != null) {
                    sectors.forEach(s -> s.getCourses().removeIf(c -> c.getId().equals(courseId)));
                }
                course.setSector(sector);
                sector.getCourses().add(course);
            }
        }
        return courses;
    }
}

class Course {
    private String id;
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    /**
     * Returns the unique ID of the course.
     * @return The unique ID of the course.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the list of sessions for this course.
     * @return The list of sessions.
     */
    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Returns the sector to which the course is assigned.
     * @return The sector.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector to which the course is assigned.
     * @param s The sector.
     */
    public void setSector(Sector s) {
        this.sector = s;
    }

    /**
     * Adds a new session to the course.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (!sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            sessions.add(new Session(date));
        }
        return sessions;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session.
     * @return true if the session is canceled successfully, false otherwise.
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
     * Adds a document to the course.
     * @param doc The document.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the course.
     * @param doc The document.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    /**
     * Returns the date of the session.
     * @return The date of the session.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Returns the list of participants registered for this session.
     * @return The list of participants.
     */
    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    /**
     * Returns the trainer assigned to this session.
     * @return The trainer.
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session.
     * @param t The trainer.
     * @param today The current date.
     * @return true if the trainer is assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (today.before(date)) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces an existing trainer in this session.
     * @param newTrainer The new trainer.
     * @param today The current date.
     * @return true if the trainer is replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.before(date) && trainer != null) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant for this session.
     * @param p The participant.
     * @param today The current date.
     * @return true if the participant is registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (today.before(date) && !registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false;
    }
}

class Sector {
    private String id;

    public Sector(String id) {
        this.id = id;
    }

    /**
     * Returns the unique ID of the sector.
     * @return The unique ID of the sector.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the list of courses assigned to this sector.
     * @return The list of courses.
     */
    public List<Course> getCourses() {
        return new ArrayList<>(); // Assuming this method is implemented elsewhere
    }
}

class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the document.
     * @return The name of the document.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }
}

abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    /**
     * Returns the unique ID of the person.
     * @return The unique ID of the person.
     */
    public String getId() {
        return id;
    }
}

class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        super(id);
    }

    /**
     * Checks if the trainer is a contractor.
     * @return true if the trainer is a contractor, false otherwise.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Sets the contractor status of the trainer.
     * @param flag The contractor status.
     */
    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:40:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
