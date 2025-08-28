import java.util.ArrayList;
import java.util.List;
import java.util.Date;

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

    public boolean addCourse(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return false;
            }
        }
        Course course = new Course(id);
        courses.add(course);
        return true;
    }

    public void setCourseId(String id) {
        for (Course course : courses) {
            course.setId(id);
        }
    }
}

 class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id) {
        this.id = id;
        this.documents = new ArrayList<>();
        this.sector = null;
        this.sessions = new ArrayList<>();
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

    public List<Sessions> getSessions() {
        return sessions;
    }

    public void setSessions(List<Sessions> sessions) {
        this.sessions = sessions;
    }

    public boolean addSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return false;
            }
        }
        Session session = new Session(date);
        session.setTrainer(null);
        session.setParticipants(new ArrayList<>());
        sessions.add(session);
        return true;
    }

    public boolean cancelSession(Date date) {
        Session[] sessionsToDelete = sessions.stream()
                .filter(session -> session.getDate().equals(date))
                .toArray(Session[]::new);
        for (Session session : sessionsToDelete) {
            if (session.getParticipants().isEmpty()) {
                session.remove();
            } else {
                return false;
            }
        }
        return true;
    }
}

 class Session {
    private Date date;
    private List<Participant> participants;
    private Trainer trainer;
    private boolean isCancelled;

    public Session(Date date) {
        this.date = date;
        this.participants = new ArrayList<>();
        this.trainer = null;
        this.isCancelled = false;
    }

    public Date getDate() {
        return date;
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

    public boolean addTrainer(Trainer trainer, Date today) {
        if (getSession().date() >= today) {
            session.setTrainer(trainer);
            return true;
        }
        return false;
    }

    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (getSession().date() >= today) {
            session.setTrainer(newTrainer);
            return true;
        }
        return false;
    }

    public boolean registerParticipant(Participant participant, Date today) {
        if (isCancelled) {
            return false;
        }
        if (this.participants.contains(participant)) {
            return false;
        }
        this.participants.add(participant);
        return true;
    }
}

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

 class Trainer {
    private boolean isContractor;

    public Trainer(boolean isContractor) {
        this.isContractor = isContractor;
    }

    public boolean setIsContractor(boolean isContractor) {
        this.isContractor = isContractor;
    }
}

 class Participant extends Person {
    private String id;

    public Participant(String id) {
        super(id);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        super.setId(id);
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:77: 错误: 找不到符号
    public List<Sessions> getSessions() {
                ^
  符号:   类 Sessions
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:81: 错误: 找不到符号
    public void setSessions(List<Sessions> sessions) {
                                 ^
  符号:   类 Sessions
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:218: 错误: 找不到符号
 class Participant extends Person {
                           ^
  符号: 类 Person
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:104: 错误: 找不到符号
                session.remove();
                       ^
  符号:   方法 remove()
  位置: 类型为Session的变量 session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:147: 错误: 找不到符号
        if (getSession().date() >= today) {
            ^
  符号:   方法 getSession()
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:148: 错误: 找不到符号
            session.setTrainer(trainer);
            ^
  符号:   变量 session
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:155: 错误: 找不到符号
        if (getSession().date() >= today) {
            ^
  符号:   方法 getSession()
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:156: 错误: 找不到符号
            session.setTrainer(newTrainer);
            ^
  符号:   变量 session
  位置: 类 Session
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:230: 错误: 找不到符号
        super.setId(id);
        ^
  符号:   变量 super
  位置: 类 Participant
9 个错误
=== END COMPILE LOG ===*/
