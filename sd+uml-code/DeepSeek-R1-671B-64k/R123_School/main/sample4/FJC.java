import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;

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
     * @param id The unique ID of the course to add.
     * @return true if the course was added successfully, false if ID exists.
     */
    public boolean addCourse(String id) {
        if (courses.stream().anyMatch(c -> c.getId().equals(id))) {
            return false;
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector, maintaining single sector membership.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the target sector.
     * @return The sector's updated course list, or null if invalid IDs.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) return null;
        
        course.setSector(sector);
        return new ArrayList<>(sector.getCourses());
    }

    /**
     * Adds a session to a course ensuring date uniqueness.
     * @param courseId Target course ID.
     * @param dateStr Session date in "yyyy-MM-dd" format.
     * @return Updated session list or null on error.
     */
    public List<Session> addSessionToCourse(String courseId, String dateStr) {
        Date date = parseDate(dateStr);
        Course course = findCourseById(courseId);
        if (date == null || course == null) return null;
        
        return course.addSession(date);
    }

    /**
     * Cancels a session if no participants are registered.
     * @param courseId Target course ID.
     * @param dateStr Session date in "yyyy-MM-dd" format.
     * @return true if cancellation succeeded, false otherwise.
     */
    public boolean cancelSessionInCourse(String courseId, String dateStr) {
        Date date = parseDate(dateStr);
        Course course = findCourseById(courseId);
        if (date == null || course == null) return false;
        
        return course.cancelSession(date);
    }

    /**
     * Registers a participant in a session before its start date.
     * @param courseId Target course ID.
     * @param dateStr Session date in "yyyy-MM-dd" format.
     * @param participant Participant to register.
     * @return true if registration succeeded, false otherwise.
     */
    public boolean registerParticipantForSession(String courseId, String dateStr, Participant participant) {
        Date date = parseDate(dateStr);
        Course course = findCourseById(courseId);
        if (date == null || course == null) return false;
        
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                return session.registerParticipant(participant, new Date());
            }
        }
        return false;
    }

    /**
     * Assigns a trainer to a session before its start date.
     * @param courseId Target course ID.
     * @param dateStr Session date in "yyyy-MM-dd" format.
     * @param trainer Trainer to assign.
     * @return true if assignment succeeded, false otherwise.
     */
    public boolean assignTrainerToSession(String courseId, String dateStr, Trainer trainer) {
        Date sessionDate = parseDate(dateStr);
        Course course = findCourseById(courseId);
        if (sessionDate == null || course == null) return false;

        for (Session session : course.getSessions()) {
            if (session.getDate().equals(sessionDate)) {
                return session.assignTrainer(trainer, new Date());
            }
        }
        return false;
    }

    private Date parseDate(String dateStr) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
        } catch (ParseException e) {
            return null;
        }
    }

    private Course findCourseById(String id) {
        return courses.stream()
            .filter(c -> c.getId().equals(id))
            .findFirst().orElse(null);
    }

    private Sector findSectorById(String id) {
        return sectors.stream()
            .filter(s -> s.getId().equals(id))
            .findFirst().orElse(null);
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

    public String getId() { return id; }
    public List<Document> getDocuments() { return new ArrayList<>(documents); }
    public Sector getSector() { return sector; }
    public List<Session> getSessions() { return new ArrayList<>(sessions); }

    public void setSector(Sector sector) {
        if (this.sector != null) this.sector.getCourses().remove(this);
        this.sector = sector;
        if (sector != null && !sector.getCourses().contains(this)) {
            sector.getCourses().add(this);
        }
    }

    /**
     * Adds a session ensuring date uniqueness.
     * @param date Session date.
     * @return Updated session list.
     */
    public List<Session> addSession(Date date) {
        boolean exists = sessions.stream().anyMatch(s -> s.getDate().equals(date));
        if (!exists) sessions.add(new Session(date));
        return new ArrayList<>(sessions);
    }

    /**
     * Cancels a session if no participants.
     * @param date Session date.
     * @return true if canceled, false otherwise.
     */
    public boolean cancelSession(Date date) {
        return sessions.removeIf(s -> s.getDate().equals(date) && s.getParticipants().isEmpty());
    }

    public void addDocument(Document doc) { documents.add(doc); }
    public void removeDocument(Document doc) { documents.remove(doc); }
}

class Session {
    private Date date;
    private List<Participant> participants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    public Date getDate() { return date; }
    public List<Participant> getParticipants() { return new ArrayList<>(participants); }
    public Trainer getTrainer() { return trainer; }

    /**
     * Assigns trainer before session date.
     * @param t Trainer to assign.
     * @param today Current date.
     * @return true if successful.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (today.before(date)) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces trainer before session date.
     * @param newTrainer New trainer.
     * @param today Current date.
     * @return true if successful.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.before(date)) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers participant before session date with no duplicates.
     * @param p Participant.
     * @param today Current date.
     * @return true if successful.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (today.before(date) && !participants.contains(p)) {
            participants.add(p);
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

    public String getId() { return id; }
    public List<Course> getCourses() { return new ArrayList<>(courses); }
    void addCourse(Course c) { if (!courses.contains(c)) courses.add(c); }
}

class Document {
    private String name;
    public Document(String name) { this.name = name; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

abstract class Person {
    private String id;
    public Person(String id) { this.id = id; }
    public String getId() { return id; }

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
    public Participant(String id) { super(id); }
}

class Trainer extends Person {
    private boolean isContractor;
    public Trainer(String id) { super(id); }
    public boolean isContractor() { return isContractor; }
    public void setContractor(boolean contractor) { isContractor = contractor; }
}
/*=== COMPILE LOG ===
2025-06-27 12:52:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
