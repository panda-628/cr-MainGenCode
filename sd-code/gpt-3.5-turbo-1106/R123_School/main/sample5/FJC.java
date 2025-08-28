import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Course {
    private String id;
    private List<String> sessions;
    private List<String> trainers;
    private List<String> participants;
    private String sectorId;
    private List<String> documents;

    // Getter and Setter methods for all private properties

    /**
     * Add a session to the course's schedule.
     * @param date The date of the session to be added.
     * @return True if the session is added successfully, otherwise false.
     */
public Course() {
    }
    public boolean addSession(String date) {
        // Add logic to add a session
        return true;
    }

    /**
     * Cancel a session from the course's schedule.
     * @param date The date of the session to be canceled.
     * @return True if the session is canceled successfully, otherwise false.
     */
    public boolean cancelSession(String date) {
        // Add logic to cancel a session
        return true;
    }

    /**
     * Assign a trainer for a specific session.
     * @param date The date of the session.
     * @param trainerId The ID of the trainer to be assigned.
     * @return True if the trainer is assigned successfully, otherwise false.
     */
    public boolean assignTrainer(String date, String trainerId) {
        // Add logic to assign a trainer
        return true;
    }

    /**
     * Replace the trainer for a specific session.
     * @param date The date of the session.
     * @param newTrainerId The ID of the new trainer.
     * @return True if the trainer is replaced successfully, otherwise false.
     */
    public boolean replaceTrainer(String date, String newTrainerId) {
        // Add logic to replace the trainer
        return true;
    }

    /**
     * Register a participant for a specific session.
     * @param date The date of the session.
     * @param participantId The ID of the participant to be registered.
     * @return True if the participant is registered successfully, otherwise false.
     */
    public boolean registerParticipant(String date, String participantId) {
        // Add logic to register a participant
        return true;
    }

    /**
     * Upload a document to the course.
     * @param documentName The name of the document to be uploaded.
     */
    public void uploadDocument(String documentName) {
        // Add logic to upload a document
    }

    /**
     * Delete a document from the course.
     * @param documentName The name of the document to be deleted.
     */
    public void deleteDocument(String documentName) {
        // Add logic to delete a document
    }
}

 class Sector {
    private String id;
    private List<String> courses;

    // Getter and Setter methods for all private properties

    /**
     * Add a course to the sector.
     * @param courseId The ID of the course to be added.
     * @return True if the course is added successfully, otherwise false.
     */
public Sector() {
    }
    public boolean addCourse(String courseId) {
        // Add logic to add a course
        return true;
    }

    /**
     * Remove a course from the sector.
     * @param courseId The ID of the course to be removed.
     * @return True if the course is removed successfully, otherwise false.
     */
    public boolean removeCourse(String courseId) {
        // Add logic to remove a course
        return true;
    }
}

 class Trainer {
    private String id;
    private List<String> sessions;

    // Getter and Setter methods for all private properties
public Trainer() {
    }
}

 class Participant {
    private String id;
    private List<String> sessions;

    // Getter and Setter methods for all private properties
public Participant() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 15:04:29
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
