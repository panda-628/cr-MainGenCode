/**
 * Represents a school that manages courses, sectors, and their related operations.
 */
 class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    /**
     * Adds a new course to the school if it doesn't already exist.
     * @param id The unique identifier for the course.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false;
            }
        }
        Course newCourse = new Course(id);
        courses.add(newCourse);
        return true;
    }

    /**
     * Assigns a course to a sector, removing it from its current sector if necessary.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign to.
     * @return true if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourse(courseId);
        Sector sector = findSector(sectorId);
        
        if (course == null || sector == null) {
            return false;
        }
        
        if (course.getSector() != null) {
            course.getSector().removeCourse(course);
        }
        sector.addCourse(course);
        course.setSector(sector);
        return true;
    }

    private Course findCourse(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSector(String sectorId) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(sectorId)) {
                return sector;
            }
        }
        return null;
    }

    // Getters and setters
    public List<Course> getCourses() { return courses; }
    public List<Sector> getSectors() { return sectors; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public void setSectors(List<Sector> sectors) { this.sectors = sectors; }
}

/**
 * Represents a course offered by the school, containing sessions and documents.
 */
class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }

    /**
     * Adds a new session to the course on the specified date.
     * @param date The date of the session in "yyyy-MM-dd" format.
     * @return The updated list of sessions for the course.
     */
    public List<Session> addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return sessions;
            }
        }
        Session newSession = new Session(date);
        sessions.add(newSession);
        return sessions;
    }

    /**
     * Cancels a session on the specified date if it has no participants.
     * @param date The date of the session to cancel.
     * @return true if the session was canceled successfully, false otherwise.
     */
    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                if (session.getParticipants().isEmpty()) {
                    sessions.remove(session);
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    // Getters and setters
    public String getId() { return id; }
    public List<Document> getDocuments() { return documents; }
    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
    public List<Session> getSessions() { return sessions; }
    // Additional methods for documents and sessions...
}

/**
 * Represents a session of a course, which can have participants and a trainer.
 */
class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
    }

    /**
     * Assigns a trainer to this session if the current date is before the session date.
     * @param trainer The trainer to assign.
     * @param currentDate The current date to check against.
     * @return true if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer trainer, Date currentDate) {
        if (currentDate.before(this.date)) {
            this.trainer = trainer;
            return true;
        }
        return false;
    }

    /**
     * Registers a participant for this session if they are not already registered.
     * @param participant The participant to register.
     * @param currentDate The current date to check against.
     * @return true if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant participant, Date currentDate) {
        if (currentDate.before(this.date)) {
            if (!registeredParticipants.contains(participant)) {
                registeredParticipants.add(participant);
                return true;
            }
        }
        return false;
    }

    // Getters and setters
    public Date getDate() { return date; }
    public List<Participant> getParticipants() { return registeredParticipants; }
    public Trainer getTrainer() { return trainer; }
    // Additional methods...
}

/**
 * Represents a sector to which courses can be assigned.
 */
class Sector {
    private String id;
    private List<Course> courses;

    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    // Getters and setters
    public String getId() { return id; }
    public List<Course> getCourses() { return courses; }
    // Additional methods...
}

/**
 * Represents a document associated with a course.
 */
class Document {
    private String name;

    public Document(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

/**
 * Abstract base class for persons, including participants and trainers.
 */
abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    public String getId() { return id; }
}

/**
 * Represents a participant who can enroll in sessions.
 */
class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

/**
 * Represents a trainer who can lead sessions, possibly as a contractor.
 */
class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    public boolean isContractor() { return isContractor; }
    public void setContractor(boolean contractor) { isContractor = contractor; }
}
/*=== COMPILE LOG ===
2025-06-28 15:46:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:5: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:6: 错误: 找不到符号
    private List<Sector> sectors;
            ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:70: 错误: 找不到符号
    public List<Course> getCourses() { return courses; }
           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:71: 错误: 找不到符号
    public List<Sector> getSectors() { return sectors; }
           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:72: 错误: 找不到符号
    public void setCourses(List<Course> courses) { this.courses = courses; }
                           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:73: 错误: 找不到符号
    public void setSectors(List<Sector> sectors) { this.sectors = sectors; }
                           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:189: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:206: 错误: 找不到符号
    public List<Course> getCourses() { return courses; }
           ^
  符号:   类 List
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:81: 错误: 找不到符号
    private List<Document> documents;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:83: 错误: 找不到符号
    private List<Session> sessions;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:96: 错误: 找不到符号
    public List<Session> addSession(Date date) {
                                    ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:96: 错误: 找不到符号
    public List<Session> addSession(Date date) {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:112: 错误: 找不到符号
    public boolean cancelSession(Date date) {
                                 ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:127: 错误: 找不到符号
    public List<Document> getDocuments() { return documents; }
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:130: 错误: 找不到符号
    public List<Session> getSessions() { return sessions; }
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:138: 错误: 找不到符号
    private Date date;
            ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:139: 错误: 找不到符号
    private List<Participant> registeredParticipants;
            ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:142: 错误: 找不到符号
    public Session(Date date) {
                   ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:153: 错误: 找不到符号
    public boolean assignTrainer(Trainer trainer, Date currentDate) {
                                                  ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:167: 错误: 找不到符号
    public boolean registerParticipant(Participant participant, Date currentDate) {
                                                                ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:178: 错误: 找不到符号
    public Date getDate() { return date; }
           ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:179: 错误: 找不到符号
    public List<Participant> getParticipants() { return registeredParticipants; }
           ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:9: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:10: 错误: 找不到符号
        this.sectors = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:87: 错误: 找不到符号
        this.documents = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:88: 错误: 找不到符号
        this.sessions = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:193: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample4\src\FJC.java:144: 错误: 找不到符号
        this.registeredParticipants = new ArrayList<>();
                                          ^
  符号:   类 ArrayList
  位置: 类 Session
28 个错误
=== END COMPILE LOG ===*/
