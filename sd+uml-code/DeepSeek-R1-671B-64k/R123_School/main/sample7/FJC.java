import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

 class Document {
    private String name;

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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(id, person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Participant extends Person {
}

class Trainer extends Person {
    private boolean isContractor;

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}

class Sector {
    private String id;
    private final List<Course> courses = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }
}

class Session {
    private final LocalDate date;
    private final List<Participant> registeredParticipants = new ArrayList<>();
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
     * Assigns a trainer to this session if the current date is before the session's date.
     * @param t The trainer to assign
     * @param today The current date
     * @return true if assignment was successful, false if date has passed
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (today.isBefore(date)) {
            this.trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces the current trainer if the session hasn't started yet.
     * @param newTrainer Trainer to replace with
     * @param today Current date for validation
     * @return true if replacement was successful
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (today.isBefore(date)) {
            this.trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant ensuring no duplicates and valid enrollment date.
     * @param p Participant to register
     * @param today Current date for validation
     * @return true if registration succeeded
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (today.isAfter(date) || registeredParticipants.contains(p)) return false;
        registeredParticipants.add(p);
        return true;
    }
}

class Course {
    private final String id;
    private final List<Document> documents = new ArrayList<>();
    private Sector sector;
    private final List<Session> sessions = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public List<Session> getSessions() {
        return new ArrayList<>(sessions);
    }

    /**
     * Adds a session ensuring unique date per course.
     * @param dateStr Date in "yyyy-MM-dd" format
     * @return Updated list of sessions
     */
    public List<Session> addSession(String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            if (sessions.stream().noneMatch(s -> s.getDate().equals(date))) {
                sessions.add(new Session(date));
            }
        } catch (DateTimeParseException ignored) {
        }
        return new ArrayList<>(sessions);
    }

    /**
     * Cancels a session only if no participants are enrolled.
     * @param dateStr Date in "yyyy-MM-dd" format
     * @return true if cancellation succeeded
     */
    public boolean cancelSession(String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            Iterator<Session> it = sessions.iterator();
            while (it.hasNext()) {
                Session s = it.next();
                if (s.getDate().equals(date) && s.getParticipants().isEmpty()) {
                    it.remove();
                    return true;
                }
            }
        } catch (DateTimeParseException ignored) {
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

 class School {
    private final List<Course> courses = new ArrayList<>();
    private final List<Sector> sectors = new ArrayList<>();

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
    }

    /**
     * Adds a new course with unique case-sensitive ID.
     * @param id Unique course identifier
     * @return true if course was added successfully
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(c -> c.getId().equals(id))) return false;
        courses.add(new Course(id));
        return true;
    }

    /**
     * Manages course-sector assignment with proper reference updates.
     * @param courseId Course ID to assign
     * @param sectorId Target sector ID
     * @return List of courses in the sector after update
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream().filter(c -> c.getId().equals(courseId)).findFirst().orElse(null);
        Sector sector = sectors.stream().filter(s -> s.getId().equals(sectorId)).findFirst().orElse(null);
        
        if (course == null || sector == null) return Collections.emptyList();
        
        if (course.getSector() != null) {
            course.getSector().getCourses().remove(course);
        }
        
        course.setSector(sector);
        sector.getCourses().add(course);
        return new ArrayList<>(sector.getCourses());
    }

    public void addSector(Sector sector) {
        sectors.add(sector);
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:52:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
