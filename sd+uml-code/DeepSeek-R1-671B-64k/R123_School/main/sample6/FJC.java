import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
    }

    /**
     * Adds a new course to the school with a unique case-sensitive ID.
     * @param id The case-sensitive unique ID of the course.
     * @return true if the course was added successfully, false if a course with the same ID already exists.
     */
    public boolean addCourse(String id) {
        boolean exists = courses.stream().anyMatch(c -> c.getId().equals(id));
        if (exists) return false;
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector, ensuring the course belongs to exactly one sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the target sector.
     * @return The updated list of courses in the sector, or an empty list if the course or sector is not found.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) return Collections.emptyList();
        course.setSector(sector);
        return new ArrayList<>(sector.getCourses());
    }

    /**
     * Registers a participant in a session of a specific course on a given date.
     * @param courseId The ID of the course.
     * @param sessionDate The date of the session.
     * @param participant The participant to register.
     * @param today The current date to validate the registration timing.
     * @return true if the registration was successful, false otherwise.
     */
    public boolean registerParticipantForSession(String courseId, LocalDate sessionDate, Participant participant, LocalDate today) {
        Course course = findCourseById(courseId);
        if (course == null) return false;
        Optional<Session> sessionOpt = course.getSessions().stream()
            .filter(s -> s.getDate().equals(sessionDate))
            .findFirst();
        if (!sessionOpt.isPresent()) return false;
        return sessionOpt.get().registerParticipant(participant, today);
    }

    private Course findCourseById(String courseId) {
        return courses.stream()
            .filter(c -> c.getId().equals(courseId))
            .findFirst()
            .orElse(null);
    }

    private Sector findSectorById(String sectorId) {
        return sectors.stream()
            .filter(s -> s.getId().equals(sectorId))
            .findFirst()
            .orElse(null);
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

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return new ArrayList<>(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        if (this.sector != null) this.sector.getCourses().remove(this);
        this.sector = sector;
        if (sector != null) sector.getCourses().add(this);
    }

    /**
     * Adds a new session to the course on the specified date if no session exists for that date.
     * @param date The date of the session to add.
     * @return The updated list of sessions for the course.
     */
    public List<Session> addSession(LocalDate date) {
        boolean exists = sessions.stream().anyMatch(s -> s.getDate().equals(date));
        if (!exists) sessions.add(new Session(date));
        return new ArrayList<>(sessions);
    }

    /**
     * Cancels a session on the specified date if there are no registered participants.
     * @param date The date of the session to cancel.
     * @return true if the session was successfully canceled, false otherwise.
     */
    public boolean cancelSession(LocalDate date) {
        Iterator<Session> iterator = sessions.iterator();
        while (iterator.hasNext()) {
            Session session = iterator.next();
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    iterator.remove();
                    return true;
                } else return false;
            }
        }
        return false;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

class Session {
    private LocalDate date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(LocalDate date) {
        this.date = date;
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
     * Assigns a trainer to this session if the assignment date is before the session's date.
     * @param t The trainer to assign.
     * @param today The current date to check against the session's date.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (today.isAfter(date)) return false;
        this.trainer = t;
        return true;
    }

    /**
     * Replaces the current trainer with a new trainer if the replacement date is before the session's date.
     * @param newTrainer The new trainer to assign.
     * @param today The current date to check against the session's date.
     * @return true if the replacement was successful, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (today.isAfter(date)) return false;
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant if not already registered and the current date is before the session's date.
     * @param p The participant to register.
     * @param today The current date for validation.
     * @return true if successful, false otherwise.
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (today.isAfter(date) || registeredParticipants.contains(p)) return false;
        registeredParticipants.add(p);
        return true;
    }
}

class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public void setCourses(List<Course> courses) {
        this.courses = new ArrayList<>(courses);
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

    public void setId(String id) {
        this.id = id;
    }
}

class Participant extends Person {}

class Trainer extends Person {
    private boolean isContractor;

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:51:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
