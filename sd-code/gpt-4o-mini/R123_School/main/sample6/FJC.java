import java.util.*;

class Course {
    private String id;
    private String name;
    private List<Session> sessions;
    private Sector sector;
    private Set<String> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new HashSet<>();
    }
    public Course(String id, String name) {
        this.id = id;
        this.name = name;
        this.sessions = new ArrayList<>();
        this.documents = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public boolean addSession(String date) {
        if (sessions.stream().anyMatch(session -> session.getDate().equals(date))) {
            return false;
        }
        sessions.add(new Session(date));
        return true;
    }

    public boolean cancelSession(String date) {
        Optional<Session> sessionToCancel = sessions.stream()
                .filter(session -> session.getDate().equals(date) && session.getParticipants().isEmpty())
                .findFirst();
        if (sessionToCancel.isPresent()) {
            sessions.remove(sessionToCancel.get());
            return true;
        }
        return false;
    }

    public boolean assignToSector(Sector newSector) {
        if (this.sector != null) {
            this.sector.removeCourse(this);
        }
        this.sector = newSector;
        newSector.addCourse(this);
        return true;
    }

    public boolean addDocument(String document) {
        return documents.add(document);
    }

    public boolean removeDocument(String document) {
        return documents.remove(document);
    }
}

class Session {
    private String date;
    private Trainer trainer;
    private Set<Participant> participants;

public Session() {
        this.participants = new HashSet<>();
    }
    public Session(String date) {
        this.date = date;
        this.participants = new HashSet<>();
    }

    public String getDate() {
        return date;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public Set<Participant> getParticipants() {
        return participants;
    }

    public boolean assignTrainer(Trainer trainer) {
        this.trainer = trainer;
        return true;
    }

    public boolean registerParticipant(Participant participant) {
        return participants.add(participant);
    }
}

class Trainer {
    private String id;
    private String name;

public Trainer() {
    }
    public Trainer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class Participant {
    private String id;
    private String name;

public Participant() {
    }
    public Participant(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class Sector {
    private String id;
    private String name;
    private List<Course> courses;

public Sector() {
        this.courses = new ArrayList<>();
    }
    public Sector(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setSector(this);
            return true;
        }
        return false;
    }

    public boolean removeCourse(Course course) {
        if (courses.remove(course)) {
            course.setSector(null);
            return true;
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:26:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
