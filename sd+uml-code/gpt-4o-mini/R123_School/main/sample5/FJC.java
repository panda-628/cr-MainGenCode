import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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
     * Add a new course to the school.
     * @param id The unique ID of the course.
     * @return true if the course was added successfully; false if the ID already exists.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false; // Duplicate ID
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assign a course to a sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign the course to.
     * @return A list of courses in the specified sector, or an empty list if unsuccessful.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course courseToAssign = null;
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                courseToAssign = course;
                break;
            }
        }
        if (courseToAssign == null) {
            return new ArrayList<>(); // Course not found
        }

        // Remove from current sector if exists
        if (courseToAssign.getSector() != null) {
            courseToAssign.getSector().removeCourse(courseToAssign);
        }

        // Find the sector and assign
        for (Sector sector : sectors) {
            if (sector.getId().equals(sectorId)) {
                courseToAssign.setSector(sector);
                sector.addCourse(courseToAssign);
                return sector.getCourses();
            }
        }
        return new ArrayList<>(); // Sector not found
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
     * Add a session to the course for a specific date.
     * @param date The date of the session.
     * @return The updated list of sessions for the course.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session already exists for this date
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions; // Return updated list
    }

    /**
     * Cancel a session for a specific date.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled; false if it could not be canceled.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    sessions.remove(session);
                    return true; // Successfully canceled
                } else {
                    return false; // Cannot cancel session with participants
                }
            }
        }
        return false; // Session not found
    }

    /**
     * Add a document to the course.
     * @param doc The document to add.
     */
    public void addDocument(Document doc) {
        documents.add(doc);
    }

    /**
     * Remove a document from the course.
     * @param doc The document to remove.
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
     * Assign a trainer to the session.
     * @param t The trainer to assign.
     * @param today The current date for validation.
     * @return true if the trainer was assigned successfully; false if the session has already started.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        if (today.after(date)) {
            return false; // Cannot assign trainer to past session
        }
        this.trainer = t;
        return true;
    }

    /**
     * Replace the current trainer with a new trainer.
     * @param newTrainer The new trainer to assign.
     * @param today The current date for validation.
     * @return true if the trainer was replaced successfully; false if the session has already started.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        return assignTrainer(newTrainer, today);
    }

    /**
     * Register a participant for the session.
     * @param p The participant to register.
     * @param today The current date for validation.
     * @return true if the participant was registered successfully; false if already registered or session is in the past.
     */
    public boolean registerParticipant(Participant p, Date today) {
        if (today.after(date)) {
            return false; // Cannot register for past session
        }
        for (Participant participant : registeredParticipants) {
            if (participant.getId().equals(p.getId())) {
                return false; // Duplicate registration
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

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Add a course to the sector.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Remove a course from the sector.
     * @param course The course to remove.
     */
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
        // set id using a setter or through a constructor method
    }
}

class Trainer extends Person {
    private boolean isContractor;

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-30 13:21:44
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
