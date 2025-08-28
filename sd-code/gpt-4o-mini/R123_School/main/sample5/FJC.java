import java.util.*;

class Course {
    private String id;
    private Sector sector;
    private List<Session> sessions;
    private Set<String> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new HashSet<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
        this.documents = new HashSet<>();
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
        if (sessions.stream().anyMatch(s -> s.getDate().equals(date))) {
            return false; // Session already exists for this date
        }
        sessions.add(new Session(date));
        return true;
    }

    public boolean cancelSession(String date) {
        Optional<Session> sessionOpt = sessions.stream().filter(s -> s.getDate().equals(date)).findFirst();
        if (sessionOpt.isPresent() && sessionOpt.get().getParticipants().isEmpty()) {
            sessions.remove(sessionOpt.get());
            return true;
        }
        return false; // Session cannot be canceled
    }

    public boolean uploadDocument(String document) {
        return documents.add(document);
    }

    public boolean deleteDocument(String document) {
        return documents.remove(document);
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

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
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

    public boolean registerParticipant(Participant participant) {
        if (!participants.contains(participant)) {
            participants.add(participant);
            return true;
        }
        return false; // Participant already registered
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

// School Management Class
class School {
    private Map<String, Course> courses;
    private Map<String, Sector> sectors;
    private Map<String, Trainer> trainers;

    public School() {
        this.courses = new HashMap<>();
        this.sectors = new HashMap<>();
        this.trainers = new HashMap<>();
    }

    public boolean addCourse(String id) {
        if (courses.containsKey(id)) {
            return false; // Course ID already exists
        }
        courses.put(id, new Course(id));
        return true;
    }

    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) {
            return false; // Course or sector not found
        }
        course.setSector(sector);
        return true;
    }

    public boolean manageSessionSchedule(String courseId, String date, boolean add) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false; // Course not found
        }
        return add ? course.addSession(date) : course.cancelSession(date);
    }

    public boolean assignTrainerToSession(String courseId, String date, Trainer trainer) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false; // Course not found
        }
        Optional<Session> sessionOpt = course.getSessions().stream().filter(s -> s.getDate().equals(date)).findFirst();
        if (sessionOpt.isPresent()) {
            sessionOpt.get().setTrainer(trainer);
            return true;
        }
        return false; // Session not found
    }

    public boolean registerParticipantForSession(String courseId, String date, Participant participant) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false; // Course not found
        }
        Optional<Session> sessionOpt = course.getSessions().stream().filter(s -> s.getDate().equals(date)).findFirst();
        if (sessionOpt.isPresent()) {
            return sessionOpt.get().registerParticipant(participant);
        }
        return false; // Session not found
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:19:30
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
