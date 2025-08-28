// School class manages the list of courses and sectors
 class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    /**
     * Returns the list of courses in the school.
     * @return A list of courses.
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Returns the list of sectors in the school.
     * @return A list of sectors.
     */
    public List<Sector> getSectors() {
        return sectors;
    }

    /**
     * Adds a new course to the school.
     * @param courseId The unique id of the course.
     * @return true if added successfully, false otherwise.
     */
    public boolean addCourse(String courseId) {
        courses.add(new Course(courseId));
        return true;
    }

    /**
     * Assigns a course to a sector.
     * @param courseId The unique id of the course.
     * @param sectorId The id of the sector.
     * @return A list of courses that were previously in other sectors.
     */
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        List<Course> movedCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.getId().equals(courseId) && course.getSector() != null && course.getSector().getId().equals(sectorId)) {
                movedCourses.add(course);
                course.setSector(null);
            } else if (!course.getSector().equals(null)) {
                movedCourses.add(course);
                course.setSector(new Sector());
            }
        }
        return movedCourses;
    }
}

// Course class manages the details of a course
 class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id, Sector sector) {
        this.id = id;
        this.sector = sector;
        this.sessions = new ArrayList<>();
        this.documents = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void addDocument(Document document) {
        if (!document.getName().isEmpty()) {
            documents.add(document);
        }
    }

    public void removeDocument(Document document) {
        if (document.getName().equals(document.getName())) {
            documents.remove(document);
        }
    }

    public List<Sector> getSectors() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public void addSession(Date date) {
        if (getSessions().size() == 0 || date.getTime() > getSessions().get(getSessions().size() - 1).getTime()) {
            sessions.add(new Session());
            sessions.get(sessions.size() - 1).setDate(date);
        }
    }

    public boolean addSessionToDate(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return false;
            }
        }
        session.addSession(date);
        return true;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public boolean cancelSession(Date date) {
        List<Session> sessionsToDelete = new ArrayList<>();
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                sessionsToDelete.add(session);
            }
        }
        if (sessionsToDelete.isEmpty()) {
            return false;
        }
        for (Session session : sessionsToDelete) {
            session.removeFromCourses();
            sessions.remove(session);
        }
        return true;
    }
}

// Session class manages session details and related participants and trainer
 class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        registeredParticipants = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<Participant> getRegisteredParticipants() {
        return registeredParticipants;
    }

    public void setRegisteredParticipants(List<Participant> participants) {
        this.registeredParticipants = participants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public boolean addDocument(Document document) {
        if (!document.getName().isEmpty()) {
            addDocument(document);
        }
    }

    public void removeDocument(Document document) {
        if (document.getName().equals(document.getName())) {
            removeDocument(document);
        }
    }

    public boolean addTrainer(Trainer trainer, Date today) {
        if (getTrainer() == null) {
            trainer.setContractor(false);
            return true;
        }
        return false;
    }

    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (getTrainer() == null) {
            setTrainer(newTrainer);
            return true;
        }
        return false;
    }

    public boolean registerParticipant(Participant participant, Date today) {
        if (participant.getId().equals(participant.getId())) {
            registeredParticipants.add(participant);
        }
        return true;
    }
}

// Sector class represents a sector with an id
 class Sector {
    private String id;

    public Sector(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

// Document class manages the document details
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

// Participant class represents a participant with an id
 class Participant extends Person {
    private String id;
    private boolean isContractor;

    public Participant(String id) {
        super(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        super(id);
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setIsContractor(boolean isContractor) {
        this.isContractor = isContractor;
    }
}

// Trainer class represents a trainer with an id and contractor status
 class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        super(id);
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setIsContractor(boolean isContractor) {
        this.isContractor = isContractor;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:3: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:4: 错误: 找不到符号
    private List<Sector> sectors;
            ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:15: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:23: 错误: 找不到符号
    public List<Sector> getSectors() {
           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:43: 错误: 找不到符号
    public List<Course> assignCourseToSector(String courseId, String sectorId) {
           ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:61: 错误: 找不到符号
    private List<Document> documents;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:63: 错误: 找不到符号
    private List<Session> sessions;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:80: 错误: 找不到符号
    public List<Document> getDocuments() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:96: 错误: 找不到符号
    public List<Sector> getSectors() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:104: 错误: 找不到符号
    public void addSession(Date date) {
                           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:111: 错误: 找不到符号
    public boolean addSessionToDate(Date date) {
                                    ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:121: 错误: 找不到符号
    public List<Session> getSessions() {
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:125: 错误: 找不到符号
    public boolean cancelSession(Date date) {
                                 ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:145: 错误: 找不到符号
    private Date date;
            ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:146: 错误: 找不到符号
    private List<Participant> registeredParticipants;
            ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:249: 错误: 找不到符号
 class Participant extends Person {
                           ^
  符号: 类 Person
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:275: 错误: 找不到符号
 class Trainer extends Person {
                       ^
  符号: 类 Person
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:149: 错误: 找不到符号
    public Session(Date date) {
                   ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:154: 错误: 找不到符号
    public Date getDate() {
           ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:158: 错误: 找不到符号
    public void setDate(Date date) {
                        ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:162: 错误: 找不到符号
    public List<Participant> getRegisteredParticipants() {
           ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:166: 错误: 找不到符号
    public void setRegisteredParticipants(List<Participant> participants) {
                                          ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:190: 错误: 找不到符号
    public boolean addTrainer(Trainer trainer, Date today) {
                                               ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:198: 错误: 找不到符号
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
                                                      ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:206: 错误: 找不到符号
    public boolean registerParticipant(Participant participant, Date today) {
                                                                ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:7: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:8: 错误: 找不到符号
        this.sectors = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:33: 错误: 无法将类 Course中的构造器 Course应用到给定类型;
        courses.add(new Course(courseId));
                    ^
  需要: String,Sector
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:44: 错误: 找不到符号
        List<Course> movedCourses = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:44: 错误: 找不到符号
        List<Course> movedCourses = new ArrayList<>();
                                        ^
  符号:   类 ArrayList
  位置: 类 School
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:46: 错误: 找不到符号
            if (course.getId().equals(courseId) && course.getSector() != null && course.getSector().getId().equals(sectorId)) {
                                                         ^
  符号:   方法 getSector()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:46: 错误: 找不到符号
            if (course.getId().equals(courseId) && course.getSector() != null && course.getSector().getId().equals(sectorId)) {
                                                                                       ^
  符号:   方法 getSector()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:49: 错误: 找不到符号
            } else if (!course.getSector().equals(null)) {
                              ^
  符号:   方法 getSector()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:51: 错误: 无法将类 Sector中的构造器 Sector应用到给定类型;
                course.setSector(new Sector());
                                 ^
  需要: String
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:68: 错误: 找不到符号
        this.sessions = new ArrayList<>();
                            ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:69: 错误: 找不到符号
        this.documents = new ArrayList<>();
                             ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:106: 错误: 无法将类 Session中的构造器 Session应用到给定类型;
            sessions.add(new Session());
                         ^
  需要: Date
  找到:    没有参数
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:117: 错误: 找不到符号
        session.addSession(date);
        ^
  符号:   变量 session
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:126: 错误: 找不到符号
        List<Session> sessionsToDelete = new ArrayList<>();
        ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:126: 错误: 找不到符号
        List<Session> sessionsToDelete = new ArrayList<>();
                                             ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:136: 错误: 找不到符号
            session.removeFromCourses();
                   ^
  符号:   方法 removeFromCourses()
  位置: 类型为Session的变量 session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:151: 错误: 找不到符号
        registeredParticipants = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:192: 错误: 找不到符号
            trainer.setContractor(false);
                   ^
  符号:   方法 setContractor(boolean)
  位置: 类型为Trainer的变量 trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample5\src\FJC.java:262: 错误: 显式构造器调用只能出现在构造器主体中
        super(id);
             ^
44 个错误
=== END COMPILE LOG ===*/
