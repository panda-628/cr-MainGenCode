import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a school that manages courses, sessions, and other related details.
 */
 class School {
    private List<Course> courses;
    private List<Sector> sectors;

    /**
     * Initializes a new instance of the School class.
     */
    public School() {
        courses = new ArrayList<>();
        sectors = new ArrayList<>();
    }

    /**
     * Retrieves the list of courses in the school.
     * @return A list of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Retrieves the list of sectors in the school.
     * @return A list of sectors.
     */
    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course with a unique ID.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully; otherwise, false.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(course -> course.getId().equals(id))) {
            return false;
        }
        Course newCourse = new Course(id);
        courses.add(newCourse);
        return true;
    }

    /**
     * Assigns a course to a sector. Removes the course from its current sector if necessary.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return The updated list of courses or null if the course is not found.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream().filter(c -> c.getId().equals(courseId)).findFirst().orElse(null);
        if (course == null) {
            return null;
        }

        Sector sector = sectors.stream().filter(s -> s.getId().equals(sectorId)).findFirst().orElse(null);
        if (sector == null) {
            return null;
        }

        course.setSector(sector);
        return courses;
    }
}

/**
 * Represents a course with sessions, documents, and a sector.
 */
class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    /**
     * Initializes a new instance of the Course class.
     * @param id The unique ID of the course.
     */
    public Course(String id) {
        this.id = id;
        documents = new ArrayList<>();
        sessions = new ArrayList<>();
    }

    /**
     * Retrieves the unique ID of the course.
     * @return The unique ID of the course.
     */
    public String getId() {
        return id;
    }

    /**
     * Retrieves the list of sessions for this course.
     * @return A list of sessions.
     */
    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Retrieves the sector to which this course is assigned.
     * @return The sector to which this course is assigned.
     */
    public Sector getSector() {
        return sector;
    }

    /**
     * Assigns a sector to this course.
     * @param s The sector to assign.
     */
    public void setSector(Sector s) {
        this.sector = s;
    }

    /**
     * Adds a session to this course for a specific date.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return sessions;
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session for a specific date if it has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session is canceled successfully; otherwise, false.
     */
    public boolean cancelSession(Date date) {
        Session session = sessions.stream().filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false;
        }
        sessions.remove(session);
        return true;
    }

    /**
     * Adds a document to this course.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from this course.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

/**
 * Represents a session with a date, a list of participants, and a trainer.
 */
class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    /**
     * Initializes a new instance of the Session class.
     * @param date The date of the session.
     */
    public Session(Date date) {
        this.date = date;
        registeredParticipants = new ArrayList<>();
    }

    /**
     * Retrieves the date of this session.
     * @return The date of this session.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Retrieves the list of participants registered for this session.
     * @return A list of participants.
     */
    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    /**
     * Retrieves the trainer leading this session.
     * @return The trainer leading this session.
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session for a specific date.
     * @param t The trainer to assign.
     * @param today The current date to check if the assignment can be made.
     * @return true if the trainer is assigned successfully; otherwise, false.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (today.after(date)) {
            return false;
        }
        trainer = t;
        return true;
    }

    /**
     * Replaces the trainer for this session for a specific date.
     * @param newTrainer The new trainer to replace the current one.
     * @param today The current date to check if the replacement can be made.
     * @return true if the trainer is replaced successfully; otherwise, false.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.after(date)) {
            return false;
        }
        trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for this session for a specific date.
     * @param p The participant to register.
     * @param today The current date to check if the registration can be made.
     * @return true if the participant is registered successfully; otherwise, false.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (today.after(date) || registeredParticipants.contains(p)) {
            return false;
        }
        registeredParticipants.add(p);
        return true;
    }
}

/**
 * Represents a sector with a unique ID.
 */
class Sector {
    private String id;

    /**
     * Initializes a new instance of the Sector class.
     * @param id The unique ID of the sector.
     */
    public Sector(String id) {
        this.id = id;
    }

    /**
     * Retrieves the unique ID of the sector.
     * @return The unique ID of the sector.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a document with a name.
 */
class Document {
    private String name;

    /**
     * Initializes a new instance of the Document class.
     * @param name The name of the document.
     */
    public Document(String name) {
        this.name = name;
    }

    /**
     * Retrieves the name of the document.
     * @return The name of the document.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The new name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a person with a unique ID.
 */
abstract class Person {
    private String id;

    /**
     * Initializes a new instance of the Person class.
     * @param id The unique ID of the person.
     */
    public Person(String id) {
        this.id = id;
    }

    /**
     * Retrieves the unique ID of the person.
     * @return The unique ID of the person.
     */
    public String getId() {
        return id;
    }
}

/**
 * Represents a participant with a unique ID.
 */
class Participant extends Person {
    /**
     * Initializes a new instance of the Participant class.
     * @param id The unique ID of the participant.
     */
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer with a unique ID and a contractor status.
 */
class Trainer extends Person {
    private boolean isContractor;

    /**
     * Initializes a new instance of the Trainer class.
     * @param id The unique ID of the trainer.
     */
    public Trainer(String id) {
        super(id);
        this.isContractor = false;
    }

    /**
     * Retrieves the contractor status of the trainer.
     * @return true if the trainer is a contractor; otherwise, false.
     */
    public boolean isContractor() {
        return isContractor;
    }

    /**
     * Sets the contractor status of the trainer.
     * @param flag The new contractor status.
     */
    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:37:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
