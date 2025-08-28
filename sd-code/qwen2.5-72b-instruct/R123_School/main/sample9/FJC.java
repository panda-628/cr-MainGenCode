import java.util.*;

/**
 * Represents a course with sessions, documents, and sector assignment.
 */
class Course {
    private String id;
    private Set<String> sessions = new TreeSet<>(); // Sorted by date
    private List<String> documents = new ArrayList<>();
    private String sectorId;

public Course() {
    }
    public Course(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Set<String> getSessions() {
        return sessions;
    }

    public List<String> getDocuments() {
        return documents;
    }

    public String getSectorId() {
        return sectorId;
    }

    public void setSectorId(String sectorId) {
        this.sectorId = sectorId;
    }

    public boolean addSession(String date) {
        return sessions.add(date);
    }

    public boolean removeSession(String date) {
        return sessions.remove(date);
    }

    public void addDocument(String documentName) {
        documents.add(documentName);
    }

    public void removeDocument(String documentName) {
        documents.remove(documentName);
    }
}

/**
 * Represents a sector with a unique ID and a list of courses.
 */
class Sector {
    private String id;
    private Set<String> courseIds = new HashSet<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Set<String> getCourseIds() {
        return courseIds;
    }

    public boolean addCourse(String courseId) {
        return courseIds.add(courseId);
    }

    public boolean removeCourse(String courseId) {
        return courseIds.remove(courseId);
    }
}

/**
 * Represents a session with participants and a trainer.
 */
class Session {
    private String date;
    private String trainerId;
    private Set<String> participants = new HashSet<>();

public Session() {
    }
    public Session(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public String getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }

    public Set<String> getParticipants() {
        return participants;
    }

    public boolean addParticipant(String participantId) {
        return participants.add(participantId);
    }

    public boolean removeParticipant(String participantId) {
        return participants.remove(participantId);
    }
}

/**
 * Manages the school's operations.
 */
 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();
    private Map<String, Map<String, Session>> courseSessions = new HashMap<>();

    /**
     * Adds a new course with a unique ID.
     * @param courseId The unique ID of the course.
     * @return true if the course was added successfully, false otherwise.
     */
public School() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false;
        }
        courses.put(courseId, new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);

        if (course == null || sector == null) {
            return false;
        }

        String currentSectorId = course.getSectorId();
        if (currentSectorId != null) {
            Sector currentSector = sectors.get(currentSectorId);
            if (currentSector != null) {
                currentSector.removeCourse(courseId);
            }
        }

        course.setSectorId(sectorId);
        return sector.addCourse(courseId);
    }

    /**
     * Adds a session to a course.
     * @param courseId The ID of the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @return The updated list of sessions for the course.
     */
    public Set<String> addSession(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null || course.getSessions().contains(date)) {
            return course != null ? course.getSessions() : Collections.emptySet();
        }

        course.addSession(date);
        courseSessions.computeIfAbsent(courseId, k -> new HashMap<>()).put(date, new Session(date));
        return course.getSessions();
    }

    /**
     * Cancels a session if it has no participants.
     * @param courseId The ID of the course.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled, false otherwise.
     */
    public boolean cancelSession(String courseId, String date) {
        Course course = courses.get(courseId);
        if (course == null || !course.getSessions().contains(date)) {
            return false;
        }

        Session session = courseSessions.getOrDefault(courseId, Collections.emptyMap()).get(date);
        if (session != null && !session.getParticipants().isEmpty()) {
            return false;
        }

        course.removeSession(date);
        courseSessions.get(courseId).remove(date);
        return true;
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param trainerId The ID of the trainer.
     * @return true if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainerToSession(String courseId, String date, String trainerId) {
        Session session = courseSessions.getOrDefault(courseId, Collections.emptyMap()).get(date);
        if (session == null || trainers.get(trainerId) == null) {
            return false;
        }

        session.setTrainerId(trainerId);
        return true;
    }

    /**
     * Registers a participant for a session.
     * @param courseId The ID of the course.
     * @param date The date of the session.
     * @param participantId The ID of the participant.
     * @return true if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipantForSession(String courseId, String date, String participantId) {
        Session session = courseSessions.getOrDefault(courseId, Collections.emptyMap()).get(date);
        if (session == null || participants.get(participantId) == null) {
            return false;
        }

        return session.addParticipant(participantId);
    }
}
/*=== COMPILE LOG ===
2025-06-29 08:56:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample9\src\FJC.java:124: 错误: 找不到符号
    private Map<String, Trainer> trainers = new HashMap<>();
                        ^
  符号:   类 Trainer
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample9\src\FJC.java:125: 错误: 找不到符号
    private Map<String, Participant> participants = new HashMap<>();
                        ^
  符号:   类 Participant
  位置: 类 School
2 个错误
=== END COMPILE LOG ===*/
