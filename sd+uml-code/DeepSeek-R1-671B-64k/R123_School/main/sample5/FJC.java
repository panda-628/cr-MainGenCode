import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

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
     * @param id The unique ID of the course to add.
     * @return true if the course was added successfully, false if a course with the same ID already exists.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false;
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector, ensuring the course belongs to exactly one sector.
     * The course is removed from its current sector (if any) and added to the specified sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the target sector.
     * @return The updated list of courses in the sector. If the course or sector is not found, returns an empty list.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.stream()
                .filter(c -> c.getId().equals(courseId))
                .findFirst()
                .orElse(null);
        Sector sector = sectors.stream()
                .filter(s -> s.getId().equals(sectorId))
                .findFirst()
                .orElse(null);

        if (course == null || sector == null) {
            return Collections.emptyList();
        }

        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.getCourses().remove(course);
        }

        sector.getCourses().add(course);
        course.setSector(sector);

        return sector.getCourses();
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

    public List<Document> getDocuments() {
        return documents;
    }

    public Sector getSector() {
        return sector;
    }

    public List<Session> getSessions() {
        return sessions;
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

    /**
     * Adds a new session to this course on the specified date if no session exists for that date.
     * @param date The date of the session to add.
     * @return The updated list of sessions for this course.
     */
    public List<Session> addSession(LocalDate date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions;
            }
        }
        sessions.add(new Session(date));
        return sessions;
    }

    /**
     * Cancels a session on the specified date if it has no registered participants.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled successfully, false otherwise.
     */
    public boolean cancelSession(LocalDate date) {
        Iterator<Session> iterator = sessions.iterator();
        while (iterator.hasNext()) {
            Session session = iterator.next();
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    iterator.remove();
                    return true;
                } else {
                    return false;
                }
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
        return registeredParticipants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session if it's before the session's start date and no trainer is currently assigned.
     * @param t The trainer to assign.
     * @param today The current date to validate the assignment timing.
     * @return true if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (today.isBefore(date) && trainer == null) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces the current trainer of this session with a new one if it's before the session's start date.
     * @param newTrainer The new trainer to assign.
     * @param today The current date to validate the replacement timing.
     * @return true if the trainer was replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (today.isBefore(date) && trainer != null) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant in this session, ensuring no duplicate enrollments and that registration is before the session's date.
     * @param p The participant to register.
     * @param today The current date to check if registration is allowed.
     * @return true if registration is successful, false otherwise.
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (today.isAfter(date) || today.isEqual(date)) {
            return false;
        }
        for (Participant existing : registeredParticipants) {
            if (existing.getId().equals(p.getId())) {
                return false;
            }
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
        return courses;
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
2025-06-27 12:52:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
