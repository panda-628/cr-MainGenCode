import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    /**
     * Assigns a mailman to deliver a registered mail item to an inhabitant.
     * 
     * @param carrier   The mailman responsible for delivery.
     * @param addressee The inhabitant receiving the mail.
     * @param mail      The registered mail item to be delivered.
     * @return true if the assignment is successful, false otherwise.
     * @throws IllegalArgumentException if the mailman or inhabitant is not in the
     *                                  area.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mailmen.contains(carrier) || !inhabitants.contains(addressee)) {
            throw new IllegalArgumentException("Mailman or inhabitant does not belong to this area.");
        }
        if (mail.getCarrier() != null) {
            return false; // Mail is already assigned
        }
        mail.setCarrier(carrier);
        mail.setAddressee(addressee);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * 
     * @return A map of inhabitants to their assigned mailmen and mail items.
     */
    public Map<Inhabitant, Mailman> getAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                if (mail.getCarrier() != null) {
                    deliveries.put(inhabitant, mail.getCarrier());
                }
            }
        }
        return deliveries;
    }

    /**
     * Adds a new inhabitant to this geographical area.
     * 
     * @param newInhabitant The inhabitant to add.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false;
        }
        inhabitants.add(newInhabitant);
        return true;
    }

    /**
     * Removes an inhabitant from this geographical area.
     * 
     * @param inhabitantToRemove The inhabitant to remove.
     * @return true if the removal is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitantToRemove) {
        if (!inhabitants.contains(inhabitantToRemove)) {
            return false;
        }
        // Remove all registered mail assigned to this inhabitant
        for (RegisteredMail mail : inhabitantToRemove.listRegisteredMail()) {
            mail.setCarrier(null);
            mail.setAddressee(null);
        }
        inhabitants.remove(inhabitantToRemove);
        return true;
    }

    /**
     * Adds a new mailman to this geographical area.
     * 
     * @param newMailman The mailman to add.
     * @return true if the addition is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        return true;
    }

    /**
     * Removes a mailman from this geographical area.
     * 
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman      The mailman to take over deliveries.
     * @return true if the removal is successful, false otherwise.
     * @throws IllegalArgumentException if there are no remaining mailmen after
     *                                  removal.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(newMailman)) {
            return false;
        }
        if (mailmen.size() <= 1) {
            throw new IllegalArgumentException("Cannot remove the last mailman from the area.");
        }
        // Reassign deliveries
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                if (mail.getCarrier() == mailmanToRemove) {
                    mail.setCarrier(newMailman);
                }
            }
        }
        mailmen.remove(mailmanToRemove);
        return true;
    }

    // Getters and setters
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void setInhabitants(List<Inhabitant> inhabitants) {
        this.inhabitants = inhabitants;
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
class Inhabitant {
    private List<RegisteredMail> registeredMail = new ArrayList<>();

    /**
     * Lists all registered mail items directed to this inhabitant.
     * 
     * @return A list of registered mail items or null if none exist.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail.isEmpty() ? null : new ArrayList<>(registeredMail);
    }

    // Helper method to add registered mail
    public void addRegisteredMail(RegisteredMail mail) {
        registeredMail.add(mail);
    }

    // Helper method to remove registered mail
    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMail.remove(mail);
    }
}

/**
 * Abstract class representing registered mail.
 */
abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
class Letter extends RegisteredMail {
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
}

/**
 * Represents a mailman in a geographical area.
 */
class Mailman {
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 02:51:20
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_011205_qwen2.5-72b-
 * instruct\R150_Mailman_sample13\src\FJC.java:162: 错误: 类 RegisteredMail 是公共的,
 * 应在名为 RegisteredMail.java 的文件中声明
 * public abstract class RegisteredMail {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
/*=== COMPILE LOG ===
2025-07-02 15:37:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
