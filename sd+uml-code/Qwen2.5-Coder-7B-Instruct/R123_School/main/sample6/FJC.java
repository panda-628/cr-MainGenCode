import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

abstract class Person {
    private String id;

    public String getId() {
        return id;
    }

    public Person(String id) {
        this.id = id;
    }
}

class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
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
     * Assigns a trainer to the session if it hasn't started.
     * @param t The trainer to assign.
     * @param today The current date to check if the session has started.
     * @return true if the trainer is assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (date.before(today)) {
            return false;
        }
        this.trainer = t;
        return true;
    }

    /**
     * Replaces the trainer if it hasn't started.
     * @param newTrainer The new trainer to replace the current trainer.
     * @param today The current date to check if the session has started.
     * @return true if the trainer is replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false;
        }
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant in the session if it hasn't started.
     * @param p The participant to register.
     * @param today The current date to check if the session has started.
     * @return true if the participant is registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (date.before(today)) {
            return false;
        }
        return registeredParticipants.add(p);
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
     * Adds a session if it doesn't already exist for that date.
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
     * Cancels a session if it exists and has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session is canceled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        Iterator<Session> iterator = sessions.iterator();
        while (iterator.hasNext()) {
            Session session = iterator.next();
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a document to the course.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Removes a document from the course.
     * @param doc The document to remove.
     */
    public void removeDocument(Document doc) {
        documents.remove(doc);
    }
}

class Sector {
    private String id;

    public Sector(String id) {
        this.id = id;
    }
}

class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course if it doesn't already exist.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false;
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from the current sector if necessary.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return The updated list of courses.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Sector sector = null;
        for (Sector s : sectors) {
            if (s.getId().equals(sectorId)) {
                sector = s;
                break;
            }
        }
        if (sector == null) {
            sector = new Sector(sectorId);
            sectors.add(sector);
        }

        Iterator<Course> iterator = courses.iterator();
        while (iterator.hasNext()) {
            Course course = iterator.next();
            if (course.getId().equals(courseId)) {
                course.setSector(sector);
                return courses;
            }
        }
        return courses;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:20:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R123_School_sample6\src\FJC.java:234: 错误: 找不到符号
            if (s.getId().equals(sectorId)) {
                 ^
  符号:   方法 getId()
  位置: 类型为Sector的变量 s
1 个错误
=== END COMPILE LOG ===*/
