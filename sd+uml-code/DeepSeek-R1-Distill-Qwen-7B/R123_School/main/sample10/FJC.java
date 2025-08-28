import java.util.ArrayList;
import java.util.List;

 class School {
    private List<Course> courses;
    private List<Sector> sectors;

    public School() {
        this.courses = new ArrayList<>();
        this.sectors = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<Sector> getSectors() {
        return sectors;
    }

    public boolean addCourse(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return false;
            }
        }
        Course newCourse = new Course(courseId, null, null, null);
        courses.add(newCourse);
        return true;
    }

    public void setCourseId(Course course, String courseId) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(courseId)) {
                courses.set(i, new Course(course.getId(), course.getDocuments(), course.getSector(), course.getSessions()));
                return;
            }
        }
    }
}

 class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id, List<Document> documents, Sector sector, List<Session> sessions) {
        this.id = id;
        this.documents = documents;
        this.sector = sector;
        this.sessions = sessions;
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

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    public boolean addSession(Date date, List<Participant> participants, List<Session> sessions) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return false;
            }
        }
        Session newSession = new Session(date, participants, null, false);
        sessions.add(newSession);
        return true;
    }

    public void cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                List<Session> newSessions = new ArrayList<>();
                for (Session s : sessions) {
                    if (!s.isAssigned()) {
                        newSessions.add(s);
                    }
                }
                sessions.clear();
                sessions.addAll(newSessions);
                return;
            }
        }
    }

    public List<Session> getSessions() {
        return sessions;
    }
}

 class Sector {
    private String id;
    private List<Course> courses;

    public Sector(String id, List<Course> courses) {
        this.id = id;
        this.courses = courses;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public boolean addCourseToSector(Course course, String sectorId) {
        Course currentCourse = getCourseById(course.getId());
        if (currentCourse != null) {
            Sector currentSector = currentCourse.getSector();
            if (currentSector != null && !currentSector.getId().equals(sectorId)) {
                removeCourseFromSector(currentCourse, currentSector);
                currentCourse.setSector(new Sector(sectorId, new ArrayList<>()));
                addCourseToSector(currentCourse, sectorId);
            }
        } else {
            Sector newSector = getSectorById(sectorId);
            if (newSector != null) {
                newSector.getCourses().add(currentCourse);
                currentCourse.setSector(newSector);
            }
        }
        return true;
    }

    private Course getCourseById(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    private void removeCourseFromSector(Course course, Sector sector) {
        for (int i = 0; i < sector.courses.size(); i++) {
            Course currentCourse = sector.getCourses().get(i);
            if (currentCourse.getId().equals(course.getId())) {
                sector.getCourses().remove(i);
                return;
            }
        }
    }

    public boolean removeCourseFromSector(Course course, Sector sector) {
        for (int i = 0; i < sector.courses.size(); i++) {
            if (sector.getCourses().get(i).getId().equals(course.getId())) {
                sector.getCourses().remove(i);
                return true;
            }
        }
        return false;
    }
}

public abstract class Person {
    private String id;
    
    public void setId(String id) {
        this.id = id;
    }
}

 class Participant extends Person {
    // No additional methods needed beyond those inherited from Person
}

 class Trainer extends Person {
    private boolean isContractor;
    
    public void setIsContractor(boolean isContractor) {
        this.isContractor = isContractor;
    }
    
    public boolean isContractor() {
        return isContractor;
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

 class Session {
    private Date date;
    private List<Participant> participants;
    private List<Trainer> trainers;
    private boolean assigned;
    
    public Session(Date date, List<Participant> participants, List<Trainer> trainers, boolean assigned) {
        this.date = date;
        this.participants = participants;
        this.trainers = trainers;
        this.assigned = assigned;
    }
    
    public Date getDate() {
        return date;
    }
    
    public Set<Participant> getParticipants() {
        return participants;
    }
    
    public void getParticipants(Set<Participant> participants) {
        this.participants = participants;
    }
    
    public Set<Trainer> getTrainers() {
        return trainers;
    }
    
    public void getTrainers(Set<Trainer> trainers) {
        this.trainers = trainers;
    }
    
    public boolean isAssigned() {
        return assigned;
    }
    
    public void setAssigned(boolean assigned) {
        this.assigned = assigned;
    }
    
    public boolean addTrainer(Trainer trainer, Date today) {
        if (getTrainers().size() >= 1) {
            return false;
        }
        setTrainers(new ArrayList<>(getTrainers()));
        addTrainer(trainer, today);
        return true;
    }
    
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (getTrainers().size() >= 1) {
            setTrainers(new ArrayList<>(getTrainers()));
        }
        if (getTrainers().contains(newTrainer)) {
            setTrainers(new ArrayList<>(getTrainers()));
        }
        setTrainers(new ArrayList<>());
        addTrainer(newTrainer, today);
        return true;
    }
    
    public boolean registerParticipant(Participant p, Date today) {
        if (getParticipants().contains(p)) {
            return false;
        }
        addParticipant(p);
        return true;
    }
    
    public void addTrainer(Trainer trainer, Date today) {
        setTrainers(new ArrayList<>(getTrainers()));
        setTrainers(new ArrayList<>());
        addTrainer(trainer, today);
        return true;
    }
    
    public void addParticipant(Participant participant, Date today) {
        if (getParticipants().contains(participant)) {
            return;
        }
        participants.add(participant);
        return true;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:07:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:193: 错误: 类 Person 是公共的, 应在名为 Person.java 的文件中声明
public abstract class Person {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:182: 错误: 已在类 Sector中定义了方法 removeCourseFromSector(Course,Sector)
    public boolean removeCourseFromSector(Course course, Sector sector) {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:87: 错误: 找不到符号
    public boolean addSession(Date date, List<Participant> participants, List<Session> sessions) {
                              ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:98: 错误: 找不到符号
    public void cancelSession(Date date) {
                              ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:114: 错误: 已在类 Course中定义了方法 getSessions()
    public List<Session> getSessions() {
                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:234: 错误: 找不到符号
    private Date date;
            ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:239: 错误: 找不到符号
    public Session(Date date, List<Participant> participants, List<Trainer> trainers, boolean assigned) {
                   ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:246: 错误: 找不到符号
    public Date getDate() {
           ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:250: 错误: 找不到符号
    public Set<Participant> getParticipants() {
           ^
  符号:   类 Set
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:254: 错误: 找不到符号
    public void getParticipants(Set<Participant> participants) {
                                ^
  符号:   类 Set
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:258: 错误: 找不到符号
    public Set<Trainer> getTrainers() {
           ^
  符号:   类 Set
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:262: 错误: 找不到符号
    public void getTrainers(Set<Trainer> trainers) {
                            ^
  符号:   类 Set
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:274: 错误: 找不到符号
    public boolean addTrainer(Trainer trainer, Date today) {
                                               ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:283: 错误: 找不到符号
    public boolean replaceTrainer(Trainer newTrainer, Date today) {
                                                      ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:295: 错误: 找不到符号
    public boolean registerParticipant(Participant p, Date today) {
                                                      ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:303: 错误: 找不到符号
    public void addTrainer(Trainer trainer, Date today) {
                                            ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:310: 错误: 找不到符号
    public void addParticipant(Participant participant, Date today) {
                                                        ^
  符号:   类 Date
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:154: 错误: 找不到符号
            Sector newSector = getSectorById(sectorId);
                               ^
  符号:   方法 getSectorById(String)
  位置: 类 Sector
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:290: 错误: 找不到符号
        setTrainers(new ArrayList<>());
        ^
  符号:   方法 setTrainers(ArrayList<Object>)
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:299: 错误: 无法将类 Session中的方法 addParticipant应用到给定类型;
        addParticipant(p);
        ^
  需要: Participant,Date
  找到:    Participant
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:305: 错误: 找不到符号
        setTrainers(new ArrayList<>());
        ^
  符号:   方法 setTrainers(ArrayList<Object>)
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:307: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:315: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
23 个错误
=== END COMPILE LOG ===*/
