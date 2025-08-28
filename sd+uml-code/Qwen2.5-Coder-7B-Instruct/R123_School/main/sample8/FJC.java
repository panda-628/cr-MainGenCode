import java.util.*;

 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        if (id == null || id.isEmpty()) {
            return false;
        }
        for (Course course : courses) {
            if (course.getId().equalsIgnoreCase(id)) {
                return false;
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return The updated list of courses.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Sector sector = findSectorById(sectorId);
        if (sector == null) {
            throw new IllegalArgumentException("Sector not found");
        }
        Course course = findCourseById(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found");
        }
        if (course.getSector() != null) {
            course.getSector().getCourses().remove(course);
        }
        course.setSector(sector);
        sector.getCourses().add(course);
        return courses;
    }

    private Sector findSectorById(String sectorId) {
        for (Sector sector : sectors) {
            if (sector.getId().equalsIgnoreCase(sectorId)) {
                return sector;
            }
        }
        return null;
    }

    private Course findCourseById(String courseId) {
        for (Course course : courses) {
            if (course.getId().equalsIgnoreCase(courseId)) {
                return course;
            }
        }
        return null;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }
}

 class Course {
    private String id;
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

    public Course(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    /**
     * Adds a new session if it does not already exist for the given date.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions;
            }
        }
        sessions.add(new Session(date));
        return sessions;
    }

    /**
     * Cancels a session if it is empty.
     * @param date The date of the session to cancel.
     * @return true if the session is canceled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true;
            }
        }
        return false;
    }

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

 class Session {
    private Date date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return registeredParticipants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to the session.
     * @param t The trainer to assign.
     * @param today The current date to check if the assignment is allowed.
     * @return true if the trainer is assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (!today.after(date)) {
            return false;
        }
        trainer = t;
        return true;
    }

    /**
     * Replaces the trainer for the session.
     * @param newTrainer The new trainer to replace the current one.
     * @param today The current date to check if the replacement is allowed.
     * @return true if the trainer is replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (!today.after(date)) {
            return false;
        }
        trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for the session.
     * @param p The participant to register.
     * @param today The current date to check if the registration is allowed.
     * @return true if the participant is registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (!today.after(date)) {
            return false;
        }
        if (registeredParticipants.contains(p)) {
            return false;
        }
        registeredParticipants.add(p);
        return true;
    }
}

 class Sector {
    private String id;

    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

 class Document {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

 class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

 class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        super(id);
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean isContractor) {
        this.isContractor = isContractor;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:19:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample8\src\FJC.java:41: 错误: 找不到符号
            course.getSector().getCourses().remove(course);
                              ^
  符号:   方法 getCourses()
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample8\src\FJC.java:44: 错误: 找不到符号
        sector.getCourses().add(course);
              ^
  符号:   方法 getCourses()
  位置: 类型为Sector的变量 sector
2 个错误
=== END COMPILE LOG ===*/
