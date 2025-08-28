import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    /**
     * Adds a new course to the school with a unique ID.
     * @param id The unique ID of the course.
     * @return true if the course was added successfully, otherwise false.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false; // Course ID must be unique
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector if applicable.
     * @param courseId The ID of the course to be assigned.
     * @param sectorId The ID of the sector to which the course will be assigned.
     * @return true if successful, otherwise false.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        if (course != null) {
            Sector newSector = findSectorById(sectorId);
            if (newSector != null) {
                if (course.getSector() != null) {
                    course.getSector().removeCourse(course);
                }
                newSector.addCourse(course);
                course.setSector(newSector);
                return true;
            }
        }
        return false;
    }

    private Course findCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSectorById(String id) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(id)) {
                return sector;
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
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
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

    public void setSector(Sector s) {
        this.sector = s;
    }

    /**
     * Adds a session for the course on a specific date.
     * @param date The date of the session.
     * @return The updated list of sessions.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Cannot add multiple sessions on the same date
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session on a specific date if there are no registered participants.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled successfully, otherwise false.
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
     * Adds a document to the course.
     * @param doc The document to be added.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the course.
     * @param doc The document to be removed.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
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
     * Assigns a trainer for the session if the date is in the future.
     * @param t The trainer to assign.
     * @param today The current date for comparison.
     * @return true if the trainer was assigned successfully, otherwise false.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.after(today)) {
            this.trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant for the session.
     * @param p The participant to register.
     * @param today The current date for validation.
     * @return true if the participant was registered successfully, otherwise false.
     */
    public boolean registerParticipant(Participant p, Date today) {
        for (Participant participant : registeredParticipants) {
            if (participant.getId().equals(p.getId())) {
                return false; // Duplicate participant registration
            }
        }
        registeredParticipants.add(p);
        return true;
    }
}

class Sector {
    private String id;
    private List<Course> courses;

    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

abstract class Person {
    private String id;

    public String getId() {
        return id;
    }
}

class Participant extends Person {
    public Participant(String id) {
        this.id = id;
    }
}

class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        this.id = id;
        this.isContractor = false;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:08:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R123_School_sample3\src\FJC.java:255: 错误: id 在 Person 中是 private 访问控制
        this.id = id;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_121922_gpt-4o-mini\R123_School_sample3\src\FJC.java:263: 错误: id 在 Person 中是 private 访问控制
        this.id = id;
            ^
2 个错误
=== END COMPILE LOG ===*/
