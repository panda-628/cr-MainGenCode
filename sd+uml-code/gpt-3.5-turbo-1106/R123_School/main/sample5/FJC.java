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

    public boolean addCourse(String id) {
        Course newCourse = new Course(id);
        return courses.add(newCourse);
    }

    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
        if (course != null && sector != null) {
            if (course.getSector() != null) {
                course.getSector().removeCourse(course);
            }
            course.setSector(sector);
            sector.addCourse(course);
            return true;
        }
        return false;
    }

    private Course findCourseById(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSectorById(String sectorId) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(sectorId)) {
                return sector;
            }
        }
        return null;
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

    public List<Session> addSession(Date date) {
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    public boolean cancelSession(Date date) {
        Session sessionToRemove = null;
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessionToRemove = session;
                break;
            }
        }
        if (sessionToRemove != null) {
            sessions.remove(sessionToRemove);
            return true;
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

    public boolean assignTrainer(Trainer t, Date today) {
        if (today.before(date)) {
            trainer = t;
            return true;
        }
        return false;
    }

    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (today.before(date)) {
            trainer = newTrainer;
            return true;
        }
        return false;
    }

    public boolean registerParticipant(Participant p, Date today) {
        if (today.before(date) && !registeredParticipants.contains(p)) {
            registeredParticipants.add(p);
            return true;
        }
        return false;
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
        courses.add(course);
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
}

class Participant extends Person {
}

class Trainer extends Person {
    private boolean isContractor;

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-29 04:05:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
