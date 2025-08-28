import java.time.LocalDate;
import java.util.*;

 class SchoolSystem {
    private final Map<String, Course> courses = new HashMap<>();
    private final Map<String, Sector> sectors = new HashMap<>();
    private final Map<String, Trainer> trainers = new HashMap<>();
    private final Map<String, Participant> participants = new HashMap<>();

    // Course management
    /**
     * Add a new course to the system.
     * @param courseId Unique case-sensitive course identifier
     * @return true if course was added successfully, false if ID already exists
     */
public SchoolSystem() {
    }
    public boolean addCourse(String courseId) {
        if (courses.containsKey(courseId)) {
            return false;
        }
        courses.put(courseId, new Course(courseId));
        return true;
    }

    // Sector assignment
    /**
     * Assign a course to a sector, handling single-sector constraint.
     * @param courseId ID of the course to assign
     * @param sectorId ID of the target sector
     * @return true if assignment succeeded, false for invalid IDs
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = courses.get(courseId);
        Sector sector = sectors.get(sectorId);
        if (course == null || sector == null) {
            return false;
        }

        // Remove from current sector if assigned
        Sector currentSector = course.getSector();
        if (currentSector != null) {
            currentSector.removeCourse(course);
        }

        // Add to new sector
        course.setSector(sector);
        sector.addCourse(course);
        return true;
    }

    // Session management
    /**
     * Add a session to a course with date enforcement.
     * @param courseId ID of the target course
     * @param dateStr Session date in "yyyy-MM-dd" format
     * @return Updated list of sessions if added, null for invalid course or duplicate session
     */
    public List<Session> addSessionToCourse(String courseId, String dateStr) {
        Course course = courses.get(courseId);
        if (course == null) {
            return null;
        }
        LocalDate date = LocalDate.parse(dateStr);
        
        if (course.hasSessionOnDate(date)) {
            return course.getSessions();
        }
        
        Session session = new Session(date, course);
        course.addSession(session);
        return course.getSessions();
    }

    /**
     * Cancel a session only if no participants enrolled.
     * @param courseId ID of the course containing session
     * @param dateStr Session date in "yyyy-MM-dd" format
     * @return true if cancellation succeeded, false otherwise
     */
    public boolean cancelSession(String courseId, String dateStr) {
        Course course = courses.get(courseId);
        if (course == null) {
            return false;
        }
        LocalDate date = LocalDate.parse(dateStr);
        Session session = course.getSession(date);
        
        if (session == null || !session.getParticipants().isEmpty()) {
            return false;
        }
        
        // Handle trainer assignment if exists
        if (session.getTrainer() != null) {
            session.getTrainer().removeSession(session);
        }
        course.removeSession(date);
        return true;
    }

    // Trainer assignment
    /**
     * Assign/replace trainer for a future session.
     * @param courseId ID of course containing session
     * @param dateStr Session date in "yyyy-MM-dd" format
     * @param trainerId ID of trainer to assign
     * @return true if assignment succeeded, false for invalid IDs or past date
     */
    public boolean assignTrainerToSession(String courseId, String dateStr, String trainerId) {
        Course course = courses.get(courseId);
        Trainer trainer = trainers.get(trainerId);
        if (course == null || trainer == null) {
            return false;
        }
        LocalDate date = LocalDate.parse(dateStr);
        Session session = course.getSession(date);
        
        if (session == null || !date.isAfter(LocalDate.now())) {
            return false;
        }
        
        session.setTrainer(trainer);
        return true;
    }

    // Participant registration
    /**
     * Register participant for a session with duplicate prevention.
     * @param courseId ID of target course
     * @param dateStr Session date in "yyyy-MM-dd" format
     * @param participantId ID of participant to register
     * @return true if registration succeeded, false for invalid IDs or duplicate enrollment
     */
    public boolean registerParticipantForSession(String courseId, String dateStr, String participantId) {
        Course course = courses.get(courseId);
        Participant participant = participants.get(participantId);
        if (course == null || participant == null) {
            return false;
        }
        LocalDate date = LocalDate.parse(dateStr);
        Session session = course.getSession(date);
        
        if (session == null || session.hasParticipant(participant)) {
            return false;
        }
        
        session.addParticipant(participant);
        return true;
    }

    // Document management
    public boolean uploadDocumentToCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        return course != null && course.addDocument(documentName);
    }

    public boolean deleteDocumentFromCourse(String courseId, String documentName) {
        Course course = courses.get(courseId);
        return course != null && course.removeDocument(documentName);
    }

    // Entity classes with proper encapsulation
    public static class Course {
        private final String id;
        private final Map<LocalDate, Session> sessionsByDate = new HashMap<>();
        private Sector sector;
        private final Set<String> documents = new HashSet<>();

        public Course(String id) {
            this.id = id;
        }

        public String getId() { return id; }
        public Sector getSector() { return sector; }
        public void setSector(Sector sector) { this.sector = sector; }
        
        public List<Session> getSessions() {
            List<Session> sessions = new ArrayList<>(sessionsByDate.values());
            Collections.sort(sessions, Comparator.comparing(Session::getDate));
            return sessions;
        }

        public boolean hasSessionOnDate(LocalDate date) {
            return sessionsByDate.containsKey(date);
        }

        public Session getSession(LocalDate date) {
            return sessionsByDate.get(date);
        }

        public void addSession(Session session) {
            sessionsByDate.put(session.getDate(), session);
        }

        public void removeSession(LocalDate date) {
            sessionsByDate.remove(date);
        }

        public Set<String> getDocuments() { return Collections.unmodifiableSet(documents); }
        public boolean addDocument(String name) { return documents.add(name); }
        public boolean removeDocument(String name) { return documents.remove(name); }
    }

    public static class Session {
        private final LocalDate date;
        private final Course course;
        private Trainer trainer;
        private final Set<Participant> participants = new HashSet<>();

        public Session(LocalDate date, Course course) {
            this.date = date;
            this.course = course;
        }

        public LocalDate getDate() { return date; }
        public Course getCourse() { return course; }
        public Trainer getTrainer() { return trainer; }
        public Set<Participant> getParticipants() { return Collections.unmodifiableSet(participants); }
        
        public boolean hasParticipant(Participant p) {
            return participants.contains(p);
        }

        public void setTrainer(Trainer newTrainer) {
            // Clear previous trainer relationship
            if (this.trainer != null) {
                this.trainer.removeSession(this);
            }
            
            // Establish new relationship
            this.trainer = newTrainer;
            if (newTrainer != null) {
                newTrainer.addSession(this);
            }
        }

        public void addParticipant(Participant participant) {
            participants.add(participant);
            participant.addSession(this);
        }
    }

    public static class Sector {
        private final String id;
        private final Set<Course> courses = new HashSet<>();

        public Sector(String id) {
            this.id = id;
        }

        public String getId() { return id; }
        public Set<Course> getCourses() { return Collections.unmodifiableSet(courses); }
        public void addCourse(Course course) { courses.add(course); }
        public boolean removeCourse(Course course) { return courses.remove(course); }
    }

    public static class Trainer {
        private final String id;
        private final Set<Session> sessions = new HashSet<>();

        public Trainer(String id) {
            this.id = id;
        }

        public String getId() { return id; }
        public Set<Session> getSessions() { return Collections.unmodifiableSet(sessions); }
        public void addSession(Session session) { sessions.add(session); }
        public boolean removeSession(Session session) { return sessions.remove(session); }
    }

    public static class Participant {
        private final String id;
        private final Set<Session> sessions = new HashSet<>();

        public Participant(String id) {
            this.id = id;
        }

        public String getId() { return id; }
        public Set<Session> getSessions() { return Collections.unmodifiableSet(sessions); }
        public void addSession(Session session) { sessions.add(session); }
    }
} getSessions() { return Collections.unmodifiableSet(sessions); }
        public void addSession(Session session) { sessions.add(session); }
    }
}
/*=== COMPILE LOG ===
2025-06-30 22:26:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
