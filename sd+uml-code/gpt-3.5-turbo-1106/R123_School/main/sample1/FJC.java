import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Add a new course to the school.
     * @param id The unique ID of the course.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        // Add course logic
        return true;
    }

    /**
     * Assign a course to a sector.
     * @param courseId The ID of the course to be assigned.
     * @param sectorId The ID of the sector to which the course will be assigned.
     * @return The updated list of courses after assignment.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        // Assign course to sector logic
        return new ArrayList<>();
    }
}

 class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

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
     * Add a session to the course's schedule.
     * @param date The date of the session to be added.
     * @return The updated list of sessions for the course.
     */
    public List<Session> addSession(Date date) {
        // Add session logic
        return new ArrayList<>();
    }

    /**
     * Cancel a session from the course's schedule.
     * @param date The date of the session to be canceled.
     * @return true if the session is canceled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        // Cancel session logic
        return true;
    }

    public void addDocument(Document doc) {
        // Add document logic
    }

    public void removeDocument(Document doc) {
        // Remove document logic
    }
}

 class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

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
     * Assign a trainer to lead the session.
     * @param t The trainer to be assigned.
     * @param today The current date.
     * @return true if the trainer is assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer t, Date today) {
        // Assign trainer logic
        return true;
    }

    /**
     * Replace the current trainer with a new trainer for the session.
     * @param newTrainer The new trainer to be assigned.
     * @param today The current date.
     * @return true if the trainer is replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        // Replace trainer logic
        return true;
    }

    /**
     * Register a participant for the session.
     * @param p The participant to be registered.
     * @param today The current date.
     * @return true if the participant is registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant p, Date today) {
        // Register participant logic
        return true;
    }
}

 class Sector {
    private String id;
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

    public String getId() {
        return id;
    }
}

 class Participant extends Person {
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
2025-06-29 04:11:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
