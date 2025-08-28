import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Document {
    private String name;
    private String content;

public Document() {
        this.content = "";
    }
    public Document(String name) {
        this.name = name;
        this.content = "";
    }

    public String getName() {
        return name;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }
}

class Session {
    private String date;
    private Course course;
    private Trainer trainer;
    private List<Participant> participants;

public Session() {
        this.trainer = null;
        this.participants = new ArrayList<>();
    }
    public Session(String date, Course course) {
        this.date = date;
        this.course = course;
        this.trainer = null;
        this.participants = new ArrayList<>();
    }

    public String getDate() {
        return date;
    }

    public Course getCourse() {
        return course;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public boolean addParticipant(Participant participant) {
        if (!participants.contains(participant)) {
            return participants.add(participant);
        }
        return false;
    }

    public boolean removeParticipant(Participant participant) {
        return participants.remove(participant);
    }
}

class Course {
    private String id;
    private String name;
    private String description;
    private List<Session> sessions;
    private Sector sector;
    private List<Document> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.sector = null;
        this.documents = new ArrayList<>();
    }
    public Course(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sessions = new ArrayList<>();
        this.sector = null;
        this.documents = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public Sector getSector() {
        return sector;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public void addSession(Session session) {
        this.sessions.add(session);
    }

    public void removeSession(Session session) {
        this.sessions.remove(session);
    }

    public void addDocument(Document document) {
        this.documents.add(document);
    }

    public void removeDocument(Document document) {
        this.documents.remove(document);
    }
}

 class School {
    private Map<String, Course> courses;
    private Map<String, Participant> participants;
    private Map<String, Trainer> trainers;
    private Map<String, Sector> sectors;

    public School() {
        this.courses = new HashMap<>();
        this.participants = new HashMap<>();
        this.trainers = new HashMap<>();
        this.sectors = new HashMap<>();
    }

    // Course Management
    public boolean addCourse(String id, String name, String description) {
        if (courses.containsKey(id)) {
            return false;
        }
        Course course = new Course(id, name, description);
        courses.put(id, course);
        return true;
    }

    // Sector Management
    public boolean addSector(String id, String name) {
        if (sectors.containsKey(id)) {
            return false;
        }
        sectors.put(id, new Sector(id, name));
        return true;
    }

    // Trainer Management
    public boolean addTrainer(String id, String name) {
        if (trainers.containsKey(id)) {
            return false;
        }
        trainers.put(id, new Trainer(id, name));
        return true;
    }

    // Participant Management
    public boolean addParticipant(String id, String name) {
        if (participants.containsKey(id)) {
            return false;
        }
        participants.put(id, new Participant(id, name));
        return true;
    }

    // Assign Course to Sector
    public boolean assignCourseToSector(String courseId, String sectorId) {
        if (!courses.containsKey(courseId) || !sectors.containsKey(sectorId)) {
            return false;
        }

        Course course = courses.get(courseId);
        Sector newSector = sectors.get(sectorId);

        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }

        Sector oldSector = course.getSector();
        course.setSector(newSector);
        newSector.addCourse(course);

        return true;
    }

    // Session Management
    public List<String> addSession(String courseId, String date) {
        if (!courses.containsKey(courseId)) {
            return new ArrayList<>();
        }

        Course course = courses.get(courseId);
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                return course.getSessions().stream()
                        .map(Session::getDate)
                        .toList();
            }
        }

        Session newSession = new Session(date, course);
        course.addSession(newSession);
        return course.getSessions().stream()
                .map(Session::getDate)
                .toList();
    }

    public boolean cancelSession(String courseId, String date) {
        if (!courses.containsKey(courseId)) {
            return false;
        }

        Course course = courses.get(courseId);
        return course.getSessions().removeIf(session -> {
            if (session.getDate().equals(date)) {
                return session.getParticipants().isEmpty();
            }
            return false;
        });
    }

    // Trainer Assignment
    public boolean assignTrainer(String sessionId, String trainerId) {
        // Assuming sessionId is in format "courseId-date"
        String[] parts = sessionId.split("-");
        if (parts.length != 2) {
            return false;
        }

        String courseId = parts[0];
        String date = parts[1];

        if (!courses.containsKey(courseId)) {
            return false;
        }

        Course course = courses.get(courseId);
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                LocalDate sessionDate = LocalDate.parse(date);
                if (sessionDate.isBefore(LocalDate.now())) {
                    return false;
                }
                if (!trainers.containsKey(trainerId)) {
                    return false;
                }
                session.setTrainer(trainers.get(trainerId));
                return true;
            }
        }
        return false;
    }

    // Participant Registration
    public boolean registerParticipant(String courseId, String date, String participantId) {
        if (!courses.containsKey(courseId) || !participants.containsKey(participantId)) {
            return false;
        }

        Course course = courses.get(courseId);
        for (Session session : course.getSessions()) {
            if (session.getDate().equals(date)) {
                Participant participant = participants.get(participantId);
                return session.addParticipant(participant);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        School school = new School();
        school.addCourse("C1", "Math", "Basic Math");
        school.addSector("S1", "Science");
        school.assignCourseToSector("C1", "S1");
    }
}
/*=== COMPILE LOG ===
2025-06-29 19:54:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
