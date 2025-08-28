import java.util.*;

/**
 * Represents a geographical area with mailmen and inhabitants.
 */
 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    /**
     * Retrieves the list of mailmen.
     * @return List of mailmen.
     */
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    /**
     * Retrieves all registered mail deliveries.
     * @return List of registered mail deliveries.
     */
    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> allDeliveries = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            allDeliveries.addAll(mailman.getDeliveries());
        }
        return allDeliveries;
    }

    /**
     * Sets the list of mailmen.
     * @param mailmen List of mailmen.
     */
    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    /**
     * Retrieves the list of inhabitants.
     * @return List of inhabitants.
     */
    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant The new inhabitant to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        return inhabitants.add(newInhabitant);
    }

    /**
     * Removes an inhabitant from the geographical area and deletes all assigned registered mail.
     * @param newInhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        boolean removed = inhabitants.remove(newInhabitant);
        if (removed) {
            newInhabitant.listRegisteredMail().clear();
        }
        return removed;
    }

    /**
     * Adds a new mailman to the geographical area.
     * @param newMailman The new mailman to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        return mailmen.add(newMailman);
    }

    /**
     * Removes a mailman and reassigns all its deliveries to another mailman.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The new mailman to take over deliveries.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmanToRemove.getDeliveries().isEmpty()) {
            mailmen.remove(mailmanToRemove);
            mailmen.add(newMailman);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for a given geographical area.
     * @return Map of inhabitants and their corresponding mailmen.
     */
    public Map<Inhabitant, Mailman> RetrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.getDeliveries()) {
                deliveries.put(mail.getAddressee(), mailman);
            }
        }
        return deliveries;
    }

    /**
     * Assigns a specific mailman to deliver a registered inhabitant's mail item.
     * @param carrier The mailman to deliver the mail.
     * @param addressee The addressee of the mail.
     * @param mail The mail to deliver.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!inhabitants.contains(addressee) || carrier.getDeliveries().contains(mail)) {
            return false;
        }
        carrier.deliverMail(mail);
        return true;
    }
}

/**
 * Represents an inhabitant with registered mail items.
 */
 class Inhabitant {
    private List<RegisteredMail> registeredMail = new ArrayList<>();

    /**
     * Retrieves all registered mail items directed to this inhabitant.
     * @return List of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }
}

/**
 * Represents a registered mail item.
 */
abstract public class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    /**
     * Retrieves the mailman assigned to this mail.
     * @return The mailman assigned to this mail.
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the mailman assigned to this mail.
     * @param carrier The mailman to assign to this mail.
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Retrieves the inhabitant to whom this mail is addressed.
     * @return The inhabitant to whom this mail is addressed.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the inhabitant to whom this mail is addressed.
     * @param addressee The inhabitant to whom this mail is addressed.
     */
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
 * Represents a mailman who delivers registered mail.
 */
 class Mailman {
    private List<RegisteredMail> deliveries = new ArrayList<>();

    /**
     * Retrieves the list of deliveries.
     * @return List of deliveries.
     */
    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }

    /**
     * Delivers a registered mail item.
     * @param mail The mail to deliver.
     */
    public void deliverMail(RegisteredMail mail) {
        deliveries.add(mail);
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:43:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample9\src\FJC.java:140: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
abstract public class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
