import java.util.*;

class Course {
    private String id;
    private Sector sector;
    private Map<String, Session> sessions = new HashMap<>();
    private List<String> documents = new ArrayList<>();

public Course() {
    }
    public Course(String id) {
        this.id = id;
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

    public boolean addSession(String date) {
        if (sessions.containsKey(date)) {
            return false; // Session already exists
        }
        Session session = new Session(date);
        sessions.put(date, session);
        return true;
    }

    public boolean cancelSession(String date) {
        Session session = sessions.get(date);
        if (session != null && session.getParticipants().isEmpty()) {
            sessions.remove(date);
            return true;
        }
        return false; // Cannot cancel session with participants
    }

    public List<String> getSessions() {
        return new ArrayList<>(sessions.keySet());
    }

    public boolean addDocument(String documentName) {
        return documents.add(documentName);
    }

    public boolean removeDocument(String documentName) {
        return documents.remove(documentName);
    }
}

class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

public Sector() {
    }
    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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
    private Map<String, Session> sessions = new HashMap<>();

public Trainer() {
    }
    public Trainer(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public boolean assignSession(String date, Course course) {
        Session session = course.getSessions().get(date);
        if (session != null) {
            session.setTrainer(this);
            sessions.put(date, session);
            return true;
        }
        return false;
    }

    public boolean replaceSessionTrainer(String date, Course course) {
        return assignSession(date, course);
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

    public boolean registerForSession(String date, Course course) {
        Session session = course.getSessions().get(date);
        if (session != null) {
            return session.addParticipant(this);
        }
        return false; // Session does not exist
    }
}

class Session {
    private String date;
    private Trainer trainer;
    private Set<Participant> participants = new HashSet<>();

public Session() {
    }
    public Session(String date) {
        this.date = date;
    }

    public String getDate() {
        return date;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public boolean addParticipant(Participant participant) {
        return participants.add(participant);
    }

    public Set<Participant> getParticipants() {
        return participants;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:06:30
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R123_School_sample3\src\FJC.java:98: 错误: 不兼容的类型: String无法转换为int
        Session session = course.getSessions().get(date);
                                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R123_School_sample3\src\FJC.java:124: 错误: 不兼容的类型: String无法转换为int
        Session session = course.getSessions().get(date);
                                                   ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
2 个错误
=== END COMPILE LOG ===*/
