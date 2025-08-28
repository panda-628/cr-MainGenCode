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
        if (existsCourse(id)) {
            return false;
        }
        Course course = new Course(id);
        courses.add(course);
        return true;
    }

    public List<Course> assignCourseToSector(String courseId, String sectorId) {
        Course courseIdCourse = findCourseById(courseId);
        if (courseIdCourse != null) {
            Sector currentSector = courseIdCourse.getSector();
            if (currentSector != null) {
                removeCourseFromSector(courseIdCourse, currentSector);
            }
            addCourseToSector(courseIdCourse, sectorId);
        }
        return listOfCoursesMoved();
    }

    private Course findCourseById(String courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return course;
            }
        }
        return null;
    }

    private void removeCourseFromSector(Course course, Sector sector) {
        if (sector == null) {
            return;
        }
        for (int i = sectorIndex; i < sectors.size(); i++) {
            Sector currentSector = sectors.get(i);
            if (course.getId().equals(currentSector.getCourses().get(0).getId())) {
                removeSectorAt(i);
                removeCourse(course);
                return;
            }
        }
    }

    private void removeSectorAt(int index) {
        sectors.remove(index);
    }

    private void removeCourse(Course course) {
        courses.removeIf(c -> c.getId().equals(course.getId()));
    }

    private List<Course> listOfCoursesMoved() {
        List<Course> movedCourses = new ArrayList<>();
        if (courseIdCourse != null) {
            movedCourses.add(courseIdCourse);
        }
        return movedCourses;
    }
}

class Course {
    private String id;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

    public Course(String id) {
        this.id = id;
        this.sector = null;
        this.sessions = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    public boolean addSession(Date date) {
        if (existsSession(date)) {
            return false;
        }
        Session session = new Session(date);
        sessions.add(session);
        return true;
    }

    public boolean cancelSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                Session canceledSession = session;
                if (canceledSession.getRegisteredParticipants().isEmpty()) {
                    sessions.remove(canceledSession);
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    public void addDocument<Document>(Document document) {
        documents.add(document);
    }

    public void removeDocument<Document>(Document document) {
        documents.remove(document);
    }

    private boolean existsSession(Date date) {
        for (Session session : sessions) {
            if (session.getDate().equals(date)) {
                return true;
            }
        }
        return false;
    }
}

class Session {
    private Date date;
    private List<Participant> registeredParticipants;
    private Trainer trainer;

    public Session(Date date) {
        this.date = date;
        this.registeredParticipants = new ArrayList<>();
    }

    public Date getDate() {
        return date;
    }

    public List<Participant> getRegisteredParticipants() {
        return registeredParticipants;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public boolean assignTrainer(Trainer trainer, Date date) {
        if (date < getDate()) {
            return false;
        }
        if (getTrainer() != null) {
            return false;
        }
        trainer.assignToSession(this);
        return true;
    }

    public boolean replaceTrainer(Trainer newTrainer, Date date) {
        if (date < getDate()) {
            return false;
        }
        if (getTrainer() != null) {
            return false;
        }
        return true;
    }

    public boolean registerParticipant(Participant p, Date date) {
        if (date < getDate()) {
            return false;
        }
        if (getRegisteredParticipants().contains(p)) {
            return false;
        }
        registeredParticipants.add(p);
        return true;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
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

    public boolean registerParticipant(Participant p, Date date) {
        return super.registerParticipant(p, date);
    }
}

class Trainer extends Person {
    private boolean isContractor;

    public Trainer(String id) {
        super(id);
    }

    public boolean isContractor() {
        return isContractor;
    }

    public void setContractor(boolean flag) {
        isContractor = flag;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:06:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample7\src\FJC.java:1: 错误: 需要';'
package school management;
              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample7\src\FJC.java:137: 错误: 需要'('
    public void addDocument<Document>(Document document) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample7\src\FJC.java:137: 错误: 非法的类型开始
    public void addDocument<Document>(Document document) {
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample7\src\FJC.java:141: 错误: 需要'('
    public void removeDocument<Document>(Document document) {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample7\src\FJC.java:141: 错误: 非法的类型开始
    public void removeDocument<Document>(Document document) {
                                        ^
5 个错误
=== END COMPILE LOG ===*/
