import java.time.LocalDate;
import java.util.*;

/**
 * Represents a school management system that handles courses, sessions, trainers, participants, and sectors.
 */
 class School {
    private Map<String, Course> idToCourse = new HashMap<>();
    private Map<String, Sector> idToSector = new HashMap<>();
    private Map<String, Trainer> idToTrainer = new HashMap<>();
    private Map<String, Participant> idToParticipant = new HashMap<>();

    /**
     * Adds a new course to the school system.
     * @param courseId The unique ID of the course (case-sensitive)
     * @return true if the course was added successfully, false if a course with the same ID already exists
     */
public School() {
    }
    public boolean addCourse(String courseId) {
        if (idToCourse.containsKey(courseId)) {
            return false;
        }
        idToCourse.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a new sector, removing it from its current sector if applicable.
     * @param courseId The ID of the course to assign
     * @param sectorId The ID of the target sector
     * @return true if assignment was successful, false if course or sector doesn't exist
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = idToCourse.get(courseId);
        Sector sector = idToSector.get(sectorId);
        if (course == null || sector == null) {
            return false;
        }
        course.setSector(sector);
        return true;
    }

    /**
     * Adds a new session to a course on a specific date.
     * @param courseId The ID of the course
     * @param date The session date in "yyyy-MM-dd" format
     * @return A sorted list of session dates (as LocalDate) for the course, or empty list on failure
     */
    public List<LocalDate> addSessionToCourse(String courseId, String date) {
        Course course = idToCourse.get(courseId);
        if (course == null) {
            return Collections.emptyList();
        }
        LocalDate sessionDate = LocalDate.parse(date);
        if (!course.addSession(sessionDate)) {
            return course.getSessionDatesSorted();
        }
        return course.getSessionDatesSorted();
    }

    /**
     * Cancels a session from a course if it has no participants.
     * @param courseId The ID of the course
     * @param date The session date in "yyyy-MM-dd" format
     * @return true if cancellation was successful, false otherwise
     */
    public boolean cancelSessionFromCourse(String courseId, String date) {
        Course course = idToCourse.get(courseId);
        if (course == null) {
            return false;
        }
        LocalDate sessionDate = LocalDate.parse(date);
        return course.cancelSession(sessionDate);
    }

    /**
     * Assigns or replaces a trainer for a session before its start date.
     * @param courseId The ID of the course
     * @param date The session date in "yyyy-MM-dd" format
     * @param trainerId The ID of the trainer
     * @return true if assignment was successful, false otherwise
     */
    public boolean assignTrainerToSession(String courseId, String date, String trainerId) {
        Course course = idToCourse.get(courseId);
        Trainer trainer = idToTrainer.get(trainerId);
        if (course == null || trainer == null) {
            return false;
        }
        LocalDate sessionDate = LocalDate.parse(date);
        Session session = course.getSessionByDate(sessionDate);
        if (session == null || !sessionDate.isAfter(LocalDate.now())) {
            return false;
        }
        session.setTrainer(trainer);
        return true;
    }

    /**
     * Registers a participant for a session.
     * @param participantId The ID of the participant
     * @param courseId The ID of the course
     * @param date The session date in "yyyy-MM-dd" format
     * @return true if registration was successful, false otherwise
     */
    public boolean registerParticipantForSession(String participantId, String courseId, String date) {
        Participant participant = idToParticipant.get(participantId);
        Course course = idToCourse.get(courseId);
        if (participant == null || course == null) {
            return false;
        }
        LocalDate sessionDate = LocalDate.parse(date);
        Session session = course.getSessionByDate(sessionDate);
        if (session == null) {
            return false;
        }
        return session.addParticipant(participant);
    }

    /**
     * Adds a new sector to the school system.
     * @param sectorId The unique ID of the sector
     * @return true if the sector was added successfully, false if sector already exists
     */
    public boolean addSector(String sectorId) {
        if (idToSector.containsKey(sectorId)) {
            return false;
        }
        idToSector.put(sectorId, new Sector(sectorId));
        return true;
    }

    /**
     * Adds a new trainer to the school system.
     * @param trainerId The unique ID of the trainer
     * @return true if the trainer was added successfully, false if trainer already exists
     */
    public boolean addTrainer(String trainerId) {
        if (idToTrainer.containsKey(trainerId) || idToParticipant.containsKey(trainerId)) {
            return false;
        }
        idToTrainer.put(trainerId, new Trainer(trainerId));
        return true;
    }

    /**
     * Adds a new participant to the school system.
     * @param participantId The unique ID of the participant
     * @return true if the participant was added successfully, false if participant already exists
     */
    public boolean addParticipant(String participantId) {
        if (idToParticipant.containsKey(participantId) || idToTrainer.containsKey(participantId)) {
            return false;
        }
        idToParticipant.put(participantId, new Participant(participantId));
        return true;
    }

    /**
     * Uploads a document to a course.
     * @param courseId The ID of the course
     * @param documentName The name of the document
     * @return true if document was added, false if course doesn't exist or document already exists
     */
    public boolean uploadDocumentToCourse(String courseId, String documentName) {
        Course course = idToCourse.get(courseId);
        return course != null && course.addDocument(documentName);
    }

    /**
     * Deletes a document from a course.
     * @param courseId The ID of the course
     * @param documentName The name of the document
     * @return true if document was removed, false otherwise
     */
    public boolean deleteDocumentFromCourse(String courseId, String documentName) {
        Course course = idToCourse.get(courseId);
        return course != null && course.removeDocument(documentName);
    }
}

class Person {
    private String id;

public Person() {
    }
    public Person(String id) {
        this.id = id;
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

class Trainer extends Person {
public Trainer() {
    }
    public Trainer(String id) {
        super(id);
    }
}

class Participant extends Person {
public Participant() {
    }
    public Participant(String id) {
        super(id);
    }
}

class Sector {
    private String id;
    private Set<Course> courses = new HashSet<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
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

    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    public boolean removeCourse(Course course) {
        return courses.remove(course);
    }
}

class Course {
    private String id;
    private Set<Session> sessions = new HashSet<>();
    private Sector sector;
    private Set<String> documents = new HashSet<>();

public Course() {
    }
    public Course(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector newSector) {
        if (this.sector == newSector) {
            return;
        }
        Sector oldSector = this.sector;
        this.sector = newSector;
        if (oldSector != null) {
            oldSector.removeCourse(this);
        }
        if (newSector != null) {
            newSector.addCourse(this);
        }
    }

    public Set<String> getDocuments() {
        return Collections.unmodifiableSet(documents);
    }

    public boolean addDocument(String documentName) {
        return documents.add(documentName);
    }

    public boolean removeDocument(String documentName) {
        return documents.remove(documentName);
    }

    public boolean addSession(LocalDate date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return false;
            }
        }
        sessions.add(new Session(date, this));
        return true;
    }

    public boolean cancelSession(LocalDate date) {
        Session session = getSessionByDate(date);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false;
        }
        sessions.remove(session);
        return true;
    }

    public Session getSessionByDate(LocalDate date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return session;
            }
        }
        return null;
    }

    public List<LocalDate> getSessionDatesSorted() {
        return sessions.stream()
                .map(Session::getDate)
                .sorted()
                .toList();
    }
}

class Session {
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private Set<Participant> participants = new HashSet<>();

public Session() {
    }
    public Session(LocalDate date, Course course) {
        this.date = date;
        this.course = course;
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

    public void setCourse(Course course) {
        this.course = course;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public Set<Participant> getParticipants() {
        return Collections.unmodifiableSet(participants);
    }

    public boolean addParticipant(Participant participant) {
        return participants.add(participant);
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:24:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
