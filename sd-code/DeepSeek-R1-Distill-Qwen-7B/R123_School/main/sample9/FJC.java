```java
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a course with an ID, name, description, and list of assigned sectors.
 */
 class Course {
    private final String id;
    private final String name;
    private final String description;
    private List<Sector> sectors;
    private List<Document> documents;

public Course() {
        this.sectors = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sectors = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    /**
     * Gets the ID of the course.
     * @return The ID of the course.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the course.
     * @param id The new ID of the course.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the course.
     * @return The name of the course.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the course.
     * @param name The new name of the course.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the description of the course.
     * @return The description of the course.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the course.
     * @param description The new description of the course.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Adds a new course with a unique ID.
     * @param courseId The ID of the new course.
     * @param courseName The name of the course.
     * @param courseDesc The description of the course.
     * @return true if successful, false otherwise.
     */
    public boolean addCourse(String courseId, String courseName, String courseDesc) {
        if (courseId != null) {
            return false; // Course with the same ID already exists
        }
        this.id = courseId;
        this.name = courseName;
        this.description = courseDesc;
        return true;
    }

    /**
     * Moves a course to a new sector.
     * @param courseId The ID of the course to move.
     * @param newSectorId The ID of the new sector.
     * @return true if successful, false otherwise.
     */
    public boolean moveCourse(String courseId, String newSectorId) {
        Course tempCourse = getCourseById(courseId);
        Sector currentSector = getSectorFromCourse(tempCourse, newSectorId);
        if (currentSector != null) {
            removeSector(tempCourse, currentSector);
        }
        addSector(tempCourse, newSectorId);
        return true;
    }

    /**
     * Adds a session to a course.
     * @param courseId The ID of the course.
     * @param sessionDate The date of the session in yyyy-MM-dd format.
     * @return true if successful, false otherwise.
     */
    public boolean addSession(String courseId, String sessionDate) {
        if (courseId == null) {
            return false; // Course does not exist
        }
        if (getCourseById(courseId).getSessions().containsSession(sessionDate)) {
            return false; // Session already exists for this date
        }
        return addSessionToCourse(courseId, sessionDate);
    }

    /**
     * Adds a session to a course.
     * @param courseId The ID of the course.
     * @param sessionDate The date of the session in yyyy-MM-dd format.
     * @return true if successful, false otherwise.
     */
    private boolean addSessionToCourse(String courseId, String sessionDate) {
        Course course = getCourseById(courseId);
        if (course != null) {
            // Implementation to add session
            return true;
        }
        return false;
    }

    /**
     * Removes a session from a course.
     * @param courseId The ID of the course.
     * @param sessionDate The date of the session.
     * @return true if successful, false otherwise.
     */
    public boolean removeSession(String courseId, String sessionDate) {
        if (courseId == null) {
            return false; // Course does not exist
        }
        return removeSessionFromCourse(courseId, sessionDate);
    }

    /**
     * Removes a session from a course.
     * @param courseId The ID of the course.
     * @param sessionDate The date of the session.
     * @return true if successful, false otherwise.
     */
    private boolean removeSessionFromCourse(String courseId, String sessionDate) {
        // Implementation to remove session
        return true;
    }

    /**
     * Gets the list of sectors for a course.
     * @param courseId The ID of the course.
     * @return List of sectors for the course.
     */
    public List<Sector> get SectorsByCourseId(String courseId) {
        if (courseId == null) {
            return new ArrayList<>();
        }
        return getCourseById(courseId).getSectors();
    }
}

/**
 * Represents a sector with an ID, name, list of courses, and list of sessions.
 */
 class Sector {
    private final String id;
    private final String name;
    private List<Course> courses;
    private List<Session> sessions;

public Sector() {
        this.courses = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }
    public Sector(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }

    /**
     * Gets the ID of the sector.
     * @return The ID of the sector.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the sector.
     * @param id The new ID of the sector.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the sector.
     * @return The name of the sector.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the sector.
     * @param name The new name of the sector.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the list of courses in the sector.
     * @return List of courses in the sector.
     */
    public List<Course> get Courses() {
        return courses;
    }

    /**
     * Sets the list of courses in the sector.
     * @param courses The new list of courses.
     */
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Adds a course to a sector.
     * @param courseId The ID of the course to add.
     * @param sectorId The ID of the sector.
     * @return true if successful, false otherwise.
     */
    public boolean addCourse(String courseId, String sectorId) {
        if (courseId == null) {
            return false; // Course does not exist
        }
        Sector sector = getSectorById(sectorId);
        if (sector != null) {
            if (sector.getCourses().contains(courseId)) {
                return false; // Course already in sector
            }
            sector.courses.add(course);
            return true;
        }
        return false; // Sector does not exist
    }

    /**
     * Moves a course from one sector to another.
     * @param courseId The ID of the course.
     * @param oldSectorId The ID of the old sector.
     * @param newSectorId The ID of the new sector.
     * @return true if successful, false otherwise.
     */
    public boolean moveCourse(String courseId, String oldSectorId, String newSectorId) {
        Course course = getCourseById(courseId);
        if (course == null) {
            return false; // Course does not exist
        }
        Sector oldSector = getSectorById(oldSectorId);
        if (oldSector != null) {
            if (oldSector.getCourses().contains(courseId)) {
                oldSector.courses.remove(courseId);
            }
        }
        Sector newSector = getSectorById(newSectorId);
        if (newSector != null) {
            newSector.courses.add(courseId);
        }
        return true;
    }

    /**
     * Adds a session to a sector.
     * @param courseId The ID of the course.
     * @param sessionDate The date of the session.
     * @param trainerId The ID of the trainer.
     * @param participantId The ID of the participant.
     * @return true if successful, false otherwise.
     */
    public boolean addSession(String courseId, String sessionDate, String trainerId, String participantId) {
        Course course = getCourseById(courseId);
        if (course == null) {
            return false; // Course does not exist
        }
        Sector sector = getSectorFromCourse(course, new Sector());
        if (sector != null) {
            if (sector.getSessions().contains(sessionDate)) {
                return false; // Session already exists
            }
            sector.addSession(courseId, sessionDate, trainerId, participantId);
            return true;
        }
        return false; // Sector does not exist
    }

    /**
     * Removes a session from a sector.
     * @param courseId The ID of the course.
     * @param sessionDate The date of the session.
     * @return true if successful, false otherwise.
     */
    public boolean removeSession(String courseId, String sessionDate) {
        // Implementation to remove session
        return true;
    }
}

/**
 * Represents a session with a course ID, date, list of trainers, and participants.
 */
 class Session {
    private final String courseId;
    private final String date;
    private List<Trainer> trainers;
    private List<Participant> participants;

public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(String courseId, String date) {
        this.courseId = courseId;
        this.date = date;
        this trained = new ArrayList<>();
        this.participants = new ArrayList<>();
    }

    public Session(String courseId, String date, List<Trainer> trainers, List<Participant> participants) {
        this.courseId = courseId;
        this.date = date;
        this.trainers = trainers;
        this.participants = participants;
    }

    /**
     * Gets the course ID of the session.
     * @return The course ID of the session.
     */
    public String getCourseId() {
        return courseId;
    }

    /**
     * Sets the course ID of the session.
     * @param courseId The new course ID.
     */
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    /**
     * Gets the date of the session.
     * @return The date of the session.
     */
    public String getDate() {
        return date;
    }

    /**
     * Sets the date of the session.
     * @param date The new date.
     */
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Gets the list of trainers for the session.
     * @return List of trainers for the session.
     */
    public List<Trainer> getTrainers() {
        return trainers;
    }

    /**
     * Sets the list of trainers for the session.
     * @param trainers The new list of trainers.
     */
    public void setTrainers(List<Trainer> trainers) {
        this.trainers = trainers;
    }

    /**
     * Gets the list of participants for the session.
     * @return List of participants for the session.
     */
    public List<Participant> getParticipants() {
        return participants;
    }

    /**
     * Sets the list of participants for the session.
     * @param participants The new list of participants.
     */
    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    /**
     * Adds a trainer to a session.
     * @param trainerId The ID of the trainer.
     * @param sessionId The ID of the session.
     * @return true if successful, false otherwise.
     */
    public boolean addTrainer(String trainerId, String sessionId) {
        if (session == null) {
            return false; // Session does not exist
        }
        if (session.getTrainers().contains(trainerId)) {
            return false; // Trainer already present
        }
        session.trainers.add(trainerId);
        return true;
    }

    /**
     * Replaces a trainer in a session.
     * @param trainerId The ID of the trainer to replace.
     * @param sessionId The ID of the session.
     * @return true if successful, false otherwise.
     */
    public boolean replaceTrainer(String trainerId, String sessionId) {
        if (session == null) {
            return false; // Session does not exist
        }
        if (session.getTrainers().contains(trainerId)) {
            session.trainers.remove(trainerId);
        }
        return true;
    }

    /**
     * Adds a participant to a session.
     * @param participantId The ID of the participant.
     * @param sessionId The ID of the session.
     * @return true if successful, false otherwise.
     */
    public boolean addParticipant(String participantId, String sessionId) {
        if (session == null) {
            return false; // Session does not exist
        }
        if (session.getParticipants().contains(participantId)) {
            return false; // Participant already present
        }
        session.participants.add(participantId);
        return true;
    }

    /**
     * Removes a participant from a session.
     * @param participantId The ID of the participant.
     * @param sessionId The ID of the session.
     * @return true if successful, false otherwise.
     */
    public boolean removeParticipant(String participantId, String sessionId) {
        if (session == null) {
            return false; // Session does not exist
        }
        if (!session.getParticipants().contains(participantId)) {
            return false; // Participant not present
        }
        session.participants.remove(participantId);
        return true;
    }

    /**
     * Gets the list of trainers for a session.
     * @param sessionId The ID of the session.
     * @return List of trainers for the session.
     */
    public List<Trainer> getTrainersBySessionId(String sessionId) {
        if (session == null) {
            return new ArrayList<>();
        }
        return session.trainers;
    }

    /**
     * Gets the list of participants for a session.
     * @param sessionId The ID of the session.
     * @return List of participants for the session.
     */
    public List<Participant> getParticipantsBySessionId(String sessionId) {
        if (session == null) {
            return new ArrayList<>();
        }
        return session.participants;
    }
}

/**
 * Represents a trainer with an ID and name.
 */
 class Trainer {
    private final String id;
    private final String name;

public Trainer() {
    }
    public Trainer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Gets the ID of the trainer.
     * @return The ID of the trainer.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the trainer.
     * @param id The new ID of the trainer.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the trainer.
     * @return The name of the trainer.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the trainer.
     * @param name The new name of the trainer.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a trainer to a session.
     * @param sessionId The ID of the session.
     * @param trainerId The ID of the trainer.
     * @return true if successful, false otherwise.
     */
    public boolean addTrainer(String sessionId, String trainerId) {
        if (session == null) {
            return false; // Session does not exist
        }
        if (session.getTrainers().contains(trainerId)) {
            return false; // Trainer already present
        }
        session.trainers.add(trainerId);
        return true;
    }

    /**
     * Replaces a trainer in a session.
     * @param sessionId The ID of the session.
     * @param trainerId The ID of the trainer to replace.
     * @return true if successful, false otherwise.
     */
    public boolean replaceTrainer(String sessionId, String trainerId) {
        if (session == null) {
            return false; // Session does not exist
        }
        if (session.getTrainers().contains(trainerId)) {
            session.trainers.remove(trainerId);
        }
        return true;
    }

    public void removeTrainer(String sessionId, String trainerId) {
        if (session == null) {
            return false; // Session does not exist
        }
        session.trainers.remove(trainerId);
        return true;
    }

    public boolean isTrainerPresent(String sessionId, String trainerId) {
        if (session == null) {
            return false; // Session does not exist
        }
        return session.getTrainers().contains(trainerId);
    }
}

/**
 * Represents a participant with an ID and name.
 */
 class Participant {
    private final String id;
    private final String name;

public Participant() {
    }
    public Participant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isParticipantPresent(String sessionId, String participantId) {
        // Implementation to check presence
        return false;
    }

    public boolean addParticipant(String sessionId, String participantId) {
        // Implementation to add participant
        return true;
    }

    public boolean removeParticipant(String sessionId, String participantId) {
        // Implementation to remove participant
        return true;
    }
}

/**
 * Represents a document with a name.
 */
 class Document {
    private final String name;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isDocumentPresent(String name) {
        // Implementation to check presence
        return false;
    }

    public boolean addDocument(String name) {
        // Implementation to add document
        return true;
    }

    public boolean removeDocument(String name) {
        // Implementation to remove document
        return true;
    }
}

/**
 * Manages the sessions and documents for a course.
 */
 class CourseManager {
    private final Map<CourseId, Session> sessionsPerCourse;
    private final Map<CourseId, List<Document> documents;

    public CourseManager() {
        this.sessionsPerCourse = new HashMap<>();
        this.documents = new ArrayList<>();
    }

    /**
     * Adds a session to a course.
     * @param courseId The ID of the course.
/*=== COMPILE LOG ===
2025-06-29 17:33:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:1: 错误: 非法字符: '`'
```java
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:1: 错误: 非法字符: '`'
```java
 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:1: 错误: 非法字符: '`'
```java
  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:2: 错误: 需要 class、interface、enum 或 record
import java.util.ArrayList;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:3: 错误: 需要 class、interface、enum 或 record
import java.util.List;
^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:164: 错误: 需要';'
    public List<Sector> get SectorsByCourseId(String courseId) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:164: 错误: 方法声明无效; 需要返回类型
    public List<Sector> get SectorsByCourseId(String courseId) {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:224: 错误: 需要';'
    public List<Course> get Courses() {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:224: 错误: 方法声明无效; 需要返回类型
    public List<Course> get Courses() {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:330: 错误: 不是语句
        this trained = new ArrayList<>();
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:330: 错误: 需要';'
        this trained = new ArrayList<>();
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:665: 错误: 需要>或','
    private final Map<CourseId, List<Document> documents;
                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:672: 错误: 未结束的注释
    /**
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:674: 错误: 进行语法分析时已到达文件结尾
     * @param courseId The ID of the course.
                                            ^
14 个错误
=== END COMPILE LOG ===*/
