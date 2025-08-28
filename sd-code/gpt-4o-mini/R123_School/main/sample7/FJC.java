import java.util.*;

class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions;
    
public Course() {
        this.sessions = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = sector;
        if (sector != null) {
            sector.addCourse(this);
        }
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public boolean addSession(String date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return false; // Session already exists for this date
        }
        sessions.add(new Session(date));
        return true;
    }

    public boolean cancelSession(String date) {
        Session session = findSessionByDate(date);
        if (session != null && session.getParticipants().isEmpty()) {
            sessions.remove(session);
            return true;
        }
        return false;
    }

    private Session findSessionByDate(String date) {
        return sessions.stream().filter(session -> session.getDate().equals(date)).findFirst().orElse(null);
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

    public List<Course> getCourses() {
        return courses;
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

class Trainer {
    private String id;

public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

class Session {
    private String date;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.participants = new ArrayList<>();
    }
    public Session(String date) {
        this.date = date;
        this.participants = new ArrayList<>();
    }

    public String getDate() {
        return date;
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

    public boolean addParticipant(Participant participant) {
        if (!participants.contains(participant)) {
            participants.add(participant);
            return true;
        }
        return false;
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
}

// Main school management
class School {
    private Map<String, Course> courses;
    private Map<String, Sector> sectors;

    public School() {
        this.courses = new HashMap<>();
        this.sectors = new HashMap<>();
    }

    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false; // Course ID already exists
        }
        courses.put(courseId, new Course(courseId));
        return true;
    }

    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) {
            return false; // Invalid course or sector ID
        }
        course.setSector(sector);
        return true;
    }

    public boolean manageSessionSchedule(String courseId, String date, boolean isAdding) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false; // Invalid course ID
        }
        if (isAdding) {
            return course.addSession(date);
        } else {
            return course.cancelSession(date);
        }
    }

    public boolean assignTrainerToSession(String courseId, String date, Trainer trainer) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false; // Invalid course ID
        }
        Session session = course.getSessions().stream()
                .filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session == null) {
            return false; // Session not found
        }
        session.setTrainer(trainer);
        return true;
    }

    public boolean registerParticipantForSession(String courseId, String date, Participant participant) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false; // Invalid course ID
        }
        Session session = course.getSessions().stream()
                .filter(s -> s.getDate().equals(date)).findFirst().orElse(null);
        if (session == null) {
            return false; // Session not found
        }
        return session.addParticipant(participant);
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:26:58
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
