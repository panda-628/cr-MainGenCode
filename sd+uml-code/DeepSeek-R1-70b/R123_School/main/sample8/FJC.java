import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a school that manages courses, sectors, and sessions.
 */
class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
    }

    /**
     * Adds a new course to the school if it does not already exist.
     * @param id The unique ID of the course to add.
     * @return true if the course was added successfully, false otherwise.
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
     * Assigns a course to a sector, removing it from its current sector if necessary.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign to.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) {
            return false;
        }
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }

    private Course findCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSectorById(String id) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(id)) {
                return sector;
            }
        }
        return null;
    }
}

/**
 * Represents a course offered by the school.
 */
class Course {
    private String id;
    private List<Document> documents;
    private List<Session> sessions;
    private Sector sector;

    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }

    public List<Session> getSessions() {
        return new ArrayList<>(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Adds a new session to this course if no session exists on the same date.
     * @param date The date of the session to add.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(LocalDate date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return sessions;
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session on the specified date if it has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled, false otherwise.
     */
    public boolean cancelSession(LocalDate date) {
        Session session = sessions.stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst()
                .orElse(null);
        if (session == null) {
            return false;
        }
        if (session.getParticipants().isEmpty()) {
            sessions.remove(session);
            return true;
        }
        return false;
    }

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

/**
 * Represents a session of a course.
 */
class Session {
    private LocalDate date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(LocalDate date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
    }

    public LocalDate getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return new ArrayList<>(registeredParticipants);
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session if the session is in the future.
     * @param trainer The trainer to assign.
     * @param today The current date to check against.
     * @return true if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer trainer, LocalDate today) {
        if (date.isBefore(today) || date.equals(today)) {
            return false;
        }
        this.trainer = trainer;
        return true;
    }

    /**
     * Replaces the current trainer with a new one if the session is in the future.
     * @param newTrainer The new trainer to assign.
     * @param today The current date to check against.
     * @return true if the trainer was replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (date.isBefore(today) || date.equals(today)) {
            return false;
        }
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for this session if they are not already registered.
     * @param participant The participant to register.
     * @param today The current date to check against.
     * @return true if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant participant, LocalDate today) {
        if (date.isBefore(today) || date.equals(today)) {
            return false;
        }
        if (registeredParticipants.contains(participant)) {
            return false;
        }
        registeredParticipants.add(participant);
        return true;
    }
}

/**
 * Represents a sector to which courses can be assigned.
 */
class Sector {
    private String id;
    private List<Course> courses;

    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a document used by a course.
 */
class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Abstract base class for all people (participants and trainers).
 */
abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

/**
 * Represents a participant who can enroll in sessions.
 */
class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer who can lead sessions.
 */
class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:56:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
