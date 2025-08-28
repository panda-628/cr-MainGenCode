import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

 class Course {
    private String id;
    private String name;
    private String description;
    private List<Sector> assignedSectors;
    private List<Document> documents;

public Course() {
        this.assignedSectors = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.assignedSectors = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    public void addCourse(String courseId) {
        if (courseWithId(courseId) != null) {
            return false;
        }
        return true;
    }

    public List<Sector> getAssignedSectors() {
        return new ArrayList<>(assignedSectors);
    }

    public void addSector(Sector sector) {
        if (getAssignedSectors().contains(sector)) {
            List<Sector> currentSectors = new ArrayList<>(getAssignedSectors());
            currentSectors.remove(sector);
            currentSectors.add(sector);
            getAssignedSectors().clear();
            getAssignedSectors().addAll(currentSectors);
            return true;
        }
        getAssignedSectors().add(sector);
        return true;
    }

    public void removeSector(Sector sector) {
        List<Sector> sectors = new ArrayList<>(getAssignedSectors());
        sectors.remove(sector);
        if (sectors.isEmpty()) {
            getAssignedSectors().clear();
        } else {
            getAssignedSectors().clear();
            getAssignedSectors().addAll(sectors);
        }
        return true;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(assignedSectors.stream().map(Course::class).collect(Collectors.toList()));
    }

    public void addSession(String date) {
        List<Course> courseSessions = getCourseSessions();
        for (Course course : courseSessions) {
            if (course.getSessions().contains(sessionForDate(course, date))) {
                return false;
            }
        }
        return true;
    }

    public void replaceTrainer(String sessionId, Trainer trainer) {
        if (!getSession(sessionId).getTrainers().contains(trainer)) {
            return false;
        }
        getSession(sessionId).getTrainers().clear();
        getSession(sessionId).getTrainers().add(trainer);
        return true;
    }

    public void addParticipant(Participant participant) {
        if (getSession(sessionId).getParticipants().contains(participant)) {
            return false;
        }
        getSession(sessionId).getParticipants().add(participant);
        return true;
    }

    private static Course courseWithId(String id) {
        return courses == null ? null : courses.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    private static List<Course> getCourseSessions() {
        return courses == null ? new ArrayList<>() : courses;
    }

    private static Session sessionForDate(Course course, String date) {
        return course.getSessions().stream().filter(s -> s.getDate().equals(date)).findFirst();
    }

    public static void setId(Course course, String id) {
        course.id = id;
    }

    public static void setName(Course course, String name) {
        course.name = name;
    }

    public static void setDescription(Course course, String description) {
        course.description = description;
    }

    public static void setAssignedSectors(List<Sector> sectors) {
        assignedSectors = sectors;
    }

    public static void setDocuments(List<Document> documents) {
        documents = documents;
    }
}

 class Session {
    private String courseId;
    private String date;
    private List<Trainer> trainers;
    private List<Participant> participants;
    private Sector assignedSector;

public Session() {
        this.trainers = new ArrayList<>();
        this.participants = new ArrayList<>();
        this.assignedSector = null;
    }
    public Session(String courseId, String date) {
        this.courseId = courseId;
        this.date = date;
        this.trainers = new ArrayList<>();
        this.participants = new ArrayList<>();
        this.assignedSector = null;
    }

    public boolean addSession(String date) {
        Session session = new Session(course.getId(), date);
        List<Course> courseSessions = getCourseSessions();
        for (Course course : courseSessions) {
            if (course.getSessions().contains(sessionForDate(course, date))) {
                return false;
            }
        }
        addTrainers(session);
        addParticipants(session);
        if (assignedSector != null) {
            removeSessionFromSector(assignedSector, session);
        }
        addSessionToSector(session, null);
        return true;
    }

    public boolean replaceTrainer(String sessionId, Trainer trainer) {
        if (!sessionExists(sessionId)) {
            return false;
        }
        if (!getTrainers(sessionId).contains(trainer)) {
            return false;
        }
        getTrainers(sessionId).clear();
        getTrainers(sessionId).add(trainer);
        return true;
    }

    public boolean addParticipant(Participant participant) {
        if (sessionExists(sessionId) && getParticipants(sessionId).contains(participant)) {
            return false;
        }
        getParticipants(sessionId).add(participant);
        return true;
    }

    public void removeSessionFromSector(Sector sector, Session session) {
        ListSESSIONS.remove(session);
        sector.getSessions().clear();
        for (SESSIONS sectorSessions : sector.getSessions()) {
            if (sessionForDate(sectorSessions.getcourseId(), session.getDate()).equals(session)) {
                sector.getSessions().add(session);
                break;
            }
        }
    }

    public void addSessionToSector(Session session, Sector sector) {
        ListSESSIONS.add(session);
        sector.getSessions().add(session);
        for (SESSIONS courseSessions : session.getSessions()) {
            if (courseSessions.getAssignedSector() == null) {
                courseSessions.getAssignedSector().getSessions().clear();
                courseSessions.getAssignedSector().getSessions().add(session);
            }
        }
    }

    public static void setCourseId(Session session, String courseId) {
        session.courseId = courseId;
    }

    public static void setDate(Session session, String date) {
        session.date = date;
    }

    public static void setTrainers(List<Trainer> trainers) {
        trainers = trainers;
    }

    public static void setParticipants(List<Participant> participants) {
        participants = participants;
    }

    public static void setAssignedSector(Sector sector) {
        assignedSector = sector;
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

    public void addCourse(Course course) {
        if (sectorWithId(course.getId()) != null) {
            return false;
        }
        sectorWithId(course.getId()).remove();
        addToSector(course);
        return true;
    }

    public boolean removeCourse(Course course) {
        if (!sectorWithId(course.getId()).getCourses().contains(course)) {
            return false;
        }
        List<Course> coursesToRemove = new ArrayList<>();
        coursesToRemove.add(course);
        sectorWithId(course.getId()).getCourses().remove(course);
        sectorWithId(course.getId()).getCourses().clear();
        for (SESSIONS courseSessions : sectorWithId(course.getId()).getSessions()) {
            ListSESSIONS courseSessionList = courseSessions.getAssignedSector().getSessions();
            courseSessionList.remove(course);
            if (courseSessionList.isEmpty()) {
                sectorWithId(course.getId()).getSessions().clear();
            }
        }
        return true;
    }

    public void removeSector(Sector sector) {
        List<Courses> coursesToRemove = new ArrayList<>(getCourses());
        getCourses().clear();
        for (Course course : coursesToRemove) {
            removeCourse(course);
        }
        return true;
    }

    public List<Courses> getCourses() {
        return courses;
    }

    public static void setId(Sector sector, String id) {
        sector.id = id;
    }

    public static void setCourses(List<Course> courses) {
        courses = courses;
    }
}

 class Document {
    private String id;
    private String name;
    private String description;

public Document() {
    }
    public Document(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public static void setId(Document document, String id) {
        document.id = id;
    }

    public static void setName(Document document, String name) {
        document.name = name;
    }

    public static void setDescription(Document document, String description) {
        document.description = description;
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

    public static void setId(Trainer trainer, String id) {
        trainer.id = id;
    }

    public static void setName(Trainer trainer, String name) {
        trainer.name = name;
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

    public static void setId(Participant participant, String id) {
        participant.id = id;
    }

    public static void setName(Participant participant, String name) {
        participant.name = name;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample7\src\FJC.java:57: 错误: 需要<标识符>
        return new ArrayList<>(assignedSectors.stream().map(Course::class).collect(Collectors.toList()));
                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample7\src\FJC.java:57: 错误: 需要<标识符>
        return new ArrayList<>(assignedSectors.stream().map(Course::class).collect(Collectors.toList()));
                                                                         ^
2 个错误
=== END COMPILE LOG ===*/
