import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course to the school with the provided unique ID.
     * @param id Case-sensitive unique identifier for the course
     * @return true if course was added successfully, false if ID already exists
     */
    public boolean addCourse(String id) {
        if (id == null || id.isEmpty()) return false;
        if (courses.stream().anyMatch(c -> c.getId().equals(id))) return false;
        return courses.add(new Course(id));
    }

    /**
     * Assigns a course to a sector maintaining single-sector constraint
     * @param courseId Target course identifier
     * @param sectorId Destination sector identifier
     * @return Updated list of courses in the sector, or empty list if invalid IDs
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        
        if (course == null || sector == null) return Collections.emptyList();
        
        Sector current = course.getSector();
        if (current != null) current.getCourses().remove(course);
        
        course.setSector(sector);
        sector.getCourses().add(course);
        return new ArrayList<>(sector.getCourses());
    }

    private Course findCourseById(String id) {
        return courses.stream()
            .filter(c -> c.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    private Sector findSectorById(String id) {
        return sectors.stream()
            .filter(s -> s.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public List<Course> getCourses() { return new ArrayList<>(courses); }
    public List<Sector> getSectors() { return new ArrayList<>(sectors); }
    public void addSector(Sector sector) { sectors.add(sector); }
}

class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) { this.id = id; }
    public String getId() { return id; }
    public List<Course> getCourses() { return new ArrayList<>(courses); }
}

class Course {
    private String id;
    private Sector sector;
    private List<Document> documents = new ArrayList<>();
    private List<Session> sessions = new ArrayList<>();

    public Course(String id) { this.id = id; }

    /**
     * Manages session scheduling with date uniqueness constraint
     * @param date Session date in yyyy-MM-dd format
     * @return Current list of sessions after operation
     */
    public List<Session> addSession(LocalDate date) {
        if (sessions.stream().noneMatch(s -> s.getDate().equals(date))) {
            sessions.add(new Session(date));
        }
        return getSessions();
    }

    /**
     * Cancels session if no participants enrolled
     * @param date Session date to cancel
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelSession(LocalDate date) {
        return sessions.removeIf(s -> 
            s.getDate().equals(date) && 
            s.getParticipants().isEmpty()
        );
    }

    public String getId() { return id; }
    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
    public List<Session> getSessions() { return new ArrayList<>(sessions); }
    public List<Document> getDocuments() { return new ArrayList<>(documents); }
    public void addDocument(Document doc) { documents.add(doc); }
    public void removeDocument(Document doc) { documents.remove(doc); }
}

class Session {
    private LocalDate date;
    private Trainer trainer;
    private List<Participant> participants = new ArrayList<>();

    public Session(LocalDate date) { this.date = date; }

    /**
     * Manages trainer assignment with temporal constraint
     * @param t Trainer to assign
     * @param today Reference date for validity check
     * @return true if assignment succeeded
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (!today.isBefore(date)) return false;
        this.trainer = t;
        return true;
    }

    /**
     * Updates participant enrollment with uniqueness check
     * @param p Participant to register
     * @param today Reference date for validity check
     * @return true if registration succeeded
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (!today.isBefore(date)) return false;
        if (participants.contains(p)) return false;
        return participants.add(p);
    }

    public LocalDate getDate() { return date; }
    public Trainer getTrainer() { return trainer; }
    public List<Participant> getParticipants() { return new ArrayList<>(participants); }
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        return assignTrainer(newTrainer, today);
    }
}

abstract class Person {
    private String id;
    public Person(String id) { this.id = id; }
    public String getId() { return id; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        return id.equals(((Person) o).id);
    }
    
    @Override
    public int hashCode() { return Objects.hash(id); }
}

class Participant extends Person {
    public Participant(String id) { super(id); }
}

class Trainer extends Person {
    private boolean isContractor;
    public Trainer(String id) { super(id); }
    public boolean isContractor() { return isContractor; }
    public void setContractor(boolean flag) { isContractor = flag; }
}

class Document {
    private String name;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
/*=== COMPILE LOG ===
2025-06-27 12:51:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
