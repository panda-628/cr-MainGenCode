import java.time.LocalDate;
import java.util.*;

class Document {
    private String name;

public Document() {
    }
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

class Session {
    private LocalDate date;
    private Course course;
    private Trainer trainer;
    private Set<Participant> participants;

public Session() {
        this.participants = new HashSet<>();
    }
    public Session(LocalDate date, Course course) {
        this.date = date;
        this.course = course;
        this.participants = new HashSet<>();
    }

    public LocalDate getDate() {
        return date;
    }

    public Course getCourse() {
        return course;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public Set<Participant> getParticipants() {
        return participants;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public boolean addParticipant(Participant participant) {
        return this.participants.add(participant);
    }

    public boolean removeParticipant(Participant participant) {
        return this.participants.remove(participant);
    }
}

class Course {
    private String id;
    private String name;
    private String description;
    private Set<Session> sessions;
    private Sector sector;
    private List<Document> documents;

public Course() {
        this.sessions = new TreeSet<>(Comparator.comparing(Session::getDate));
        this.documents = new ArrayList<>();
    }
    public Course(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sessions = new TreeSet<>(Comparator.comparing(Session::getDate));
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

    public Set<Session> getSessions() {
        return Collections.unmodifiableSet(sessions);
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

    public boolean addSession(Session session) {
        return this.sessions.add(session);
    }

    public boolean removeSession(Session session) {
        return this.sessions.remove(session);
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
    private Map<String, Document> documents;

    public School() {
        this.courses = new HashMap<>();
        this.participants = new HashMap<>();
        this.trainers = new HashMap<>();
        this.sectors = new HashMap<>();
        this.documents = new HashMap<>();
    }

    // Course management
    public boolean addCourse(Course course) {
        if (courses.containsKey(course.getId())) {
            return false;
        }
        courses.put(course.getId(), course);
        return true;
    }

    // Sector management
    public boolean addSector(Sector sector) {
        if (sectors.containsKey(sector.getId())) {
            return false;
        }
        sectors.put(sector.getId(), sector);
        return true;
    }

    // Participant management
    public boolean addParticipant(Participant participant) {
        if (participants.containsKey(participant.getId())) {
            return false;
        }
        participants.put(participant.getId(), participant);
        return true;
    }

    // Trainer management
    public boolean addTrainer(Trainer trainer) {
        if (trainers.containsKey(trainer.getId())) {
            return false;
        }
        trainers.put(trainer.getId(), trainer);
        return true;
    }

    // Document management
    public boolean addDocument(Document document) {
        if (documents.containsKey(document.getName())) {
            return false;
        }
        documents.put(document.getName(), document);
        return true;
    }

    // Assign course to sector
    public boolean assignCourseToSector(String courseId, String sectorId) {
        if (!courses.containsKey(courseId) || !sectors.containsKey(sectorId)) {
            return false;
        }

        Course course = courses.get(courseId);
        Sector newSector = sectors.get(sectorId);

        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        course.setSector(newSector);
        newSector.addCourse(course);
        return true;
    }

    // Session management
    public Set<Session> addSessionToCourse(String courseId, String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        if (!courses.containsKey(courseId)) {
            return new HashSet<>();
        }

        Course course = courses.get(courseId);
        if (course.getSessions().stream()
                .anyMatch(session -> session.getDate().equals(date))) {
            return course.getSessions();
        }

        Session session = new Session(date, course);
        course.addSession(session);
        return course.getSessions();
    }

    public boolean cancelSession(String courseId, String dateStr) {
        LocalDate date = LocalDate.parse(dateStr);
        if (!courses.containsKey(courseId)) {
            return false;
        }

        Course course = courses.get(courseId);
        Optional<Session> sessionToRemove = course.getSessions().stream()
                .filter(session -> session.getDate().equals(date))
                .findFirst();

        if (sessionToRemove.isPresent() && sessionToRemove.get().getParticipants().isEmpty()) {
            course.removeSession(sessionToRemove.get());
            return true;
        }
        return false;
    }

    // Trainer assignment
    public boolean assignTrainerToSession(String courseId, String dateStr, String trainerId) {
        LocalDate date = LocalDate.parse(dateStr);
        if (!courses.containsKey(courseId) || !trainers.containsKey(trainerId)) {
            return false;
        }

        Course course = courses.get(courseId);
        Optional<Session> session = course.getSessions().stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst();

        if (session.isPresent() && session.get().getDate().isAfter(LocalDate.now())) {
            session.get().setTrainer(trainers.get(trainerId));
            return true;
        }
        return false;
    }

    // Participant registration
    public boolean registerParticipantForSession(String courseId, String dateStr, String participantId) {
        LocalDate date = LocalDate.parse(dateStr);
        if (!courses.containsKey(courseId) || !participants.containsKey(participantId)) {
            return false;
        }

        Course course = courses.get(courseId);
        Optional<Session> session = course.getSessions().stream()
                .filter(s -> s.getDate().equals(date))
                .findFirst();

        if (session.isPresent()) {
            Participant participant = participants.get(participantId);
            if (session.get().getParticipants().contains(participant)) {
                return false;
            }
            return session.get().addParticipant(participant);
        }
        return false;
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:01:36
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
