package school management;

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
        if (id == null || id.isEmpty()) {
            return false;
        }
        Course course = new Course(id);
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                if (course.getSector() != null && course.getSector().getId().equals(sectorId)) {
                    // Course already in sector
                    return courses; // Return original list as no change
                }
                // Remove from current sector
                if (course.getSector() != null) {
                    courses.remove(course);
                }
                course.setSector(new Sector(sectorId));
                courses.add(course);
                return courses;
            }
        }
        return courses; // Course not found
    }
}

 class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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

    public void addSession(Date date) {
        if (date == null) {
            return false;
        }
        Session session = new Session(date);
        for (Session existing : sessions) {
            if (existing.getDate().equals(date)) {
                return false;
            }
        }
        sessions.add(session);
        return true;
    }

    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                sessions.remove(session);
                return true;
            }
        }
        return false;
    }

    public void addDocument<Document>(Document doc) {
        if (documents == null) {
            documents = new ArrayList<>();
        }
        documents.add(doc);
    }

    public void removeDocument<Document>(Document doc) {
        if (documents == null) {
            documents = new ArrayList<>();
        }
        documents.remove(doc);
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
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getRegisteredParticipants() {
        return registeredParticipants;
    }

    public void addParticipant(Participant participant, Date today) {
        if (registeredParticipants == null) {
            registeredParticipants = new ArrayList<>();
        }
        if (registeredParticipants.contains(participant)) {
            return false;
        }
        registeredParticipants.add(participant);
        return true;
    }

    public boolean addTrainer(Trainer trainer, Date today) {
        if (trainer == null) {
            return false;
        }
        if (trainer.isContractor()) {
            return false;
        }
        if (session.getTrainer() != null && session.getTrainer().equals(trainer)) {
            return false;
        }
        trainer.setTrainer(trainer);
        return true;
    }

    public boolean replaceTrainer(Trainer newTrainer, Date today) {
        if (trainer == null) {
            if (newTrainer != null) {
                setTrainer(newTrainer);
                return true;
            }
            return false;
        }
        if (newTrainer.isContractor()) {
            return false;
        }
        if (session.getTrainer().equals(newTrainer)) {
            return false;
        }
        setTrainer(newTrainer);
        return true;
    }

    public boolean registerParticipant(Participant p, Date today) {
        if (today == null) {
            return false;
        }
        if (registeredParticipants == null) {
            registeredParticipants = new ArrayList<>();
        }
        if (registeredParticipants.contains(p)) {
            return false;
        }
        registeredParticipants.add(p);
        return true;
    }
}

 class Trainer extends Person {
    private boolean isContractor;

    public Trainer() {
        isContractor = false;
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        this.isContractor = flag;
    }
}

 class Participant extends Person {
    // No additional fields needed as all are covered by Person
}
/*=== COMPILE LOG ===
2025-06-29 03:06:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:1: 错误: 需要';'
package school management;
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:114: 错误: 需要'('
    public void addDocument<Document>(Document doc) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:114: 错误: 非法的类型开始
    public void addDocument<Document>(Document doc) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:121: 错误: 需要'('
    public void removeDocument<Document>(Document doc) {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample6\src\FJC.java:121: 错误: 非法的类型开始
    public void removeDocument<Document>(Document doc) {
                                        ^
5 个错误
=== END COMPILE LOG ===*/
