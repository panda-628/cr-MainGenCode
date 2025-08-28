import java.util.*;

class Course {
    private String id;
    private List<Session> sessions;
    private Sector sector;
    private List<String> documents;

public Course() {
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }
    public Course(String id) {
        this.id = id;
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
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

    public boolean addSession(Session session) {
        for (Session s : sessions) {
            if (s.getDate().equals(session.getDate())) {
                return false; // Duplicate session on the same day
            }
        }
        sessions.add(session);
        return true;
    }

    public boolean cancelSession(String date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date) && session.getParticipants().isEmpty()) {
                sessions.remove(session);
                return true; // Successfully canceled
            }
        }
        return false; // No session found to cancel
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

    public List<Course> getCourses() {
        return courses;
    }

    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    public boolean removeCourse(Course course) {
        return courses.remove(course);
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
            return true; // Successfully added
        }
        return false; // Duplicate participant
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

class School {
    private List<Course> courses;
    private List<Sector> sectors;
    private List<Trainer> trainers;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
        this.trainers = new ArrayList<>();
    }

    public boolean addCourse(String courseId) {
        Course course = new Course(courseId);
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false; // Course ID already exists
    }

    public boolean assignCourseToSector(Course course, Sector sector) {
        if (course.getSector() != null) {
            course.getSector().removeCourse(course); // Remove from current sector
        }
        course.setSector(sector);
        return sector.addCourse(course); // Add to new sector
    }

    public List<Session> manageSessionSchedule(Course course, String date, boolean adding) {
        if (adding) {
            Session session = new Session(date);
            if (course.addSession(session)) {
                return course.getSessions(); // Return updated sessions
            }
        } else {
            if (course.cancelSession(date)) {
                return course.getSessions(); // Return updated sessions
            }
        }
        return Collections.emptyList(); // No change made
    }

    public boolean assignTrainerToSession(Session session, Trainer trainer) {
        session.setTrainer(trainer);
        return true; // Success
    }

    public boolean registerParticipantForSession(Session session, Participant participant) {
        return session.addParticipant(participant); // Returns true on success
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:21:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
