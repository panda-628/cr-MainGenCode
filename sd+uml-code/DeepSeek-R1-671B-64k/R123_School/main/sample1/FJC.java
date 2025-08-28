import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

 class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
    }

    /**
     * Adds a new course with a unique case-sensitive ID.
     * @param id The unique identifier for the course
     * @return true if course was added successfully, false if ID already exists
     */
    public boolean addCourse(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                return false;
            }
        }
        courses.add(new Course(id));
        return true;
    }

    /**
     * Assigns a course to a sector and maintains bidirectional relationship.
     * @param courseId ID of the course to assign
     * @param sectorId ID of the target sector
     * @return Updated list of courses in the sector, or null if invalid IDs
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) return null;
        
        course.setSector(sector);
        return sector.getCourses();
    }

    private Course findCourseById(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) return c;
        }
        return null;
    }

    private Sector findSectorById(String id) {
        for (Sector s : sectors) {
            if (s.getId().equals(id)) return s;
        }
        return null;
    }

    /**
     * Adds a new sector to the school.
     * @param id Unique sector ID
     * @return true if added successfully, false if ID exists
     */
    public boolean addSector(String id) {
        for (Sector s : sectors) {
            if (s.getId().equals(id)) return false;
        }
        sectors.add(new Sector(id));
        return true;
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
        return new ArrayList<>(sessions);
    }

    public Sector getSector() {
        return sector;
    }

    /**
     * Sets the sector for this course and updates bidirectional references.
     * @param newSector The new sector to assign
     */
    public void setSector(Sector newSector) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = newSector;
        if (newSector != null && !newSector.getCourses().contains(this)) {
            newSector.addCourse(this);
        }
    }

    /**
     * Adds a session to the course if no session exists for the date.
     * @param dateStr Date in "yyyy-MM-dd" format
     * @return Updated list of sessions
     */
    public List<Session> addSession(String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            boolean exists = sessions.stream().anyMatch(s -> s.getDate().equals(date));
            if (!exists) {
                sessions.add(new Session(date));
            }
            return new ArrayList<>(sessions);
        } catch (DateTimeParseException e) {
            return new ArrayList<>(sessions);
        }
    }

    /**
     * Cancels a session if it has no participants.
     * @param dateStr Date in "yyyy-MM-dd" format
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelSession(String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            Iterator<Session> it = sessions.iterator();
            while (it.hasNext()) {
                Session s = it.next();
                if (s.getDate().equals(date)) {
                    if (s.getParticipants().isEmpty()) {
                        it.remove();
                        return true;
                    } else {
                        return false;
                    }
                }
            }
            return false;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public void addDocument(Document doc) {
        if (!documents.contains(doc)) {
            documents.add(doc);
        }
    }

    public void removeDocument(Document doc) {
        documents.remove(doc);
    }

    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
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

    public List<Participant> getParticipants() {
        return new ArrayList<>(registeredParticipants);
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer if session date is in the future.
     * @param t Trainer to assign
     * @param today Current date reference
     * @return true if assignment succeeded
     */
    public boolean assignTrainer(Trainer t, LocalDate today) {
        if (today.isBefore(date)) {
            trainer = t;
            return true;
        }
        return false;
    }

    /**
     * Replaces existing trainer if session date is in the future.
     * @param newTrainer New trainer to assign
     * @param today Current date reference
     * @return true if replacement succeeded
     */
    public boolean replaceTrainer(Trainer newTrainer, LocalDate today) {
        if (today.isBefore(date)) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    /**
     * Registers participant if not already enrolled and session is upcoming.
     * @param p Participant to register
     * @param today Current date reference
     * @return true if registration succeeded
     */
    public boolean registerParticipant(Participant p, LocalDate today) {
        if (today.isAfter(date) || registeredParticipants.contains(p)) {
            return false;
        }
        registeredParticipants.add(p);
        return true;
    }
}

class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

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

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-06-27 12:50:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
