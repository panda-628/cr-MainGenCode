import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course with a unique case-sensitive ID.
     * @param id The unique identifier for the course
     * @return true if course was added successfully, false if ID already exists
     */
    public boolean addCourse(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) return false;
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector and maintains bidirectional relationship.
     * @param courseId Target course ID
     * @param sectorId Destination sector ID
     * @return Updated list of courses in the sector, or empty list if invalid IDs
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream().filter(c -> c.getId().equals(courseId)).findFirst().orElse(null);
        Sector sector = sectors.stream().filter(s -> s.getId().equals(sectorId)).findFirst().orElse(null);
        
        if (course == null || sector == null) return Collections.emptyList();
        
        course.setSector(sector);
        return new ArrayList<>(sector.getCourses());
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
        return sessions;
    }

    public Sector getSector() {
        return sector;
    }

    /**
     * Maintains bidirectional relationship with Sector.
     * @param newSector The new sector to associate
     */
    public void setSector(Sector newSector) {
        if (this.sector != null) this.sector.removeCourse(this);
        this.sector = newSector;
        if (newSector != null) newSector.addCourse(this);
    }

    /**
     * Adds a session to the course with date validation.
     * @param dateStr Session date in "yyyy-MM-dd" format
     * @return Updated session list
     * @throws DateTimeParseException for invalid date format
     */
    public List<Session> addSession(String dateStr) throws DateTimeParseException {
        LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
        boolean exists = sessions.stream().anyMatch(s -> s.getDate().isEqual(date));
        if (!exists) sessions.add(new Session(date));
        return new ArrayList<>(sessions);
    }

    /**
     * Cancels a session if no participants are registered.
     * @param dateStr Target session date
     * @return true if cancellation succeeded
     * @throws DateTimeParseException for invalid date format
     */
    public boolean cancelSession(String dateStr) throws DateTimeParseException {
        LocalDate date = LocalDate.parse(dateStr);
        return sessions.removeIf(s -> s.getDate().isEqual(date) && s.getParticipants().isEmpty());
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    public List<Document> getDocuments() {
        return documents;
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
        return registeredParticipants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns trainer before session start date.
     * @param t Trainer to assign
     * @param today Current reference date
     * @return true if assignment succeeded
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (today.isBefore(date)) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces existing trainer before session start date.
     * @param newTrainer New trainer
     * @param today Current reference date
     * @return true if replacement succeeded
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (today.isBefore(date) && trainer != null) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers participant with duplicate prevention.
     * @param p Participant to register
     * @param today Current reference date
     * @return true if registration succeeded
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (today.isBefore(date) && !registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false;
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
        return courses;
    }

    public void addCourse(Course c) {
        if (!courses.contains(c)) courses.add(c);
    }

    public void removeCourse(Course c) {
        courses.remove(c);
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
}

abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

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

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:50:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
