class School {
    private List<Course> courses = new ArrayList<>();
    private List<Sector> sectors = new ArrayList<>();

    /**
     * Adds a new course to the school if the course ID is unique.
     * @param id The unique ID of the course to add.
     * @return True if the course was added successfully, false otherwise.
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
     * Assigns a course to a sector, removing it from its current sector if any.
     * @param courseId The ID of the course to assign.
     * @param sectorId The ID of the sector to assign to.
     * @return True if the assignment was successful, false otherwise.
     */
    public boolean assignCourseToSector(String courseId, String sectorId) {
        Course course = findCourseById(courseId);
        Sector sector = findSectorById(sectorId);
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

    private Course findCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    private Sector findSectorById(String id) {
        for (Sector sector : sectors) {
            if (sector.getId().equals(id)) {
                return sector;
            }
        }
        return null;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public List<Sector> getSectors() {
        return new ArrayList<>(sectors);
    }
}

class Course {
    private String id;
    private List<Document> documents = new ArrayList<>();
    private Sector sector;
    private List<Session> sessions = new ArrayList<>();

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
        this.sector = sector;
    }

    public List<Session> getSessions() {
        return new ArrayList<>(sessions);
    }

    public List<Document> getDocuments() {
        return new ArrayList<>(documents);
    }

    /**
     * Adds a new session to the course if no session exists for that date.
     * @param date The date of the session to add.
     * @return The updated list of sessions.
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
     * Cancels a session if no participants are registered.
     * @param date The date of the session to cancel.
     * @return True if the session was canceled, false otherwise.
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

    public void addDocument(Document document) {
        documents.add(document);
    }

    public void removeDocument(Document document) {
        documents.remove(document);
    }
}

class Session {
    private Date date;
    private List<Participant> participants = new ArrayList<>();
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getParticipants() {
        return new ArrayList<>(participants);
    }

    public Trainer getTrainer() {
        return trainer;
    }

    /**
     * Assigns a trainer to this session if the session date is in the future.
     * @param trainer The trainer to assign.
     * @param today The current date.
     * @return True if the trainer was assigned successfully, false otherwise.
     */
    public boolean assignTrainer(Trainer trainer, Date today) {
        if (date.before(today)) {
            return false;
        }
        this.trainer = trainer;
        return true;
    }

    /**
     * Replaces the current trainer with a new trainer if the session date is in the future.
     * @param newTrainer The new trainer to assign.
     * @param today The current date.
     * @return True if the trainer was replaced successfully, false otherwise.
     */
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (date.before(today)) {
            return false;
        }
        this.trainer = newTrainer;
        return true;
    }

    /**
     * Registers a participant for this session if they are not already registered.
     * @param participant The participant to register.
     * @param today The current date.
     * @return True if the participant was registered successfully, false otherwise.
     */
    public boolean registerParticipant(Participant participant, Date today) {
        if (participants.contains(participant)) {
            return false;
        }
        participants.add(participant);
        return true;
    }
}

class Sector {
    private String id;
    private List<Course> courses = new ArrayList<>();

    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

class Document {
    private String name;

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

abstract class Person {
    private String id;

    public Person(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

class Participant extends Person {
    public Participant(String id) {
        super(id);
    }
}

class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id, boolean isContractor) {
        super(id);
        this.isContractor = isContractor;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean contractor) {
        isContractor = contractor;
    }
}
/*=== COMPILE LOG ===
2025-06-28 15:45:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:2: 错误: 找不到符号
    private List<Course> courses = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:3: 错误: 找不到符号
    private List<Sector> sectors = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:59: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:63: 错误: 找不到符号
    public List<Sector> getSectors() {
           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:207: 错误: 找不到符号
    private List<Course> courses = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:217: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:70: 错误: 找不到符号
    private List<Document> documents = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:72: 错误: 找不到符号
    private List<Session> sessions = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:90: 错误: 找不到符号
    public List<Session> getSessions() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:94: 错误: 找不到符号
    public List<Document> getDocuments() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:103: 错误: 找不到符号
    public List<Session> addSession(Date date) {
                                    ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:103: 错误: 找不到符号
    public List<Session> addSession(Date date) {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:119: 错误: 找不到符号
    public boolean cancelSession(Date date) {
                                 ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:142: 错误: 找不到符号
    private Date date;
            ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:143: 错误: 找不到符号
    private List<Participant> participants = new ArrayList<>();
            ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:146: 错误: 找不到符号
    public Session(Date date) {
                   ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:150: 错误: 找不到符号
    public Date getDate() {
           ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:154: 错误: 找不到符号
    public List<Participant> getParticipants() {
           ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:168: 错误: 找不到符号
    public boolean assignTrainer(Trainer trainer, Date today) {
                                                  ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:182: 错误: 找不到符号
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
                                                      ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:196: 错误: 找不到符号
    public boolean registerParticipant(Participant participant, Date today) {
                                                                ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:2: 错误: 找不到符号
    private List<Course> courses = new ArrayList<>();
                                       ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:3: 错误: 找不到符号
    private List<Sector> sectors = new ArrayList<>();
                                       ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:60: 错误: 找不到符号
        return new ArrayList<>(courses);
                   ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:64: 错误: 找不到符号
        return new ArrayList<>(sectors);
                   ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:70: 错误: 找不到符号
    private List<Document> documents = new ArrayList<>();
                                           ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:72: 错误: 找不到符号
    private List<Session> sessions = new ArrayList<>();
                                         ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:91: 错误: 找不到符号
        return new ArrayList<>(sessions);
                   ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:95: 错误: 找不到符号
        return new ArrayList<>(documents);
                   ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:207: 错误: 找不到符号
    private List<Course> courses = new ArrayList<>();
                                       ^
  符号:   类 ArrayList
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:218: 错误: 找不到符号
        return new ArrayList<>(courses);
                   ^
  符号:   类 ArrayList
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:143: 错误: 找不到符号
    private List<Participant> participants = new ArrayList<>();
                                                 ^
  符号:   类 ArrayList
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R123_School_sample10\src\FJC.java:155: 错误: 找不到符号
        return new ArrayList<>(participants);
                   ^
  符号:   类 ArrayList
  位置: 类 Session
33 个错误
=== END COMPILE LOG ===*/
