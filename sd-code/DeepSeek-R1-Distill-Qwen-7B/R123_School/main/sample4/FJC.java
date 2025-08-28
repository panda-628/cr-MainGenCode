import java.util.ArrayList;
import java.util.List;

 class Course {
    private String id;
    private String name;
    private String description;
    private List<Document> documents;
    private Sector sector;
    private List<Session> sessions;

public Course() {
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
        this.sector = null;
    }
    public Course(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.documents = new ArrayList<>();
        this.sessions = new ArrayList<>();
        this.sector = null;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<Document> getDocuments() { return documents; }
    public void setDocuments(List<Document> documents) { this.documents = documents; }
    public Sector getSector() { return sector; }
    public void setSector(Sector sector) { this.sector = sector; }
    public List<Session> getSessions() { return sessions; }
    public void setSessions(List<Session> sessions) { this.sessions = sessions; }

    public boolean addCourse(String courseId) {
        if (courseId == null || courseId.isEmpty()) {
            throw new IllegalArgumentException("Course ID must be non-empty and unique.");
        }
        if (sector != null && sector.getCourses.contains(courseId)) {
            throw new IllegalArgumentException("Course already assigned to a sector.");
        }
        if (sector != null) {
            sector.getCourses.remove(courseId);
        }
        sector = new Sector();
        sector.setId(newSectorId);
        sector.getCourses.add(courseId);
        return true;
    }

    public boolean moveToSector(Sector newSector) {
        if (sector == null) {
            return false;
        }
        Sector currentSector = sector;
        currentSector.getCourses.remove(new Course[]{this]);
        newSector.getCourses.add(new Course[]{this});
        this.setSector(newSector);
        return true;
    }
}

 class Sector {
    private String id;
    private List<Course> courses;
    private List<Session> sessions;

    public Sector(String id) {
        this.id = id;
        this.courses = new ArrayList<>();
        this.sessions = new ArrayList<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public List<Session> getSessions() { return sessions; }
    public void setSessions(List<Session> sessions) { this.sessions = sessions; }

    public boolean addCourse(Course course) {
        if (course != null && course.getId() != null) {
            for (Course existing : courses) {
                if (existing.getId().equals(course.getId())) {
                    return false;
                }
            }
            courses.add(course);
            return true;
        }
        return false;
    }
}

 class Session {
    private String date;
    private List<Trainer> trainers;
    private List<Participant> participants;

    public Session(String date, List<Trainer> trainers, List<Participant> participants) {
        this.date = date;
        this.trainers = trainers;
        this.participants = participants;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public List<Trainer> getTrainers() { return trainers; }
    public void setTrainers(List<Trainer> trainers) { this.trainers = trainers; }
    public List<Participant> getParticipants() { return participants; }
    public void setParticipants(List<Participant> participants) { this.participants = participants; }

    public boolean addTrainer(Trainer trainer) {
        if (date == null || date.isEmpty()) {
            throw new IllegalArgumentException("Date must be non-empty.");
        }
        Session existingSession = getSessionByDate(date);
        if (existingSession == null) {
            throw new IllegalArgumentException("Session not found.");
        }
        if (existingSession.getParticipants().isEmpty()) {
            existingSession.setTrainers(new ArrayList<>());
            existingSession.setTrainers([trainer]);
            return true;
        } else {
            existingSession.setTrainers([trainer]);
            return true;
        }
    }

    public boolean addParticipant(Participant participant) {
        if (participant.getId() == null) {
            throw new IllegalArgumentException("Participant ID must be non-empty.");
        }
        for (Participant existing : getParticipants()) {
            if (existing.getId().equals(participant.getId())) {
                return false;
            }
        }
        participants.add(participant);
        return true;
    }

    private Session getSessionByDate(String date) {
        for (Session existing : sessions) {
            if (existing.getDate().equals(date)) {
                return existing;
            }
        }
        return null;
    }
}

 class Trainer {
    private String id;
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}

 class Participant {
    private String id;
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}

 class Document {
    private String name;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:55: 错误: 需要'}tring name) { this.name = name; }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:55: 错误: 需要'}'
        currentSector.getCourses.remove(new Course[]{this]);
                                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:122: 错误: 非法的表达式开始
            existingSession.setTrainers([trainer]);
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:122: 错误: 需要';'
            existingSession.setTrainers([trainer]);
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:125: 错误: 非法的表达式开始
            existingSession.setTrainers([trainer]);
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample4\src\FJC.java:125: 错误: 需要';'
            existingSession.setTrainers([trainer]);
                                                 ^
5 个错误
=== END COMPILE LOG ===*/
