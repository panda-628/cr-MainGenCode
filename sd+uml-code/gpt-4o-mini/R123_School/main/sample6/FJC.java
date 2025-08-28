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

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course with a unique ID to the school.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully, false if the ID already exists.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false; // Course ID already exists
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector if necessary.
     * @param courseId The ID of the course to be assigned.
     * @param sectorId The ID of the sector to which the course will be assigned.
     * @return true if the assignment is successful, false if course or sector does not exist.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = null;
        Sector newSector = null;

        for (Course c : courses) {
            if (c.getId().equals(courseId)) {
                course = c;
                break;
            }
        }

        for (Sector s : sectors) {
            if (s.getId().equals(sectorId)) {
                newSector = s;
                break;
            }
        }

        if (course == null || newSector == null) {
            return false; // Course or sector not found
        }

        // Remove from current sector if exists
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }

        course.setSector(newSector);
        newSector.addCourse(course);
        return true;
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
     * Adds a session to the course for a specific date.
     * @param date The date of the session.
     * @return A list of sessions including the newly added one.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session already exists for this date
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session on a specific date.
     * @param date The date of the session to be canceled.
     * @return true if the session is canceled successfully, false if participants are registered.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    sessions.remove(session);
                    return true; // Session canceled
                } else {
                    return false; // Cannot cancel, participants are registered
                }
            }
        }
        return false; // Session not found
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
     * Assigns a trainer to this session.
     * @param trainer The trainer to be assigned.
     * @param today The current date for validation.
     * @return true if the trainer is assigned successfully, false if the session has started.
     */
    public boolean assignTrainer(Trainer trainer, Date today) {
        if (date.before(today)) {
            return false; // Cannot assign trainer to a past session
        }
        this.trainer = trainer;
        return true;
    }

    /**
     * Replaces the current trainer with a new one.
     * @param newTrainer The new trainer to assign.
     * @param today The current date for validation.
     * @return true if the trainer is replaced successfully, false if the session has started.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false; // Cannot replace trainer for a past session
        }
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for this session.
     * @param participant The participant to register.
     * @param today The current date for validation.
     * @return true if the participant is registered, false if already registered.
     */
    public boolean registerParticipant(Participant participant, Date today) {
        if (date.before(today)) {
            return false; // Cannot register for a past session
        }
        if (registeredParticipants.contains(participant)) {
            return false; // Participant already registered
        }
        registeredParticipants.add(participant);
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
    protected String id;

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
2025-06-30 13:19:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
