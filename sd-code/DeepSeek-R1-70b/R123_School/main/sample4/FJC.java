import java.time.LocalDate;
import java.util.*;

/**
 * Represents a school that manages courses, sessions, participants, trainers, and sectors.
 */
 class School {
    private Map<String, Course> courses;
    private Map<String, Sector> sectors;
    private Map<String, Trainer> trainers;
    private Map<String, Participant> participants;
    private Map<String, Document> documents;

    public School() {
        this.courses = new HashMap<>();
        this.sectors = new HashMap<>();
        this.trainers = new HashMap<>();
        this.participants = new HashMap<>();
        this.documents = new HashMap<>();
    }

    /**
     * Adds a new course to the school.
     * @param course the course to add
     * @return true if the course was added successfully, false otherwise
     */
    public boolean addCourse(Course course) {
        if (courses.containsKey(course.getId())) {
            return false;
        }
        courses.put(course.getId(), course);
        return true;
    }

    /**
     * Assigns a course to a sector, transferring from the current sector if necessary.
     * @param courseId the ID of the course
     * @param sectorId the ID of the sector
     * @return true if the assignment was successful, false otherwise
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        if (course == null || !sectors.containsKey(sectorId)) {
            return false;
        }

        // Remove from current sector
        if (course.getSector() != null) {
            Sector currentSector = course.getSector();
            currentSector.getCourses().remove(course.getId());
        }

        // Assign to new sector
        Sector newSector = sectors.get(sectorId);
        newSector.getCourses().put(courseId, course);
        course.setSector(newSector);

        return true;
    }

    /**
     * Uploads a document to a course.
     * @param courseId the ID of the course
     * @param document the document to upload
     * @return true if successful, false otherwise
     */
    public boolean uploadDocument(String courseId, Document document) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        course.getDocuments().put(document.getName(), document);
        return true;
    }

    /**
     * Deletes a document from a course.
     * @param courseId the ID of the course
     * @param documentName the name of the document
     * @return true if successful, false otherwise
     */
    public boolean deleteDocument(String courseId, String documentName) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        course.getDocuments().remove(documentName);
        return true;
    }

    /**
     * Adds a new session to a course.
     * @param courseId the ID of the course
     * @param date the date of the session
     * @return the updated list of sessions, or null if the session could not be added
     */
    public List<Session> addSession(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null) {
            return null;
        }

        LocalDate sessionDate = LocalDate.parse(date);
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(sessionDate)) {
                return null;
            }
        }

        Session newSession = new Session(sessionDate, course);
        course.getSessions().add(newSession);
        return new ArrayList<>(course.getSessions());
    }

    /**
     * Cancels a session of a course.
     * @param courseId the ID of the course
     * @param date the date of the session to cancel
     * @return true if the session was canceled, false otherwise
     */
    public boolean cancelSession(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        LocalDate sessionDate = LocalDate.parse(date);
        return course.cancelSession(sessionDate);
    }

    /**
     * Assigns a trainer to a session.
     * @param courseId the ID of the course
     * @param date the date of the session
     * @param trainerId the ID of the trainer
     * @return true if the trainer was assigned successfully, false otherwise
     */
    public boolean assignTrainer(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        LocalDate sessionDate = LocalDate.parse(date);
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(sessionDate) && session.getDate().isAfter(LocalDate.now())) {
                Trainer trainer = trainers.get(trainerId);
                if (trainer != null) {
                    session.setTrainer(trainer);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Registers a participant for a session.
     * @param courseId the ID of the course
     * @param date the date of the session
     * @param participantId the ID of the participant
     * @return true if the participant was registered successfully, false otherwise
     */
    public boolean registerParticipant(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        LocalDate sessionDate = LocalDate.parse(date);
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(sessionDate)) {
                Participant participant = participants.get(participantId);
                if (participant != null && !session.getParticipants().contains(participant)) {
                    session.getParticipants().add(participant);
                    return true;
                }
            }
        }
        return false;
    }

    // Getters and setters
    public Map<String, Course> getCourses() { return courses; }
    public Map<String, Sector> getSectors() { return sectors; }
    public Map<String, Trainer> getTrainers() { return trainers; }
    public Map<String, Participant> getParticipants() { return participants; }
    public Map<String, Document> getDocuments() { return documents; }
}

class Course {
    private String id;
    private String name;
    private String description;
    private List<Session> sessions;
    private Sector sector;
    private Map<String, Document> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new HashMap<>();
    }
    public Course(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sessions = new ArrayList<>();
        this.documents = new HashMap<>();
    }

    public boolean cancelSession(LocalDate date) {
        return this.sessions.removeIf(session -> session.getDate().equals(date) && session.getParticipants().isEmpty());
    }

    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<Session> getSessions() { return sessions; }
    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
    public Map<String, Document> getDocuments() { return documents; }
}

class Session {
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(LocalDate date, Course course) {
        this.date = date;
        this.course = course;
        this.participants = new ArrayList<>();
    }

    // Getters and setters
    public LocalDate getDate() { return date; }
    public Course getCourse() { return course; }
    public Trainer getTrainer() { return trainer; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }
    public List<Participant> getParticipants() { return participants; }
}

class Participant {
    private String id;
    private String name;

public Participant() {
    }
    public Participant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
}

class Trainer {
    private String id;
    private String name;

public Trainer() {
    }
    public Trainer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
}

class Sector {
    private String id;
    private String name;
    private Map<String, Course> courses;

public Sector() {
        this.courses = new HashMap<>();
    }
    public Sector(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new HashMap<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public Map<String, Course> getCourses() { return courses; }
}

class Document {
    private String name;
    private String content;

public Document() {
    }
    public Document(String name, String content) {
        this.name = name;
        this.content = content;
    }

    // Getters
    public String getName() { return name; }
    public String getContent() { return content; }
}
/*=== COMPILE LOG ===
2025-06-29 19:57:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
