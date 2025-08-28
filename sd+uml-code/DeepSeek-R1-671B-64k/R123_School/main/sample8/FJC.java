import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Retrieves a copy of the list of all courses in the school.
     * @return A list of courses.
     */
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    /**
     * Retrieves a copy of the list of all sectors in the school.
     * @return A list of sectors.
     */
    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
    }

    /**
     * Adds a new course with the provided unique ID.
     * @param id The case-sensitive unique ID of the course.
     * @return true if the course was added successfully, false if the ID already exists.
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
     * Assigns a course to a sector, ensuring the course belongs to exactly one sector.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the target sector.
     * @return The updated list of courses in the sector, or an empty list if the course or sector is not found.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) {
            return Collections.emptyList();
        }
        course.setSector(sector);
        return sector.getCourses();
    }

    private Course findCourseById(String id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    private Sector findSectorById(String id) {
        return sectors.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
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

    /**
     * Retrieves a copy of the list of sessions for this course.
     * @return A list of sessions.
     */
    public List<Session> getSessions() {
        return new ArrayList<>(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector for this course, updating bidirectional references.
     * @param s The new sector to assign.
     */
    public void setSector(Sector s) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = s;
        if (s != null) {
            s.addCourse(this);
        }
    }

    /**
     * Adds a session to the course on the specified date if no session exists for that date.
     * @param date The date of the session to add.
     * @return The updated list of sessions for this course.
     */
    public List<Session> addSession(LocalDate date) {
        boolean exists = sessions.stream().anyMatch(s -> s.getDate().equals(date));
        if (!exists) {
            sessions.add(new Session(date));
        }
        return getSessions();
    }

    /**
     * Cancels a session on the specified date if it exists and has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was successfully canceled, false otherwise.
     */
    public boolean cancelSession(LocalDate date) {
        Iterator<Session> iterator = sessions.iterator();
        while (iterator.hasNext()) {
            Session session = iterator.next();
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    iterator.remove();
                    return true;
                }
                return false;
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
    private LocalDate date;
    private List<Participant> registeredParticipants = new ArrayList<>();
    private Trainer trainer;

    public Session(LocalDate date) {
        this.date = date;
    }

    public LocalDate getDate() {
        return date;
    }

    /**
     * Retrieves a copy of the list of participants registered in this session.
     * @return A list of participants.
     */
    public List<Participant> getParticipants() {
        return new ArrayList<>(registeredParticipants);
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session if today's date is before the session date.
     * @param t The trainer to assign.
     * @param today The current date to check against the session date.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (today.isBefore(date)) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces the current trainer with a new one if today's date is before the session date.
     * @param newTrainer The new trainer to assign.
     * @param today The current date to check against the session date.
     * @return true if the replacement was successful, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (today.isBefore(date) && trainer != null) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant in this session if not already registered and the session hasn't started.
     * @param p The participant to register.
     * @param today The current date to validate the registration.
     * @return true if registration was successful, false otherwise.
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (today.isAfter(date)) {
            return false;
        }
        if (!registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false;
    }
}

class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    /**
     * Retrieves a copy of the list of courses assigned to this sector.
     * @return A list of courses.
     */
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

class Participant extends Person {
    // No additional fields beyond Person's id
}

class Trainer extends Person {
    private boolean isContractor;

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:50:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
