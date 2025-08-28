package school.management.system;

import java.time.LocalDate;
import java.util.*;

/**
 * This class represents a school that manages courses, sessions, participants, trainers, and sectors.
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
     *
     * @param courseId   Unique identifier for the course.
     * @param name       Name of the course.
     * @param description Description of the course.
     * @return True if the course was successfully added, false otherwise.
     */
    public boolean addCourse(String courseId, String name, String description) {
        if (courses.containsKey(courseId)) {
            return false;
        }
        Course course = new Course(courseId, name, description);
        courses.put(courseId, course);
        return true;
    }

    /**
     * Assigns a course to a sector.
     *
     * @param courseId  The ID of the course to assign.
     * @param sectorId  The ID of the sector to assign to.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        if (!courses.containsKey(courseId)) {
            return false;
        }
        Course course = courses.get(courseId);
        Sector newSector = sectors.getOrDefault(sectorId, new Sector(sectorId));
        
        // Remove from current sector
        if (course.getSector() != null) {
            Sector oldSector = course.getSector();
            oldSector.removeCourse(course);
        }
        
        // Assign to new sector
        newSector.addCourse(course);
        sectors.put(sectorId, newSector);
        course.setSector(newSector);
        return true;
    }

    /**
     * Assigns a trainer to a session.
     *
     * @param sessionId  The ID of the session.
     * @param trainerId  The ID of the trainer.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignTrainer(String sessionId, String trainerId) {
        Session session = findSessionById(sessionId);
        if (session == null) {
            return false;
        }
        if (session.getDate().isBefore(LocalDate.now())) {
            return false;
        }
        Trainer trainer = trainers.get(trainerId);
        if (trainer != null) {
            session.setTrainer(trainer);
            return true;
        }
        return false;
    }

    /**
     * Registers a participant for a session.
     *
     * @param sessionId    The ID of the session.
     * @param participantId The ID of the participant.
     * @return True if registration was successful, false otherwise.
     */
    public boolean registerParticipant(String sessionId, String participantId) {
        Session session = findSessionById(sessionId);
        if (session == null) {
            return false;
        }
        Participant participant = participants.get(participantId);
        if (participant != null && !session.getParticipants().contains(participant)) {
            session.addParticipant(participant);
            return true;
        }
        return false;
    }

    private Session findSessionById(String sessionId) {
        for (Course course : courses.values()) {
            for (Session session : course.getSessions()) {
                if (session.getId().equals(sessionId)) {
                    return session;
                }
            }
        }
        return null;
    }

    // Getters and Setters for testing purposes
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
    private Set<LocalDate> sessions;
    private Sector sector;
    private Set<Document> documents;

public Course() {
        this.sessions = new HashSet<>();
        this.documents = new HashSet<>();
    }
    public Course(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sessions = new HashSet<>();
        this.documents = new HashSet<>();
    }

    public boolean addSession(LocalDate date) {
        return sessions.add(date);
    }

    public boolean cancelSession(LocalDate date) {
        return sessions.remove(date);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Set<LocalDate> getSessions() { return sessions; }
    public Sector getSector() { return sector; }
    public Set<Document> getDocuments() { return documents; }
    public void setSector(Sector sector) { this.sector = sector; }

    public void addDocument(Document document) {
        this.documents.add(document);
    }

    public void removeDocument(Document document) {
        this.documents.remove(document);
    }
}

class Sector {
    private String id;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    public String getId() { return id; }
    public List<Course> getCourses() { return courses; }
}

class Session {
    private String id;
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private Set<Participant> participants;

public Session() {
        this.participants = new HashSet<>();
    }
    public Session(String id, LocalDate date, Course course) {
        this.id = id;
        this.date = date;
        this.course = course;
        this.participants = new HashSet<>();
    }

    public boolean addParticipant(Participant participant) {
        return participants.add(participant);
    }

    public boolean removeParticipant(Participant participant) {
        return participants.remove(participant);
    }

    public String getId() { return id; }
    public LocalDate getDate() { return date; }
    public Course getCourse() { return course; }
    public Trainer getTrainer() { return trainer; }
    public Set<Participant> getParticipants() { return participants; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }
}

class Trainer {
    private String id;
    private String name;
    private List<Session> sessions;

public Trainer() {
        this.sessions = new ArrayList<>();
    }
    public Trainer(String id, String name) {
        this.id = id;
        this.name = name;
        this.sessions = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Session> getSessions() { return sessions; }
}

class Participant {
    private String id;
    private String name;
    private List<Session> sessions;

public Participant() {
        this.sessions = new ArrayList<>();
    }
    public Participant(String id, String name) {
        this.id = id;
        this.name = name;
        this.sessions = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Session> getSessions() { return sessions; }
}

class Document {
    private String name;
    private Course course;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
/*=== COMPILE LOG ===
2025-06-29 19:46:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R123_School_sample8\src\FJC.java:113: 错误: 不兼容的类型: LocalDate无法转换为Session
            for (Session session : course.getSessions()) {
                                                     ^
1 个错误
=== END COMPILE LOG ===*/
