import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a document with a unique name within a course.
 */
 class Document {
    private String name;

public Document() {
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

/**
 * Represents a person with a unique identifier.
 */
 class Person {
    private String id;

public Person() {
    }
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

/**
 * Represents a sector with a unique ID and associated courses.
 */
 class Sector {
    private String id;
    private Set<Course> courses = new HashSet<>();

public Sector() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<Course> getCourses() {
        return Collections.unmodifiableSet(courses);
    }

    void addCourse(Course course) {
        courses.add(course);
    }

    void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a session with a date, trainer, and participants.
 */
 class Session {
    private LocalDate date;
    private Course course;
    private Person trainer;
    private Set<Person> participants = new HashSet<>();

public Session() {
    }
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Course getCourse() {
        return course;
    }

    void setCourse(Course course) {
        this.course = course;
    }

    public Person getTrainer() {
        return trainer;
    }

    void setTrainer(Person trainer) {
        this.trainer = trainer;
    }

    public Set<Person> getParticipants() {
        return Collections.unmodifiableSet(participants);
    }

    boolean addParticipant(Person participant) {
        return participants.add(participant);
    }

    boolean removeParticipant(Person participant) {
        return participants.remove(participant);
    }

    boolean hasParticipants() {
        return !participants.isEmpty();
    }
}

/**
 * Represents a course with a unique ID, sessions, sector, and documents.
 */
 class Course {
    private String id;
    private List<Session> sessions = new ArrayList<>();
    private Sector sector;
    private Set<Document> documents = new HashSet<>();

public Course() {
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Session> getSessions() {
        return Collections.unmodifiableList(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    void setSector(Sector sector) {
        this.sector = sector;
    }

    public Set<Document> getDocuments() {
        return Collections.unmodifiableSet(documents);
    }

    /**
     * Adds a session to the course if no session exists on the same date.
     * @param session Session to add.
     * @return true if added, false otherwise.
     */
    public boolean addSession(Session session) {
        for (Session s : sessions) {
            if (s.getDate().equals(session.getDate())) {
                return false;
            }
        }
        sessions.add(session);
        session.setCourse(this);
        return true;
    }

    /**
     * Cancels a session if it has no participants.
     * @param session Session to cancel.
     * @return true if canceled, false otherwise.
     */
    public boolean cancelSession(Session session) {
        if (session.hasParticipants()) {
            return false;
        }
        sessions.remove(session);
        session.setCourse(null);
        return true;
    }

    /**
     * Adds a document to the course if not already present.
     * @param document Document to add.
     * @return true if added, false otherwise.
     */
    public boolean addDocument(Document document) {
        return documents.add(document);
    }

    /**
     * Removes a document from the course.
     * @param document Document to remove.
     * @return true if removed, false otherwise.
     */
    public boolean removeDocument(Document document) {
        return documents.remove(document);
    }
}

/**
 * Central system managing courses, sectors, people, and documents.
 */
 class SchoolSystem {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Person> people = new HashMap<>();
    private Set<String> trainerIds = new HashSet<>();

    /**
     * Adds a new course with a unique ID.
     * @param courseId Unique ID of the course.
     * @return true if added, false if ID already exists.
     */
public SchoolSystem() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false;
        }
        Course course = new Course();
        course.setId(courseId);
        courses.put(courseId, course);
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector first.
     * @param courseId ID of the course to assign.
     * @param sectorId ID of the target sector.
     * @return true if successful, false if course/sector not found.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector newSector = sectors.get(sectorId);
        if (course == null || newSector == null) {
            return false;
        }

        // Remove from current sector
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }

        // Add to new sector
        course.setSector(newSector);
        newSector.addCourse(course);
        return true;
    }

    /**
     * Adds a session to a course on a specific date.
     * @param courseId ID of the course.
     * @param dateStr Date in yyyy-MM-dd format.
     * @return Updated list of sessions for the course.
     */
    public List<Session> addSessionToCourse(String courseId, String dateStr) {
        Course course = courses.get(courseId);
        if (course == null) {
            return Collections.emptyList();
        }
        LocalDate date = LocalDate.parse(dateStr);
        Session session = new Session();
        session.setDate(date);
        course.addSession(session);
        return course.getSessions();
    }

    /**
     * Cancels a session if it has no participants.
     * @param courseId ID of the course.
     * @param dateStr Date in yyyy-MM-dd format.
     * @return true if canceled, false otherwise.
     */
    public boolean cancelSession(String courseId, String dateStr) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        LocalDate date = LocalDate.parse(dateStr);
        Optional<Session> target = course.getSessions().stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst();
        return target.isPresent() && course.cancelSession(target.get());
    }

    /**
     * Assigns or replaces a trainer for a session before its start date.
     * @param courseId ID of the course.
     * @param dateStr Date in yyyy-MM-dd format.
     * @param trainerId ID of the trainer.
     * @return true if assigned, false otherwise.
     */
    public boolean assignTrainerToSession(String courseId, String dateStr, String trainerId) {
        Course course = courses.get(courseId);
        if (course == null || !trainerIds.contains(trainerId)) {
            return false;
        }
        LocalDate date = LocalDate.parse(dateStr);
        LocalDate today = LocalDate.now();
        if (!date.isAfter(today)) {
            return false;
        }
        Optional<Session> session = course.getSessions().stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst();
        if (!session.isPresent()) {
            return false;
        }
        session.get().setTrainer(people.get(trainerId));
        return true;
    }

    /**
     * Registers a participant for a session.
     * @param courseId ID of the course.
     * @param dateStr Date in yyyy-MM-dd format.
     * @param participantId ID of the participant.
     * @return true if registered, false otherwise.
     */
    public boolean registerParticipantForSession(String courseId, String dateStr, String participantId) {
        Course course = courses.get(courseId);
        Person participant = people.get(participantId);
        if (course == null || participant == null) {
            return false;
        }
        LocalDate date = LocalDate.parse(dateStr);
        Optional<Session> session = course.getSessions().stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst();
        return session.isPresent() && session.get().addParticipant(participant);
    }

    // Helper methods for managing people and trainers
    public void addPerson(Person person) {
        people.put(person.getId(), person);
    }

    public void addTrainer(String trainerId) {
        if (people.containsKey(trainerId)) {
            trainerIds.add(trainerId);
        }
    }

    /**
     * Adds a document to a course.
     * @param courseId ID of the course.
     * @param documentName Name of the document.
     * @return true if added, false otherwise.
     */
    public boolean addDocumentToCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        Document doc = new Document();
        doc.setName(documentName);
        return course.addDocument(doc);
    }

    /**
     * Removes a document from a course.
     * @param courseId ID of the course.
     * @param documentName Name of the document.
     * @return true if removed, false otherwise.
     */
    public boolean removeDocumentFromCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        Document doc = new Document();
        doc.setName(documentName);
        return course.removeDocument(doc);
    }
}