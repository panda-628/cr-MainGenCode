// Course class
 class Course {
    private String courseId;
    private String courseName;
    private String description;
    private List<DocumentReference> documents;
    private Sector sector;
    
    // Getters and Setters
    // ... (omitted for brevity)

public Course() {
    }
    public boolean addCourse(String courseId) {
        if (courseId == null) {
            courseId = validateId(courseId);
            if (courseId != null) {
                if (getCourses().stream().anyMatch(c -> c.getCourseId().equals(courseId))) {
                    return false;
                }
                setCourseId(courseId);
                return true;
            }
        }
        return false;
    }

    public boolean assignToSector(String sectorId) {
        if (getTrainers() == null) {
            return false;
        }
        if (getCourses().stream().anyMatch(c -> c.getSector().getId().equals(sectorId))) {
            return false;
        }
        removeFromSector();
        addToSector(sectorId);
        setSector(new Sector(sectorId));
        return true;
    }
}

// Sector class
 class Sector {
    private String sectorId;
    private List<Course> courses;
    private Trainer trainer;
    
    // Getters and Setters
    // ... (omitted for brevity)

public Sector() {
    }
    public boolean addCourse(String courseId) {
        Course course = new Course(courseId);
        setCourses(new Courses(getCourses(), courses));
        if (!course.addCourse(courseId)) {
            return false;
        }
        return true;
    }

    public boolean assignTrainer(String trainerId) {
        if (getTrainers() == null) {
            return false;
        }
        if (getCourses().stream().anyMatch(c -> c.getSector().getId().equals(getSector().getId()))) {
            return false;
        }
        removeTrainer();
        setTrainer(trainer);
        setSector(new Sector(getSector().getId()));
        return true;
    }
}

// Session class
 class Session {
    private String sessionId;
    private Date sessionDate;
    private List<Trainer> trainers;
    private List<Participant> participants;
    private List<DocumentReference> documents;
    private Course course;
    
    // Getters and Setters
    // ... (omitted for brevity)

public Session() {
    }
    public boolean addSession(String date) {
        if (getDate() != null && getDate().equals(date)) {
            return false;
        }
        setSessionDate(date);
        Session existing = getSession();
        if (existing != null && existing.getTrainers().stream().anyMatch(t -> t.getId().equals(trainer.getId()))) {
            return false;
        }
        addTrainer(trainer);
        addParticipant(participant);
        addDocumentReference(documentReference);
        return true;
    }

    public boolean registerParticipant(String participantId, String courseId) {
        if (getParticipants() == null) {
            return false;
        }
        if (getSessions().stream().anyMatch(s -> s.getCourse().getId().equals(course.getId()))) {
            return false;
        }
        setParticipants(new Participants(participant, courseId));
        return true;
    }
}

// Trainer class
 class Trainer {
    private String trainerId;
    private String name;
    
public Trainer() {
    }
    public Trainer(String trainerId, String name) {
        setTrainerId(trainerId);
        setName(name);
    }

    public boolean assignTrainer(String trainerId) {
        if (getTrainers() == null) {
            return false;
        }
        if (getTrainers().stream().anyMatch(t -> t.getTrainerId().equals(trainerId))) {
            return false;
        }
        setTrainerId(trainerId);
        return true;
    }

    public boolean removeTrainer(String trainerId) {
        if (getTrainers() == null) {
            return false;
        }
        if (getTrainers().stream().anyMatch(t -> t.getTrainerId().equals(trainerId))) {
            return false;
        }
        setTrainerId(trainerId);
        return true;
    }
}

// Participant class
 class Participant {
    private String participantId;
    private String name;
    
public Participant() {
    }
    public Participant(String participantId, String name) {
        setParticipantId(participantId);
        setName(name);
    }

    public boolean register(String date, String courseId) {
        if (getParticipants() == null) {
            return false;
        }
        if (getSessions().stream().anyMatch(s -> s.getCourse().getId().equals(course.getId()))) {
            return false;
        }
        setParticipants(new Participants(participant, date));
        return true;
    }

    public boolean unregister(String participantId) {
        if (getParticipants() == null) {
            return false;
        }
        setParticipants(new Participants(null, null));
        return true;
    }
}

// DocumentReference class
 class DocumentReference {
    private String docId;
    private String title;
    
public DocumentReference() {
    }
    public DocumentReference(String docId, String title) {
        setDocId(docId);
        setTitle(title);
    }

    public boolean addReference(String docId) {
        if (getReferences() == null) {
            return false;
        }
        if (getReferences().stream().anyMatch(r -> r.getDocId().equals(docId))) {
            return false;
        }
        setReferences(new References(getReferences(), docId));
        return true;
    }

    public boolean removeReference(String docId) {
        if (getReferences() == null) {
            return false;
        }
        if (getReferences().stream().anyMatch(r -> r.getDocId().equals(docId))) {
            return false;
        }
        setReferences(new References(getReferences().stream().filter(r -> r.getDocId() != docId).collect(Collectors.toList()), docId));
        return true;
    }
}

// Catalog class
 class Catalog {
    private Courses courses;
    private Sector sector;
    private List<Sessions> sessions;
    private List<Course> allCourses;
    
    // Getters and Setters
    // ... (omitted for brevity)

public Catalog() {
    }
    public boolean addCourse(String courseId) {
        Course course = new Course(courseId);
        setCourses(new Courses(courses, course));
        return course.addCourse(courseId);
    }

    public boolean assignCourseToSector(String courseId, String sectorId) {
        if (!getCourses().stream().anyMatch(c -> c.getSector().getId().equals(getSector().getId()))) {
            return false;
        }
        Course course = getCourses().stream().filter(c -> c.getCourseId().equals(courseId)).findFirst();
        if (!course.assignToSector(sectorId)) {
            return false;
        }
        return true;
    }

    public boolean addSession(String date, String courseId) {
        Session session = new Session(date);
        setSessions(new Sessions(sessions, session));
        return session.addSession(date);
    }

    public boolean registerParticipant(String participantId, String courseId) {
        Participant participant = new Participant(participantId, name);
        setParticipants(new Participants(participant, courseId));
        return participant.register(date, courseId);
    }

    public boolean cancelSession(String date, String courseId) {
        Session session = getSession();
        if (session != null && session.getTrainers().isEmpty() && session.getParticipants().isEmpty()) {
            return true;
        }
        removeSession(session);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:32:28
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:6: 错误: 找不到符号
    private List<DocumentReference> documents;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:43: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:75: 错误: 找不到符号
    private Date sessionDate;
            ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:76: 错误: 找不到符号
    private List<Trainer> trainers;
            ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:77: 错误: 找不到符号
    private List<Participant> participants;
            ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:78: 错误: 找不到符号
    private List<DocumentReference> documents;
            ^
  符号:   类 List
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:209: 错误: 找不到符号
    private Courses courses;
            ^
  符号:   类 Courses
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:211: 错误: 找不到符号
    private List<Sessions> sessions;
            ^
  符号:   类 List
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:211: 错误: 找不到符号
    private List<Sessions> sessions;
                 ^
  符号:   类 Sessions
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:212: 错误: 找不到符号
    private List<Course> allCourses;
            ^
  符号:   类 List
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:14: 错误: 找不到符号
            courseId = validateId(courseId);
                       ^
  符号:   方法 validateId(String)
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:16: 错误: 找不到符号
                if (getCourses().stream().anyMatch(c -> c.getCourseId().equals(courseId))) {
                    ^
  符号:   方法 getCourses()
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:19: 错误: 找不到符号
                setCourseId(courseId);
                ^
  符号:   方法 setCourseId(String)
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:27: 错误: 找不到符号
        if (getTrainers() == null) {
            ^
  符号:   方法 getTrainers()
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:30: 错误: 找不到符号
        if (getCourses().stream().anyMatch(c -> c.getSector().getId().equals(sectorId))) {
            ^
  符号:   方法 getCourses()
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:33: 错误: 找不到符号
        removeFromSector();
        ^
  符号:   方法 removeFromSector()
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:34: 错误: 找不到符号
        addToSector(sectorId);
        ^
  符号:   方法 addToSector(String)
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:35: 错误: 无法将类 Sector中的构造器 Sector应用到给定类型;
        setSector(new Sector(sectorId));
                  ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:180: 错误: 找不到符号
        setDocId(docId);
        ^
  符号:   方法 setDocId(String)
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:181: 错误: 找不到符号
        setTitle(title);
        ^
  符号:   方法 setTitle(String)
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:185: 错误: 找不到符号
        if (getReferences() == null) {
            ^
  符号:   方法 getReferences()
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:188: 错误: 找不到符号
        if (getReferences().stream().anyMatch(r -> r.getDocId().equals(docId))) {
            ^
  符号:   方法 getReferences()
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:191: 错误: 找不到符号
        setReferences(new References(getReferences(), docId));
                          ^
  符号:   类 References
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:191: 错误: 找不到符号
        setReferences(new References(getReferences(), docId));
                                     ^
  符号:   方法 getReferences()
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:196: 错误: 找不到符号
        if (getReferences() == null) {
            ^
  符号:   方法 getReferences()
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:199: 错误: 找不到符号
        if (getReferences().stream().anyMatch(r -> r.getDocId().equals(docId))) {
            ^
  符号:   方法 getReferences()
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:202: 错误: 找不到符号
        setReferences(new References(getReferences().stream().filter(r -> r.getDocId() != docId).collect(Collectors.toList()), docId));
                          ^
  符号:   类 References
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:202: 错误: 找不到符号
        setReferences(new References(getReferences().stream().filter(r -> r.getDocId() != docId).collect(Collectors.toList()), docId));
                                     ^
  符号:   方法 getReferences()
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:202: 错误: 找不到符号
        setReferences(new References(getReferences().stream().filter(r -> r.getDocId() != docId).collect(Collectors.toList()), docId));
                                                                                                         ^
  符号:   变量 Collectors
  位置: 类 DocumentReference
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:50: 错误: 无法将类 Course中的构造器 Course应用到给定类型;
        Course course = new Course(courseId);
                        ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:51: 错误: 找不到符号
        setCourses(new Courses(getCourses(), courses));
                       ^
  符号:   类 Courses
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:51: 错误: 找不到符号
        setCourses(new Courses(getCourses(), courses));
                               ^
  符号:   方法 getCourses()
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:59: 错误: 找不到符号
        if (getTrainers() == null) {
            ^
  符号:   方法 getTrainers()
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:62: 错误: 找不到符号
        if (getCourses().stream().anyMatch(c -> c.getSector().getId().equals(getSector().getId()))) {
            ^
  符号:   方法 getCourses()
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:62: 错误: 找不到符号
        if (getCourses().stream().anyMatch(c -> c.getSector().getId().equals(getSector().getId()))) {
                                                                             ^
  符号:   方法 getSector()
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:65: 错误: 找不到符号
        removeTrainer();
        ^
  符号:   方法 removeTrainer()
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:66: 错误: 找不到符号
        setTrainer(trainer);
        ^
  符号:   方法 setTrainer(Trainer)
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:67: 错误: 找不到符号
        setSector(new Sector(getSector().getId()));
                             ^
  符号:   方法 getSector()
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:117: 错误: 找不到符号
        setTrainerId(trainerId);
        ^
  符号:   方法 setTrainerId(String)
  位置: 类 Trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:118: 错误: 找不到符号
        setName(name);
        ^
  符号:   方法 setName(String)
  位置: 类 Trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:122: 错误: 找不到符号
        if (getTrainers() == null) {
            ^
  符号:   方法 getTrainers()
  位置: 类 Trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:125: 错误: 找不到符号
        if (getTrainers().stream().anyMatch(t -> t.getTrainerId().equals(trainerId))) {
            ^
  符号:   方法 getTrainers()
  位置: 类 Trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:128: 错误: 找不到符号
        setTrainerId(trainerId);
        ^
  符号:   方法 setTrainerId(String)
  位置: 类 Trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:133: 错误: 找不到符号
        if (getTrainers() == null) {
            ^
  符号:   方法 getTrainers()
  位置: 类 Trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:136: 错误: 找不到符号
        if (getTrainers().stream().anyMatch(t -> t.getTrainerId().equals(trainerId))) {
            ^
  符号:   方法 getTrainers()
  位置: 类 Trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:139: 错误: 找不到符号
        setTrainerId(trainerId);
        ^
  符号:   方法 setTrainerId(String)
  位置: 类 Trainer
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:85: 错误: 找不到符号
        if (getDate() != null && getDate().equals(date)) {
            ^
  符号:   方法 getDate()
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:85: 错误: 找不到符号
        if (getDate() != null && getDate().equals(date)) {
                                 ^
  符号:   方法 getDate()
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:88: 错误: 找不到符号
        setSessionDate(date);
        ^
  符号:   方法 setSessionDate(String)
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:89: 错误: 找不到符号
        Session existing = getSession();
                           ^
  符号:   方法 getSession()
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:90: 错误: 找不到符号
        if (existing != null && existing.getTrainers().stream().anyMatch(t -> t.getId().equals(trainer.getId()))) {
                                        ^
  符号:   方法 getTrainers()
  位置: 类型为Session的变量 existing
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:90: 错误: 找不到符号
        if (existing != null && existing.getTrainers().stream().anyMatch(t -> t.getId().equals(trainer.getId()))) {
                                                                                               ^
  符号:   变量 trainer
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:93: 错误: 找不到符号
        addTrainer(trainer);
                   ^
  符号:   变量 trainer
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:94: 错误: 找不到符号
        addParticipant(participant);
                       ^
  符号:   变量 participant
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:95: 错误: 找不到符号
        addDocumentReference(documentReference);
                             ^
  符号:   变量 documentReference
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:100: 错误: 找不到符号
        if (getParticipants() == null) {
            ^
  符号:   方法 getParticipants()
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:103: 错误: 找不到符号
        if (getSessions().stream().anyMatch(s -> s.getCourse().getId().equals(course.getId()))) {
            ^
  符号:   方法 getSessions()
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:103: 错误: 找不到符号
        if (getSessions().stream().anyMatch(s -> s.getCourse().getId().equals(course.getId()))) {
                                                                                    ^
  符号:   方法 getId()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:106: 错误: 找不到符号
        setParticipants(new Participants(participant, courseId));
                            ^
  符号:   类 Participants
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:106: 错误: 找不到符号
        setParticipants(new Participants(participant, courseId));
                                         ^
  符号:   变量 participant
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:150: 错误: 找不到符号
        setParticipantId(participantId);
        ^
  符号:   方法 setParticipantId(String)
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:151: 错误: 找不到符号
        setName(name);
        ^
  符号:   方法 setName(String)
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:155: 错误: 找不到符号
        if (getParticipants() == null) {
            ^
  符号:   方法 getParticipants()
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:158: 错误: 找不到符号
        if (getSessions().stream().anyMatch(s -> s.getCourse().getId().equals(course.getId()))) {
            ^
  符号:   方法 getSessions()
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:158: 错误: 找不到符号
        if (getSessions().stream().anyMatch(s -> s.getCourse().getId().equals(course.getId()))) {
                                                                              ^
  符号:   变量 course
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:161: 错误: 找不到符号
        setParticipants(new Participants(participant, date));
                            ^
  符号:   类 Participants
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:161: 错误: 找不到符号
        setParticipants(new Participants(participant, date));
                                         ^
  符号:   变量 participant
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:166: 错误: 找不到符号
        if (getParticipants() == null) {
            ^
  符号:   方法 getParticipants()
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:169: 错误: 找不到符号
        setParticipants(new Participants(null, null));
                            ^
  符号:   类 Participants
  位置: 类 Participant
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:218: 错误: 无法将类 Course中的构造器 Course应用到给定类型;
        Course course = new Course(courseId);
                        ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:219: 错误: 找不到符号
        setCourses(new Courses(courses, course));
                       ^
  符号:   类 Courses
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:224: 错误: 找不到符号
        if (!getCourses().stream().anyMatch(c -> c.getSector().getId().equals(getSector().getId()))) {
             ^
  符号:   方法 getCourses()
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:224: 错误: 找不到符号
        if (!getCourses().stream().anyMatch(c -> c.getSector().getId().equals(getSector().getId()))) {
                                                                              ^
  符号:   方法 getSector()
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:227: 错误: 找不到符号
        Course course = getCourses().stream().filter(c -> c.getCourseId().equals(courseId)).findFirst();
                        ^
  符号:   方法 getCourses()
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:235: 错误: 无法将类 Session中的构造器 Session应用到给定类型;
        Session session = new Session(date);
                          ^
  需要: 没有参数
  找到:    String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:236: 错误: 找不到符号
        setSessions(new Sessions(sessions, session));
                        ^
  符号:   类 Sessions
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:241: 错误: 找不到符号
        Participant participant = new Participant(participantId, name);
                                                                 ^
  符号:   变量 name
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:242: 错误: 找不到符号
        setParticipants(new Participants(participant, courseId));
                            ^
  符号:   类 Participants
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:243: 错误: 找不到符号
        return participant.register(date, courseId);
                                    ^
  符号:   变量 date
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:247: 错误: 找不到符号
        Session session = getSession();
                          ^
  符号:   方法 getSession()
  位置: 类 Catalog
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:248: 错误: 找不到符号
        if (session != null && session.getTrainers().isEmpty() && session.getParticipants().isEmpty()) {
                                      ^
  符号:   方法 getTrainers()
  位置: 类型为Session的变量 session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:248: 错误: 找不到符号
        if (session != null && session.getTrainers().isEmpty() && session.getParticipants().isEmpty()) {
                                                                         ^
  符号:   方法 getParticipants()
  位置: 类型为Session的变量 session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:251: 错误: 找不到符号
        removeSession(session);
        ^
  符号:   方法 removeSession(Session)
  位置: 类 Catalog
83 个错误
=== END COMPILE LOG ===*/
