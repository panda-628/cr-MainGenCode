import java.util.*;

 class Course {
    private String courseId;
    private List<Session> sessions = new ArrayList<>();
    private String sectorId;
    private List<Document> documents = new ArrayList<>();

    // Getters and Setters
public Course() {
    }
    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    public String getSectorId() {
        return sectorId;
    }

    public void setSectorId(String sectorId) {
        this.sectorId = sectorId;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    /**
     * Adds a session to the course if it doesn't already have one on that date.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions;
            }
        }
        sessions.add(new Session(date, this));
        return sessions;
    }

    /**
     * Cancels a session if it exists and has no participants.
     * @param date The date of the session to cancel.
     * @return True if the session was canceled, false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Iterator<Session> it = sessions.iterator(); it.hasNext(); ) {
            Session session = it.next();
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Assigns a trainer to a session.
     * @param date The date of the session.
     * @param trainer The trainer to assign.
     * @return True if the trainer was assigned, false otherwise.
     */
    public boolean assignTrainer(Date date, Trainer trainer) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                session.setTrainer(trainer);
                return true;
            }
        }
        return false;
    }

    /**
     * Registers a participant for a session.
     * @param date The date of the session.
     * @param participant The participant to register.
     * @return True if the participant was registered, false otherwise.
     */
    public boolean registerParticipant(Date date, Participant participant) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return session.addParticipant(participant);
            }
        }
        return false;
    }

    /**
     * Assigns the course to a sector, removing it from the current sector if any.
     * @param sectorId The ID of the sector to assign the course to.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String sectorId) {
        if (!this.sectorId.equals(sectorId)) {
            Sector currentSector = Sector.getSectorById(this.sectorId);
            if (currentSector != null) {
                currentSector.removeCourse(this);
            }
            Sector newSector = Sector.getSectorById(sectorId);
            if (newSector == null) {
                newSector = new Sector(sectorId);
            }
            newSector.addCourse(this);
            this.sectorId = sectorId;
            return true;
        }
        return false;
    }
}

 class Sector {
    private String sectorId;
    private List<Course> courses = new ArrayList<>();

    private static Map<String, Sector> sectors = new HashMap<>();

public Sector() {
    }
    private Sector(String sectorId) {
        this.sectorId = sectorId;
        sectors.put(sectorId, this);
    }

    public static Sector getSectorById(String sectorId) {
        return sectors.get(sectorId);
    }

    // Getters and Setters
    public String getSectorId() {
        return sectorId;
    }

    public void setSectorId(String sectorId) {
        this.sectorId = sectorId;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Adds a course to the sector.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the sector.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

 class Session {
    private Date date;
    private Course course;
    private Trainer trainer;
    private List<Participant> participants = new ArrayList<>();

    // Getters and Setters
public Session() {
    }
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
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

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    /**
     * Adds a participant to the session.
     * @param participant The participant to add.
     * @return True if the participant was added, false otherwise (if the participant is already enrolled).
     */
    public boolean addParticipant(Participant participant) {
        return participants.add(participant);
    }
}

 class Trainer {
    private String trainerId;

    // Getters and Setters
public Trainer() {
    }
    public String getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }

    /**
     * Assigns the trainer to a session.
     * @param date The date of the session.
     * @param session The session to assign the trainer to.
     * @return True if the trainer was assigned, false otherwise.
     */
    public boolean assignToSession(Date date, Session session) {
        if (session.getDate().equals(date)) {
            session.setTrainer(this);
            return true;
        }
        return false;
    }
}

 class Document {
    private String name;

    // Getters and Setters
public Document() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Uploads a document to a course.
     * @param course The course to upload the document to.
     */
    public void uploadToCourse(Course course) {
        course.getDocuments().add(this);
    }

    /**
     * Deletes a document from a course.
     * @param course The course to delete the document from.
     */
    public void deleteFromCourse(Course course) {
        course.getDocuments().remove(this);
    }
}

 class Participant {
    private String participantId;

    // Getters and Setters
public Participant() {
    }
    public String getParticipantId() {
        return participantId;
    }

    public void setParticipantId(String participantId) {
        this.participantId = participantId;
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:11:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample5\src\FJC.java:53: 错误: 无法将类 Session中的构造器 Session应用到给定类型;
        sessions.add(new Session(date, this));
                     ^
  需要: 没有参数
  找到:    Date,Course
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample5\src\FJC.java:117: 错误: Sector(String) 在 Sector 中是 private 访问控制
                newSector = new Sector(sectorId);
                            ^
2 个错误
=== END COMPILE LOG ===*/
