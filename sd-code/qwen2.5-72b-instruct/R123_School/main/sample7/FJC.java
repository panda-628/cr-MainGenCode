import java.util.*;

/**
 * Represents a school that manages courses, sectors, trainers, participants, and sessions.
 */
 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();

    /**
     * Adds a new course with a unique ID.
     * @param courseId The unique ID of the course.
     * @return true if the course was successfully added, false otherwise.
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
     * Assigns a course to a sector. If the course is already assigned to another sector, it is removed from the old sector first.
     * @param courseId The unique ID of the course.
     * @param sectorId The unique ID of the sector.
     * @return true if the course was successfully assigned to the sector, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.computeIfAbsent(sectorId, k -> new Sector(sectorId));

        if (course == null || sector == null) {
            return false;
        }

        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }

    /**
     * Manages the session schedule of a course by adding or canceling sessions.
     * @param courseId The unique ID of the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @param add true to add a session, false to cancel a session.
     * @return true on success, false otherwise.
     */
    public boolean manageSessionSchedule(String courseId, String date, boolean add) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        if (add) {
            if (course.getSessionByDate(date) != null) {
                return false; // Session already exists for this date
            }
            Session session = new Session(date);
            course.addSession(session);
        } else {
            Session session = course.getSessionByDate(date);
            if (session == null || !session.getParticipants().isEmpty()) {
                return false; // Cannot cancel a session with participants
            }
            course.removeSession(session);
        }
        return true;
    }

    /**
     * Assigns or replaces a trainer for a session.
     * @param courseId The unique ID of the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @param trainerId The unique ID of the trainer.
     * @return true on success, false otherwise.
     */
    public boolean assignOrReplaceTrainer(String courseId, String date, String trainerId) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        Session session = course.getSessionByDate(date);
        if (session == null) {
            return false;
        }

        Trainer trainer = new Trainer(trainerId);
        session.setTrainer(trainer);
        return true;
    }

    /**
     * Registers a participant for a session.
     * @param courseId The unique ID of the course.
     * @param date The date of the session (format: yyyy-MM-dd).
     * @param participantId The unique ID of the participant.
     * @return true on success, false otherwise.
     */
    public boolean registerParticipant(String courseId, String date, String participantId) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        Session session = course.getSessionByDate(date);
        if (session == null) {
            return false;
        }

        Participant participant = new Participant(participantId);
        return session.addParticipant(participant);
    }
}

/**
 * Represents a course with sessions, documents, and a sector.
 */
class Course {
    private String id;
    private Sector sector;
    private Map<String, Session> sessions = new HashMap<>();
    private List<Document> documents = new ArrayList<>();

public Course() {
    }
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

    public Map<String, Session> getSessions() {
        return sessions;
    }

    public Session getSessionByDate(String date) {
        return sessions.get(date);
    }

    public void addSession(Session session) {
        sessions.put(session.getDate(), session);
    }

    public void removeSession(Session session) {
        sessions.remove(session.getDate());
    }

    public void uploadDocument(String documentName) {
        documents.add(new Document(documentName));
    }

    public void deleteDocument(String documentName) {
        documents.removeIf(doc -> doc.getName().equals(documentName));
    }
}

// Remaining classes (Sector, Session, Trainer, Participant, Document) follow similar patterns with getters, setters, and helper methods.
/*=== COMPILE LOG ===
2025-06-29 08:56:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:8: 错误: 找不到符号
    private Map<String, Sector> sectors = new HashMap<>();
                        ^
  符号:   类 Sector
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:125: 错误: 找不到符号
    private Sector sector;
            ^
  符号:   类 Sector
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:126: 错误: 找不到符号
    private Map<String, Session> sessions = new HashMap<>();
                        ^
  符号:   类 Session
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:127: 错误: 找不到符号
    private List<Document> documents = new ArrayList<>();
                 ^
  符号:   类 Document
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:137: 错误: 找不到符号
    public Sector getSector() {
           ^
  符号:   类 Sector
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:141: 错误: 找不到符号
    public void setSector(Sector sector) {
                          ^
  符号:   类 Sector
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:145: 错误: 找不到符号
    public Map<String, Session> getSessions() {
                       ^
  符号:   类 Session
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:149: 错误: 找不到符号
    public Session getSessionByDate(String date) {
           ^
  符号:   类 Session
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:153: 错误: 找不到符号
    public void addSession(Session session) {
                           ^
  符号:   类 Session
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:157: 错误: 找不到符号
    public void removeSession(Session session) {
                              ^
  符号:   类 Session
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:31: 错误: 找不到符号
        Sector sector = sectors.computeIfAbsent(sectorId, k -> new Sector(sectorId));
        ^
  符号:   类 Sector
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:31: 错误: 找不到符号
        Sector sector = sectors.computeIfAbsent(sectorId, k -> new Sector(sectorId));
                                                                   ^
  符号:   类 Sector
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:62: 错误: 找不到符号
            Session session = new Session(date);
            ^
  符号:   类 Session
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:62: 错误: 找不到符号
            Session session = new Session(date);
                                  ^
  符号:   类 Session
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:65: 错误: 找不到符号
            Session session = course.getSessionByDate(date);
            ^
  符号:   类 Session
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:87: 错误: 找不到符号
        Session session = course.getSessionByDate(date);
        ^
  符号:   类 Session
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:92: 错误: 找不到符号
        Trainer trainer = new Trainer(trainerId);
        ^
  符号:   类 Trainer
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:92: 错误: 找不到符号
        Trainer trainer = new Trainer(trainerId);
                              ^
  符号:   类 Trainer
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:110: 错误: 找不到符号
        Session session = course.getSessionByDate(date);
        ^
  符号:   类 Session
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:115: 错误: 找不到符号
        Participant participant = new Participant(participantId);
        ^
  符号:   类 Participant
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:115: 错误: 找不到符号
        Participant participant = new Participant(participantId);
                                      ^
  符号:   类 Participant
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R123_School_sample7\src\FJC.java:162: 错误: 找不到符号
        documents.add(new Document(documentName));
                          ^
  符号:   类 Document
  位置: 类 Course
22 个错误
=== END COMPILE LOG ===*/
