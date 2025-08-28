// Course class manages the details of a course, including its sessions and attached documents.
 class Course {
    private String id;
    private String name;
    private String description;
    private List<Document> documents;
    private List<Sector> sectors;
    private List<Session> sessions;

    // Constructor initializes the course details.
public Course() {
        this.documents = new ArrayList<>();
        this.sectors = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }
    public Course(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.documents = new ArrayList<>();
        this.sectors = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }

    // Getter for the course's ID.
    public String getId() {
        return id;
    }

    // Setter for the course's ID.
    public void setId(String id) {
        this.id = id;
    }

    // Getter for the course's name.
    public String getName() {
        return name;
    }

    // Setter for the course's name.
    public void setName(String name) {
        this.name = name;
    }

    // Getter for the course's description.
    public String getDescription() {
        return description;
    }

    // Setter for the course's description.
    public void setDescription(String description) {
        this.description = description;
    }

    // Getter for the list of documents attached to the course.
    public List<Document> getDocuments() {
        return documents;
    }

    // Setter for the list of documents attached to the course.
    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    // Getter for the list of assigned sectors.
    public List<Sector> getSectors() {
        return sectors;
    }

    // Setter for the list of assigned sectors.
    public void setSectors(List<Sector> sectors) {
        this.sectors = sectors;
    }

    // Getter for the list of sessions.
    public List<Session> getSessions() {
        return sessions;
    }

    // Setter for the list of sessions.
    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    // Adds a new course with a unique ID.
    public boolean addCourse(String courseId) {
        if (containsCourseById(courseId)) {
            return false;
        }
        return true;
    }

    // Assigns a course to a sector.
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        if (course == null) {
            return false;
        }

        // Remove from current sector if exists.
        Sector currentSector = course.getSectors().iterator();
        boolean currentSectorAssigned = false;
        for (Sector s : currentSector) {
            if (s.getId().equals(sectorId)) {
                currentSectorAssigned = true;
                s.remove();
            }
        }

        if (currentSectorAssigned) {
            return true;
        }

        // Add to new sector.
        Sector newSector = new Sector(sectorId);
        newSector.addCourse(course);
        course.addSector(newSector);
        return true;
    }

    // Adds a session to a course.
    public boolean addSession(String courseId, Date date) {
        if (!courseExists(courseId)) {
            return false;
        }

        // Check if date is already present.
        for (Session session : getSessions()) {
            if (session.getDate().equals(date)) {
                return false;
            }
        }

        // Add the session.
        Session session = new Session(date, courseId);
        session.addTrainers();
        session.addParticipants();
        session.addToCourse(course);
        course.addSession(session);
        return true;
    }

    // Removes a session from a course if it has no participants.
    public boolean removeSession(String courseId, Date date) {
        if (!courseExists(courseId)) {
            return false;
        }

        // Find the session to remove.
        Session session = findSessionByCourseIdAndDate(courseId, date);
        if (session == null) {
            return false;
        }

        // Check if session has participants.
        if (session.getParticipants().isEmpty()) {
            session.remove();
            return true;
        }

        return false;
    }

    // Assigns a trainer to a session.
    public boolean assignTrainer(String sessionId, String trainerId) {
        Session session = findSessionById(sessionId);
        if (session == null) {
            return false;
        }

        // Replace the trainer if already exists.
        session.setTrainers(session.getTrainers().iterator().next());
        session.removeTrainer(trainerId);
        session.addTrainer(trainerId);
        return true;
    }

    // Adds a participant to a session.
    public boolean addParticipant(String sessionId, String participantId) {
        Session session = findSessionById(sessionId);
        if (session == null) {
            return false;
        }

        // Check if participant is already enrolled.
        for (Participant participant : session.getParticipants()) {
            if (participant.getId().equals(participantId)) {
                return false;
            }
        }

        // Add the participant.
        session.addParticipant(participantId);
        return true;
    }
}

// Sector class manages the assignment of courses within a specific sector.
 class Sector {
    private String id;
    private String name;
    private List<Course> courses;

    // Constructor initializes the sector details.
public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    // Getter for the sector's ID.
    public String getId() {
        return id;
    }

    // Setter for the sector's ID.
    public void setId(String id) {
        this.id = id;
    }

    // Getter for the sector's name.
    public String getName() {
        return name;
    }

    // Setter for the sector's name.
    public void setName(String name) {
        this.name = name;
    }

    // Getter for the list of courses in the sector.
    public List<Course> getCourses() {
        return courses;
    }

    // Setter for the list of courses in the sector.
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    // Adds a course to the sector.
    public void addCourse(Course course) {
        courses.add(course);
    }

    // Removes a course from the sector.
    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

// Session class manages the details of a session, including trainers and participants.
 class Session {
    private Date date;
    private Course courseId;
    private List<Trainer> trainers;
    private List<Participant> participants;

    // Constructor initializes the session details.
public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(Date date, Course courseId) {
        this.date = date;
        this.courseId = courseId;
        this trained = new ArrayList<>();
        this.participants = new ArrayList<>();
    }

    // Getter for the session's date.
    public Date getDate() {
        return date;
    }

    // Setter for the session's date.
    public void setDate(Date date) {
        this.date = date;
    }

    // Getter for the session's course ID.
    public String getCourseId() {
        return courseId;
    }

    // Setter for the session's course ID.
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    // Getter for the list of trainers.
    public List<Trainer> getTrainers() {
        return trainers;
    }

    // Setter for the list of trainers.
    public void setTrainers(List<Trainer> trainers) {
        this.trained = trainers;
    }

    // Getter for the list of participants.
    public List<Participant> getParticipants() {
        return participants;
    }

    // Setter for the list of participants.
    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    // Adds a trainer to the session.
    public void addTrainer(String trainerId) {
        if (containsTrainer(trainerId)) {
            return;
        }
        trainers.add(new Trainer(trainerId));
    }

    // Removes a trainer from the session.
    public void removeTrainer(String trainerId) {
        trainers.remove(new Trainer(trainerId));
    }

    // Adds a participant to the session.
    public void addParticipant(String participantId) {
        if (containsParticipant(participantId)) {
            return;
        }
        participants.add(new Participant(participantId));
    }

    // Removes a participant from the session.
    public void removeParticipant(String participantId) {
        participants.remove(new Participant(participantId));
    }

    // Checks if the trainer exists.
    private boolean containsTrainer(String trainerId) {
        for (Trainer trainer : getTrainers()) {
            if (trainer.getId().equals(trainerId)) {
                return true;
            }
        }
        return false;
    }

    // Checks if the participant exists.
    private boolean containsParticipant(String participantId) {
        for (Participant participant : getParticipants()) {
            if (participant.getId().equals(participantId)) {
                return true;
            }
        }
        return false;
    }
}

// Trainer class manages the details of a trainer.
 class Trainer {
    private String id;
    private String name;

    // Constructor initializes the trainer details.
public Trainer() {
    }
    public Trainer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter for the trainer's ID.
    public String getId() {
        return id;
    }

    // Setter for the trainer's ID.
    public void setId(String id) {
        this.id = id;
    }

    // Getter for the trainer's name.
    public String getName() {
        return name;
    }

    // Setter for the trainer's name.
    public void setName(String name) {
        this.name = name;
    }
}

// Participant class manages the details of a participant.
 class Participant {
    private String id;
    private String name;

    // Constructor initializes the participant details.
public Participant() {
    }
    public Participant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter for the participant's ID.
    public String getId() {
        return id;
    }

    // Setter for the participant's ID.
    public void setId(String id) {
        this.id = id;
    }

    // Getter for the participant's name.
    public String getName() {
        return name;
    }

    // Setter for the participant's name.
    public void setName(String name) {
        this.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample8\src\FJC.java:258: 错误: 不是语句
        this trained = new ArrayList<>();
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample8\src\FJC.java:258: 错误: 需要';'
        this trained = new ArrayList<>();
            ^
2 个错误
=== END COMPILE LOG ===*/
