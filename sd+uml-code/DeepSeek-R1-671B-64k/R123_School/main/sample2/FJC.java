import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

 class School {
    private final List<Course> courses = new ArrayList<>();
    private final List<Sector> sectors = new ArrayList<>();

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public List<Sector> getSectors() {
        return Collections.unmodifiableList(sectors);
    }

    /**
     * Adds a new course to the school with a unique case-sensitive ID.
     * @param id The unique ID of the course
     * @return true if the course was added successfully, false if the ID already exists
     */
    public boolean addCourse(String id) {
        boolean exists = courses.stream().anyMatch(c -> c.getId().equals(id));
        if (exists) return false;
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector, maintaining bidirectional integrity.
     * @param courseId The ID of the course to assign
     * @param sectorId The ID of the target sector
     * @return The updated list of courses in the sector, or empty list if invalid IDs
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) return Collections.emptyList();

        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }

        course.setSector(sector);
        sector.addCourse(course);
        return sector.getCourses();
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

    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public List<Document> getDocuments() {
        return Collections.unmodifiableList(documents);
    }

    /**
     * Adds a session to the course if no session exists on the same date.
     * @param dateStr The session date in yyyy-MM-dd format
     * @return Updated list of sessions
     */
    public List<Session> addSession(String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            boolean dateExists = sessions.stream().anyMatch(s -> s.getDate().equals(date));
            if (!dateExists) {
                sessions.add(new Session(date));
            }
            return getSessions();
        } catch (DateTimeParseException e) {
            return getSessions();
        }
    }

    /**
     * Cancels a session if it has no participants.
     * @param dateStr The session date in yyyy-MM-dd format
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelSession(String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            Optional<Session> session = sessions.stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst();

            if (session.isPresent() && session.get().getParticipants().isEmpty()) {
                sessions.remove(session.get());
                return true;
            }
            return false;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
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
        return Collections.unmodifiableList(registeredParticipants);
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session if the date is in the future.
     * @param t The trainer to assign
     * @param today Current reference date
     * @return true if assignment succeeded, false otherwise
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (today.isAfter(date)) return false;
        if (trainer == null) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces the current trainer if the date is in the future.
     * @param newTrainer The new trainer
     * @param today Current reference date
     * @return true if replacement succeeded, false otherwise
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (today.isAfter(date)) return false;
        trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant if not already enrolled and session is in the future.
     * @param p The participant to register
     * @param today Current reference date
     * @return true if registration succeeded, false otherwise
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (today.isAfter(date) || registeredParticipants.contains(p)) return false;
        registeredParticipants.add(p);
        return true;
    }
}

class Sector {
    private final String id;
    private final List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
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
    private final String id;

    protected Person(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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
2025-06-27 12:51:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
