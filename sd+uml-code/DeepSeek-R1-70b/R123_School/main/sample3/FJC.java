import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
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

class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
        this.trainer = null;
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

    public boolean assignTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false; // Cannot assign trainer after session date
        }
        if (trainer == null) {
            this.trainer = newTrainer;
        } else {
            this.trainer = newTrainer; // Replace existing trainer
        }
        return true;
    }

    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false; // Cannot replace trainer after session date
        }
        this.trainer = newTrainer;
        return true;
    }

    public boolean registerParticipant(Participant participant, Date today) {
        if (date.before(today)) {
            return false; // Cannot register after session date
        }
        for (Participant p : registeredParticipants) {
            if (p.getId().equals(participant.getId())) {
                return false; // Already registered
            }
        }
        registeredParticipants.add(participant);
        return true;
    }
}

class Course {
    private String id;
    private List<Session> sessions;
    private List<Document> documents;
    private Sector sector;

    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
        this.sector = null;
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

    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions; // Session already exists
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    sessions.remove(session);
                    return true;
                } else {
                    return false; // Cannot cancel session with participants
                }
            }
        }
        return false; // Session not found
    }

    public void addDocument(Document doc) {
        this.documents.add(doc);
    }

    public void removeDocument(Document doc) {
        this.documents.remove(doc);
    }
}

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

    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false; // Course ID already exists
            }
        }
        Course newCourse = new Course(id);
        courses.add(newCourse);
        return true;
    }

    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course == null || sector == null) {
            return false; // Course or sector not found
        }

        if (course.getSector() != null) {
            // Remove from current sector
            course.getSector().removeCourse(course);
        }
        sector.addCourse(course);
        course.setSector(sector);
        return true;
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

    public void addSector(String id) {
        sectors.add(new Sector(id));
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:55:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
