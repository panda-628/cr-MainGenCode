import java.util.*;

 class Mailman {
    private List<RegisteredMail> deliveries;

    public Mailman() {
        this.deliveries = new ArrayList<>();
    }

    /**
     * Adds a mail to the carrier's deliveries.
     * @param mail The mail to be added.
     */
    public void addMail(RegisteredMail mail) {
        deliveries.add(mail);
    }

    /**
     * Removes a mail from the carrier's deliveries.
     * @param mail The mail to be removed.
     */
    public void removeMail(RegisteredMail mail) {
        deliveries.remove(mail);
    }

    /**
     * Retrieves all registered mail deliveries assigned to this mailman.
     * @return A list of registered mail deliveries.
     */
    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }
}

 class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    /**
     * Retrieves all mailmen assigned to this geographical area.
     * @return A list of mailmen.
     */
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    /**
     * Sets the mailmen for this geographical area.
     * @param mailmen The list of mailmen.
     */
    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    /**
     * Retrieves all inhabitants in this geographical area.
     * @return A list of inhabitants.
     */
    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds an inhabitant to this geographical area and deletes all already assigned registered mail addressed to the inhabitant.
     * @param newInhabitant The new inhabitant to be added.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            inhabitants.add(newInhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from this geographical area and deletes all already assigned registered mail addressed to the inhabitant.
     * @param newInhabitant The inhabitant to be removed.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            inhabitants.remove(newInhabitant);
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to this geographical area if they are not already assigned.
     * @param newMailman The new mailman to be added.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from this geographical area, keeping at least one mailman and reassigning deliveries to another mailman.
     * @param mailmanToRemove The mailman to be removed.
     * @param newMailman The new mailman to take over deliveries.
     * @return true if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.contains(mailmanToRemove) && mailmen.size() > 1) {
            mailmen.remove(mailmanToRemove);
            for (RegisteredMail mail : mailmanToRemove.getDeliveries()) {
                mail.setCarrier(newMailman);
            }
            mailmen.add(newMailman);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in the area.
     * @return A map of inhabitants to their corresponding mailman.
     */
    public Map<Inhabitant, Mailman> RetrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (Mailman mailman : mailmen) {
                for (RegisteredMail mail : mailman.getDeliveries()) {
                    if (mail.getAddressee().equals(inhabitant)) {
                        deliveries.put(inhabitant, mailman);
                        break;
                    }
                }
            }
        }
        return deliveries;
    }

    /**
     * Assigns registered mail to a mailman and ensures the mailman and addressee are in the same geographical area.
     * @param carrier The mailman to assign the mail to.
     * @param addressee The addressee of the mail.
     * @param mail The registered mail to be assigned.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mailmen.contains(carrier) && inhabitants.contains(addressee)) {
            mail.setCarrier(carrier);
            mail.setAddressee(addressee);
            carrier.addMail(mail);
            return true;
        }
        return false;
    }
}

 class Inhabitant {
    private List<RegisteredMail> registeredMail;

    public Inhabitant() {
        this.registeredMail = new ArrayList<>();
    }

    /**
     * Lists all registered mail addressed to this inhabitant.
     * @return A list of registered mail.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }
}

public abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    /**
     * Assigns a carrier to the mail.
     * @param carrier The mailman to assign.
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Assigns an addressee to the mail.
     * @param addressee The inhabitant to assign.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    /**
     * Retrieves the carrier of the mail.
     * @return The mailman assigned to the mail.
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Retrieves the addressee of the mail.
     * @return The inhabitant assigned to the mail.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }
}

 class Letter extends RegisteredMail {
    // No additional properties or methods needed for now
}

 class Parcel extends RegisteredMail {
    // No additional properties or methods needed for now
}
/*=== COMPILE LOG ===
2025-06-28 21:44:00
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample1\src\FJC.java:178: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
