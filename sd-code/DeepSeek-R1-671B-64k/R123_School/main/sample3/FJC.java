import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

 class School {
    private final Map<String, Course> courses = new HashMap<>();
    private final Map<String, Sector> sectors = new HashMap<>();
    private final Map<String, Participant> participants = new HashMap<>();
    private final Map<String, Trainer> trainers = new HashMap<>();

    /**
     * Adds a new course with a unique ID.
     * @param courseId Unique identifier for the course (case-sensitive)
     * @return true if course was added successfully, false if ID already exists
     */
public School() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) return false;
        courses.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from any previous sector.
     * @param courseId ID of the course to assign
     * @param sectorId ID of the target sector
     * @return true if assignment successful, false if course/sector doesn't exist
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) return false;

        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }
        
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }

    /**
     * Adds a session to a course on a specific date.
     * @param courseId ID of the target course
     * @param date Session date in yyyy-MM-dd format
     * @return Updated list of sessions if successful, null if course doesn't exist
     */
    public List<Session> addSessionToCourse(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null) return null;
        return course.addSession(LocalDate.parse(date));
    }

    /**
     * Cancels a session if it has no participants.
     * @param courseId ID of the course
     * @param date Session date in yyyy-MM-dd format
     * @return true if cancellation successful, false otherwise
     */
    public boolean cancelSessionInCourse(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null) return false;
        return course.cancelSession(LocalDate.parse(date));
    }

    /**
     * Assigns/replaces a trainer for a session before its start date.
     * @param courseId ID of the course
     * @param date Session date in yyyy-MM-dd format
     * @param trainerId ID of the trainer
     * @param currentDate Current date in yyyy-MM-dd format
     * @return true if assignment successful, false otherwise
     */
    public boolean assignTrainerToSession(String courseId, String date, String trainerId, String currentDate) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.get(trainerId);
        if (course == null || trainer == null) return false;
        
        Session session = course.getSessionByDate(LocalDate.parse(date));
        if (session == null) return false;
        
        return session.assignTrainer(trainer, LocalDate.parse(currentDate));
    }

    /**
     * Registers a participant for a session.
     * @param courseId ID of the course
     * @param date Session date in yyyy-MM-dd format
     * @param participantId ID of the participant
     * @return true if registration successful, false otherwise
     */
    public boolean registerParticipantForSession(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        Participant participant = participants.get(participantId);
        if (course == null || participant == null) return false;
        
        Session session = course.getSessionByDate(LocalDate.parse(date));
        if (session == null) return false;
        
        return session.registerParticipant(participant);
    }

    /**
     * Uploads a document to a course.
     * @param courseId ID of the target course
     * @param documentName Name of the document
     * @return true if upload successful, false otherwise
     */
    public boolean uploadDocumentToCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) return false;
        return course.uploadDocument(documentName);
    }

    /**
     * Deletes a document from a course.
     * @param courseId ID of the target course
     * @param documentName Name of the document
     * @return true if deletion successful, false otherwise
     */
    public boolean deleteDocumentFromCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) return false;
        return course.deleteDocument(documentName);
    }

    // Additional management methods
    public boolean addSector(String sectorId) {
        if (sectors.containsKey(sectorId)) return false;
        sectors.put(sectorId, new Sector(sectorId));
        return true;
    }

    public boolean addParticipant(String participantId) {
        if (participants.containsKey(participantId)) return false;
        participants.put(participantId, new Participant(participantId));
        return true;
    }

    public boolean addTrainer(String trainerId) {
        if (trainers.containsKey(trainerId)) return false;
        trainers.put(trainerId, new Trainer(trainerId));
        return true;
    }

    // Getters for testing
    public Course getCourse(String courseId) {
        return courses.get(courseId);
    }

    public Sector getSector(String sectorId) {
        return sectors.get(sectorId);
    }
}

class Course {
    private final String id;
    private final List<Session> sessions = new ArrayList<>();
    private Sector sector;
    private final List<Document> documents = new ArrayList<>();

public Course() {
    }
    public Course(String id) {
        this.id = id;
    }

    /**
     * Adds a new session if no session exists for the date.
     * @param date Date of the new session
     * @return Updated list of sessions
     */
    public List<Session> addSession(LocalDate date) {
        if (getSessionByDate(date) != null) {
            return Collections.unmodifiableList(sessions);
        }
        sessions.add(new Session(date, this));
        return Collections.unmodifiableList(sessions);
    }

    /**
     * Cancels a session if it has no participants.
     * @param date Date of the session to cancel
     * @return true if cancellation successful, false otherwise
     */
    public boolean cancelSession(LocalDate date) {
        Session session = getSessionByDate(date);
        if (session == null || !session.getParticipants().isEmpty()) {
            return false;
        }
        sessions.remove(session);
        return true;
    }

    /**
     * Uploads a document to the course.
     * @param documentName Name of the document
     * @return true if upload successful, false if document exists
     */
    public boolean uploadDocument(String documentName) {
        for (Document doc : documents) {
            if (doc.getName().equals(documentName)) {
                return false;
            }
        }
        documents.add(new Document(documentName));
        return true;
    }

    /**
     * Deletes a document from the course.
     * @param documentName Name of the document
     * @return true if deletion successful, false otherwise
     */
    public boolean deleteDocument(String documentName) {
        return documents.removeIf(doc -> doc.getName().equals(documentName));
    }

    // Helper methods
    public Session getSessionByDate(LocalDate date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return session;
            }
        }
        return null;
    }

    // Getters and setters
    public String getId() { return id; }
    public List<Session> getSessions() { return Collections.unmodifiableList(sessions); }
    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
    public List<Document> getDocuments() { return Collections.unmodifiableList(documents); }
}

class Session {
    private final LocalDate date;
    private final Course course;
    private final Set<Participant> participants = new HashSet<>();
    private Trainer trainer;

public Session() {
    }
    public Session(LocalDate date, Course course) {
        this.date = date;
        this.course = course;
    }

    /**
     * Assigns/replaces a trainer if done before session date.
     * @param trainer Trainer to assign
     * @param currentDate Current date for validation
     * @return true if assignment successful, false if date constraint violated
     */
    public boolean assignTrainer(Trainer trainer, LocalDate currentDate) {
        if (!currentDate.isBefore(date)) return false;
        this.trainer = trainer;
        return true;
    }

    /**
     * Registers a participant for the session.
     * @param participant Participant to register
     * @return true if new registration, false if duplicate
     */
    public boolean registerParticipant(Participant participant) {
        return participants.add(participant);
    }

    // Getters
    public LocalDate getDate() { return date; }
    public Course getCourse() { return course; }
    public Trainer getTrainer() { return trainer; }
    public Set<Participant> getParticipants() { return Collections.unmodifiableSet(participants); }
}

class Sector {
    private final String id;
    private final Set<Course> courses = new HashSet<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    // Package-private methods for bidirectional management
    void addCourse(Course course) {
        courses.add(course);
    }

    void removeCourse(Course course) {
        courses.remove(course);
    }

    // Getters
    public String getId() { return id; }
    public Set<Course> getCourses() { return Collections.unmodifiableSet(courses); }
}

class Document {
    private final String name;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    public String getName() { return name; }
}

abstract class Person {
    private final String id;

public Person() {
    }
    public Person(String id) {
        this.id = id;
    }

    public String getId() { return id; }
}

class Participant extends Person {
public Participant() {
    }
    public Participant(String id) {
        super(id);
    }
}

class Trainer extends Person {
public Trainer() {
    }
    public Trainer(String id) {
        super(id);
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:19:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
