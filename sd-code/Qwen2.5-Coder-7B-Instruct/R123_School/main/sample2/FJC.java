import java.util.*;

 class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions;
    private List<Document> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    /**
     * Adds a session to the course if it doesn't already exist for that date.
     * @param date The date of the session.
     * @return true if the session was added, false otherwise.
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
     * Cancels a session if it exists and has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled, false otherwise.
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

    /**
     * Assigns the course to a new sector, removing it from the current sector if any.
     * @param sector The new sector to assign the course to.
     * @return true if the course was successfully assigned, false otherwise.
     */
    public boolean assignToSector(Sector sector) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = sector;
        sector.addCourse(this);
        return true;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.trainer = null;
        this.participants = new ArrayList<>();
    }
    public Session(Date date) {
        this.date = date;
        this.trainer = null;
        this.participants = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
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
     * Assigns or replaces a trainer for the session.
     * @param trainer The trainer to assign.
     * @return true if the trainer was assigned, false otherwise.
     */
    public boolean assignTrainer(Trainer trainer) {
        this.trainer = trainer;
        return true;
    }
}

 class Trainer {
    private String id;
    private List<Session> sessions;

public Trainer() {
        this.sessions = new ArrayList<>();
    }
    public Trainer(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    /**
     * Assigns a trainer to lead a session.
     * @param session The session to lead.
     */
    public void leadSession(Session session) {
        session.setTrainer(this);
        sessions.add(session);
    }
}

 class Participant {
    private String id;

public Participant() {
    }
    public Participant(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    /**
     * Enrolls a participant in a session.
     * @param date The date of the session.
     * @param course The course of the session.
     * @return true if the participant was enrolled, false otherwise.
     */
    public boolean enrollInSession(Date date, Course course) {
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                if (!session.getParticipants().contains(this)) {
                    session.getParticipants().add(this);
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}

 class Document {
    private String name;

public Document() {
    }
    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Uploads a document to a course.
     * @param course The course to upload to.
     */
    public void uploadToCourse(Course course) {
        course.getDocuments().add(this);
    }

    /**
     * Deletes a document from a course.
     * @param course The course to delete from.
     */
    public void deleteFromCourse(Course course) {
        course.getDocuments().remove(this);
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:32:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
