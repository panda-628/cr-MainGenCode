// Javadoc comments are included in the code blocks below.

/**
 * Manages courses offered by a school.
 */
 class School {
    private List<Course> courses;
    private List<Sector> sectors;

    /**
     * Constructs a School with empty courses and sectors lists.
     */
    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    /**
     * Retrieves all courses offered by the school.
     * @return A list of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Retrieves all sectors in the school.
     * @return A list of sectors.
     */
    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course with a unique id.
     * @param courseId The unique id of the course.
     * @return true if successful, false otherwise.
     */
    public boolean addCourse(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return false;
            }
        }
        courses.add(new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a specific sector.
     * @param courseId The id of the course to be assigned.
     * @param sectorId The id of the sector to be assigned to.
     * @return The modified courses list or a list containing the moved course.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                // Remove from current sector
                Sector currentSector = course.getSector();
                if (currentSector != null) {
                    currentSector.remove(course);
                }
                // Add to new sector
                Sector newSector = new Sector(sectorId);
                newSector.addCourse(course);
                courses.add(course);
                return courses;
            }
        }
        // Course not found, return original list
        return courses;
    }

    /**
     * Retrieves a course by its unique id.
     * @param courseId The unique id of the course.
     * @return The course or null if not found.
     */
    public Course getId(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    /**
     * Sets the sector of a course.
     * @param courseId The id of the course.
     * @param sector The id of the new sector.
     */
    public void setSector(String courseId, String sectorId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                course.setSector(new Sector(sectorId));
                return;
            }
        }
    }
}

/**
 * Manages courses and their associated documents.
 */
 class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    /**
     * Constructs a Course with empty lists for documents and sessions, and null sector.
     */
    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
        this.sector = null;
    }

    /**
     * Retrieves the id of the course.
     * @return The id of the course.
     */
    public String getId() {
        return id;
    }

    /**
     * Retrieves the documents associated with the course.
     * @return A list of documents.
     */
    public List<Document> getDocuments() {
        return documents;
    }

    /**
     * Retrieves the sessions associated with the course.
     * @return A list of sessions.
     */
    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Sets the id of the course.
     * @param id The new id of the course.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Adds a document to the course.
     * @param document The document to add.
     */
    public void addDocument<Document>(Document document) {
        documents.add(document);
    }

    /**
     * Removes a document from the course.
     * @param document The document to remove.
     */
    public void removeDocument<Document>(Document document) {
        documents.remove(document);
    }

    /**
     * Adds a session to the course for a specific date.
     * @param date The date of the session.
     */
    public boolean addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return false;
            }
        }
        sessions.add(new Session(date));
        return true;
    }

    /**
     * Cancels a session if it has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was successfully canceled, false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                for (Participant participant : session.getParticipants()) {
                    if (participant != null) {
                        return false;
                    }
                }
                session.remove(session);
                return true;
            }
        }
        return false;
    }
}

/**
 * Manages sessions within a course.
 */
 class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    /**
     * Constructs a Session with default values.
     */
    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
        this.trainer = null;
    }

    /**
     * Retrieves the date of the session.
     * @return The date of the session.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Retrieves the registered participants in the session.
     * @return A list of participants.
     */
    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    /**
     * Retrieves the trainer of the session.
     * @return The trainer or null if none.
     */
    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Sets the date of the session.
     * @param date The new date of the session.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Sets the registered participants for the session.
     * @param participants The new list of participants.
     * @param date The date of the session.
     */
    public boolean registerParticipant(Participant participant, Date date) {
        if (participant == null) {
            return false;
        }
        for (Participant p : registeredParticipants) {
            if (p == participant) {
                return false;
            }
        }
        registeredParticipants.add(participant);
        return true;
    }

    /**
     * Sets the trainer for the session.
     * @param trainer The new trainer.
     * @param date The date of the session.
     */
    public boolean assignTrainer(Trainer trainer, Date date) {
        if (date >= trainersOldestDate) {
            return false;
        }
        if (trainer == null) {
            return false;
        }
        if (trainer.isContractor()) {
            return false;
        }
        if (trainer != this.trainer) {
            this.trainer = trainer;
        }
        return true;
    }

    /**
     * Replaces the current trainer with a new one.
     * @param newTrainer The new trainer.
     * @param date The date of the session.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date date) {
        if (date >= trainersOldestDate) {
            return false;
        }
        if (newTrainer == null) {
            return false;
        }
        if (newTrainer.isContractor()) {
            return false;
        }
        if (newTrainer != this.trainer) {
            this.trainer = newTrainer;
        }
        return true;
    }
}

/**
 * Manages sectors and their associated courses.
 */
 class Sector {
    private String id;

    /**
     * Constructs a Sector with an empty id.
     */
    public Sector(String id) {
        this.id = id;
    }

    /**
     * Retrieves the id of the sector.
     * @return The id of the sector.
     */
    public String getId() {
        return id;
    }

    /**
     * Adds a course to the sector.
     * @param courseId The id of the course to add.
     */
    public void addCourse(Course course) {
        if (course.getSector() != null) {
            removeCourse(course);
        }
        course.setSector(this);
        addToSector(course);
    }

    /**
     * Removes a course from the sector.
     * @param courseId The id of the course to remove.
     */
    public void removeCourse(Course course) {
        for (Sector sector : sectors) {
            if (course.getId().equals(sector.getCourses().iterator().next().getId())) {
                sector.remove(Course.class);
                return;
            }
        }
    }

    /**
     * Adds a course to the sector.
     * @param courseId The id of the course to add.
     */
    public void addToSector(Course course) {
        if (course.getSector() != null) {
            removeCourse(course);
        }
        course.setSector(this);
        courses.add(course);
    }

    /**
     * Retrieves the courses in the sector.
     * @return A list of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Manages documents associated with courses.
 */
 class Document {
    private String name;

    /**
     * Constructs a Document with an empty name.
     */
    public Document(String name) {
        this.name = name;
    }

    /**
     * Retrieves the name of the document.
     * @return The name of the document.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the document.
     * @param name The new name of the document.
     */
    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Manages participants in sessions.
 */
 class Participant extends Person {
    private List<Session> sessions;

    /**
     * Constructs a Participant with an empty list of sessions.
     */
    public Participant() {
        super(null);
        sessions = new ArrayList<>();
    }

    /**
     * Adds a session for the participant.
     * @param session The session to add.
     */
    public void addSession(Session session) {
        if (session.getTrainer() != null && session.getTrainer().isContractor()) {
            return;
        }
        sessions.add(session);
    }

    /**
     * Retrieves the sessions for the participant.
     * @return A list of sessions.
     */
    public List<Session> getSessions() {
        return sessions;
    }

    /**
     * Sets the id of the participant.
     * @param id The new id of the participant.
     */
    public void setId(String id) {
        super(id);
    }

    /**
     * Sets the name of the participant.
     * @param name The new name of the participant.
     */
    public void setName(String name) {
        super(name);
    }

    /**
     * Sets the list of sessions for the participant.
     * @param sessions The new list of sessions.
     */
    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }
}

/**
 * Manages trainers, both regular and contractors.
 */
 class Trainer extends Person {
    private boolean isContractor;

    /**
     * Constructs a Trainer with an empty isContractor flag.
     */
    public Trainer() {
        super(null);
        isContractor = false;
    }

    /**
     * Sets the contractor status of the trainer.
     * @param isContractor The new contractor status.
     */
    public void setIsContractor(boolean isContractor) {
        this.isContractor = isContractor;
    }

    /**
     * Adds a new session.
     * @param session The session to add.
     */
    public boolean addSession(Session session) {
        if (session.getTrainer() == null || session.getTrainer().isContractor()) {
            return false;
        }
        session.setTrainer(this);
        return true;
    }

    /**
     * Replaces the current trainer with a new one.
     * @param newTrainer The new trainer.
     */
    public boolean replaceTrainer(Trainer newTrainer) {
        if (newTrainer.isContractor()) {
            return false;
        }
        if (newTrainer != this) {
            this.setContractor(newTrainer.isContractor());
            this.setTrainer(newTrainer);
        }
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:158: 错误: 需要'('
    public void addDocument<Document>(Document document) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:158: 错误: 非法的类型开始
    public void addDocument<Document>(Document document) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:166: 错误: 需要'('
    public void removeDocument<Document>(Document document) {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample9\src\FJC.java:166: 错误: 非法的类型开始
    public void removeDocument<Document>(Document document) {
                                        ^
4 个错误
=== END COMPILE LOG ===*/
