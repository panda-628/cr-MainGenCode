import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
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
     * Adds a new course with a unique case-sensitive ID.
     * @param id The ID of the course to add.
     * @return true if the course was added, false if a course with the same ID exists.
     */
    public boolean addCourse(String id) {
        boolean exists = courses.stream().anyMatch(c -> c.getId().equals(id));
        if (!exists) {
            courses.add(new Course(id));
            return true;
        }
        return false;
    }

    /**
     * Assigns a course to a sector, ensuring the course belongs to exactly one sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the target sector.
     * @return The updated list of courses in the sector, or an empty list if course/sector not found.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course != null && sector != null) {
            course.setSector(sector);
            return new ArrayList<>(sector.getCourses());
        }
        return Collections.emptyList();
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
        if (this.sector != null) {
            this.sector.getCourses().remove(this);
        }
        this.sector = sector;
        if (sector != null && !sector.getCourses().contains(this)) {
            sector.getCourses().add(this);
        }
    }

    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }

    public void addDocument(Document doc) {
        if (!documents.contains(doc)) {
            documents.add(doc);
        }
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    /**
     * Adds a session to this course if no session exists for the same date.
     * @param dateStr The date of the session in "yyyy-MM-dd" format.
     * @return The updated list of sessions for this course.
     */
    public List<Session> addSession(String dateStr) {
        LocalDate date = parseDate(dateStr);
        if (date == null) return new ArrayList<>(sessions);
        
        boolean exists = sessions.stream().anyMatch(s -> s.getDate().equals(date));
        if (!exists) {
            sessions.add(new Session(date));
        }
        return new ArrayList<>(sessions);
    }

    /**
     * Cancels a session on the specified date if it has no participants.
     * @param dateStr The date of the session in "yyyy-MM-dd" format.
     * @return true if the session was canceled, false otherwise.
     */
    public boolean cancelSession(String dateStr) {
        LocalDate date = parseDate(dateStr);
        if (date == null) return false;
        
        Optional<Session> sessionToCancel = sessions.stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst();
        if (sessionToCancel.isPresent()) {
            Session session = sessionToCancel.get();
            if (session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true;
            }
        }
        return false;
    }

    private LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}

class Session {
    private LocalDate date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(LocalDate date) {
        this.date = Objects.requireNonNull(date);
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
     * Assigns a trainer to this session if the assignment is done before the session's start date.
     * @param t The trainer to assign.
     * @param today The current date to validate the assignment timing.
     * @return true if the trainer was successfully assigned, false otherwise.
     * @throws NullPointerException if today is null.
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (today.isBefore(date)) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces the current trainer with a new one if the replacement is done before the session's start date.
     * @param newTrainer The new trainer to assign.
     * @param today The current date to validate the replacement timing.
     * @return true if the trainer was successfully replaced, false otherwise.
     * @throws NullPointerException if today is null.
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (today.isBefore(date)) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant in this session if they are not already registered and the current date is before the session's date.
     * @param p The participant to register.
     * @param today The current date to validate registration timing.
     * @return true if registration is successful, false otherwise.
     * @throws NullPointerException if today is null.
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (today.isAfter(date) || registeredParticipants.contains(p)) {
            return false;
        }
        registeredParticipants.add(p);
        return true;
    }
}

class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }
}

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Document document = (Document) o;
        return Objects.equals(name, document.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:51:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
