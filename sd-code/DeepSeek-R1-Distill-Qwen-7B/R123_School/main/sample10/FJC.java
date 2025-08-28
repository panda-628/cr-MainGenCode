import java.util.ArrayList;
import java.util.List;

/**
 * Manages courses, sectors, sessions, trainers, participants, and documents.
 */
 class Catalog {
    /**
     * Manages courses.
     */
 class Course {
        private String id;
        private String name;
        private String description;
        private List<String> documentNames;
        private List<Sector> sectors;
        private List<Session> sessions;

public Catalog() {
        }
        public Course(String id, String name, String description) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.documentNames = new ArrayList<>();
            this.sectors = new ArrayList<>();
            this.sessions = new ArrayList<>();
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public List<String> getDocumentNames() {
            return documentNames;
        }

        public void addDocument(String name) {
            if (!documentNames.contains(name)) {
                documentNames.add(name);
            }
        }

        public List<Sector> getSectors() {
            return sectors;
        }

        public void setSectors(List<Sector> sectors) {
            this.sects = sectors;
        }

        public List<Session> getSessions() {
            return sessions;
        }

        public void addSession(String date) {
            Session session = new Session(date);
            if (isDateValid(session)) {
                sessions.add(session);
                return true;
            }
            return false;
        }

        public boolean removeSession(String date) {
            Session session = getSession(date);
            if (session == null) {
                return false;
            }
            List<Participant> participants = session.getParticipants();
            if (participants.isEmpty()) {
                session.remove();
                return true;
            }
            session.remove();
            return true;
        }

        public void assignCourse(Course course, Sector sector) {
            // Implementation for assigning a course to a sector
            for (Sector s : this.getSectors()) {
                if (course.getId().equals(s.getCourses().get(0).getId())) {
                    for (Sector s2 : this.getSectors()) {
                        if (course.getId().equals(s2.getCourses().get(0).getId())) {
                            s2.removeCourse(course);
                        }
                    }
                    s.removeCourse(course);
                    course.setSectors(new ArrayList<>(course.getSectors())
                            .add(this));
                    return true;
                }
            }
            // If not found in any sector, add to the new one
            course.setSectors(new ArrayList<>(course.getSectors())
                    .add(this));
            return true;
        }

        public boolean removeCourse(String courseId) {
            // Implementation for removing a course
            for (Sector s : this.getSectors()) {
                if (course.getId().equals(s.getCourses().get(0).getId())) {
                    for (Sector s2 : this.getSectors()) {
                        if (course.getId().equals(s2.getCourses().get(0).getId())) {
                            s2.removeCourse(course);
                        }
                    }
                    s.removeCourse(course);
                    course.setSectors(new ArrayList<>(course.getSectors())
                            .removeIf(c -> c.getId().equals(course.getId())));
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * Manages sectors.
     */
 class Sector {
        private String id;
        private List<Course> courses;

        public Sector(String id) {
            this.id = id;
            this.courses = new ArrayList<>();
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

        public boolean addCourse(Course course) {
            if (course.getId() != null) {
                course.setSectors(new ArrayList<>(course.getSectors())
                        .add(this));
                return true;
            }
            return false;
        }

        public boolean removeCourse(Course course) {
            // Implementation for removing a course from a sector
            for (Course c : courses) {
                if (course.getId().equals(c.getId())) {
                    courses.remove(c);
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * Manages sessions.
     */
 class Session {
        private Course course;
        private String date;
        private Trainer trainer;
        private List<Participant> participants;

        public Session(String date, Course course, Trainer trainer, List<Participant> participants) {
            this.date = date;
            this.course = course;
            this.trainer = trainer;
            this.participants = participants;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public Course getCourse() {
            return course;
        }

        public void setCourse(Course course) {
            this.course = course;
        }

        public Trainer get Trainer() {
            return trainer;
        }

        public void setTrainer(Trainer trainer) {
            this.trainer = trainer;
        }

        public List<Participant> getParticipants() {
            return participants;
        }

        public void setParticipants(List<Participant> participants) {
            this.participants = participants;
        }

        public boolean addSession(String date) {
            Session session = new Session(date, this.course, null, new ArrayList<>());
            session.setTrainer(new Trainer(session));
            return true;
        }

        public boolean removeSession(String date) {
            Session session = getSession(date);
            if (session == null) {
                return false;
            }
            List<Participant> participants = session.getParticipants();
            if (participants.isEmpty()) {
                session.remove();
                return true;
            }
            session.remove();
            return true;
        }

        public void assignTrainer(String trainerId) {
            if (trainer == null) {
                return false;
            }
            trainer = new Trainer(trainerId);
            return true;
        }

        public void registerParticipant(String participantId) {
            if (participant == null) {
                return false;
            }
            if (participant.getGroupId() == this.course.getId()) {
                participants.add(participant);
                return true;
            }
            return false;
        }
    }

    /**
     * Manages trainers.
     */
 class Trainer {
        private String id;
        private String name;

        public Trainer(String id) {
            this.id = id;
            this.name = "";
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    /**
     * Manages participants.
     */
 class Participant {
        private String id;
        private String name;

        public Participant(String id) {
            this.id = id;
            this.name = "";
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    /**
     * Manages documents.
     */
 class Document {
        private String name;

        public Document(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }
}ic String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    /**
     * Manages documents.
     */
 class Document {
        private String name;

public Document() {
        }
        public Document(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:33:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:218: 错误: 需要';'
        public Trainer get Trainer() {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R123_School_sample10\src\FJC.java:218: 错误: 方法声明无效; 需要返回类型
        public Trainer get Trainer() {
                           ^
2 个错误
=== END COMPILE LOG ===*/
