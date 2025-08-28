import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Course {
    private String id;
    private String name;
    private List<Session> sessions = new ArrayList<>();
    private Sector sector;

    public Course() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }
}

class Session {
    private LocalDate date;
    private List<Participant> participants = new ArrayList<>();
    private Trainer trainer;

    public Session() {}

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<Participant> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }
}

class Sector {
    private String id;
    private String name;
    private List<Course> courses = new ArrayList<>();

    public Sector() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

class Trainer {
    private String id;
    private String name;
    private List<Session> sessions = new ArrayList<>();

    public Trainer() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }
}

class Participant {
    private String id;
    private String name;
    private List<Session> registeredSessions = new ArrayList<>();

    public Participant() {}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Session> getRegisteredSessions() {
        return registeredSessions;
    }

    public void setRegisteredSessions(List<Session> registeredSessions) {
        this.registeredSessions = registeredSessions;
    }
}

 class School {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Sector> sectors = new HashMap<>();
    private Map<String, Trainer> trainers = new HashMap<>();
    private Map<String, Participant> participants = new HashMap<>();

    /**
     * Adds a new course to the school.
     * @param courseId A case-sensitive unique ID for the course.
     * @param courseName The name of the course.
     * @return true if the course was added successfully, false if the course ID already exists.
     * @throws IllegalArgumentException if courseId or courseName is null or empty.
     */
public School() {
    }
    public boolean addCourse(String courseId, String courseName) {
        if (courseId == null || courseId.isEmpty() || courseName == null || courseName.isEmpty()) {
            throw new IllegalArgumentException("Invalid course ID or name");
        }
        if (courses.containsKey(courseId)) {
            return false;
        }
        Course course = new Course();
        course.setId(courseId);
        course.setName(courseName);
        courses.put(courseId, course);
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from the current sector if necessary.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the target sector.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }

        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.getCourses().remove(course);
        }

        Sector targetSector = sectors.get(sectorId);
        if (targetSector == null) {
            return false;
        }

        targetSector.getCourses().add(course);
        course.setSector(targetSector);

        return true;
    }

    /**
     * Adds a new session to a course if no session exists for that date.
     * @param courseId The ID of the course.
     * @param dateStr The date in "yyyy-MM-dd" format.
     * @return The updated list of sessions for the course.
     */
    public List<Session> addSession(String courseId, String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            Course course = courses.get(courseId);
            if (course == null) {
                return new ArrayList<>();
            }

            for (Session session : course.getSessions()) {
                if (session.getDate() != null && session.getDate().equals(date)) {
                    return new ArrayList<>(course.getSessions());
                }
            }

            Session session = new Session();
            session.setDate(date);
            course.getSessions().add(session);
            return course.getSessions();
        } catch (DateTimeParseException e) {
            return new ArrayList<>();
        }
    }

    /**
     * Cancels a session if it has no registered participants.
     * @param courseId The ID of the course.
     * @param dateStr The date in "yyyy-MM-dd" format.
     * @return true if the session was canceled, false otherwise.
     */
    public boolean cancelSession(String courseId, String dateStr) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            Course course = courses.get(courseId);
            if (course == null) {
                return false;
            }

            Session sessionToRemove = null;
            for (Session session : course.getSessions()) {
                if (session.getDate().equals(date)) {
                    sessionToRemove = session;
                    break;
                }
            }

            if (sessionToRemove == null) {
                return false;
            }

            if (!sessionToRemove.getParticipants().isEmpty()) {
                return false;
            }

            course.getSessions().remove(sessionToRemove);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Assigns a trainer to a session.
     * @param courseId The ID of the course.
     * @param dateStr The date in "yyyy-MM-dd" format.
     * @param trainerId The ID of the trainer.
     * @return true if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(String courseId, String dateStr, String trainerId) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            Course course = courses.get(courseId);
            if (course == null) {
                return false;
            }

            Session session = null;
            for (Session s : course.getSessions()) {
                if (s.getDate().equals(date)) {
                    session = s;
                    break;
                }
            }

            if (session == null) {
                return false;
            }

            Trainer trainer = trainers.get(trainerId);
            if (trainer == null) {
                return false;
            }

            session.setTrainer(trainer);
            trainer.getSessions().add(session);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Registers a participant for a session.
     * @param courseId The ID of the course.
     * @param dateStr The date in "yyyy-MM-dd" format.
     * @param participantId The ID of the participant.
     * @return true if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(String courseId, String dateStr, String participantId) {
        try {
            LocalDate date = LocalDate.parse(dateStr);
            Course course = courses.get(courseId);
            if (course == null) {
                return false;
            }

            Session session = null;
            for (Session s : course.getSessions()) {
                if (s.getDate().equals(date)) {
                    session = s;
                    break;
                }
            }

            if (session == null) {
                return false;
            }

            Participant participant = participants.get(participantId);
            if (participant == null) {
                return false;
            }

            if (session.getParticipants().contains(participant)) {
                return false;
            }

            session.getParticipants().add(participant);
            participant.getRegisteredSessions().add(session);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:04:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
