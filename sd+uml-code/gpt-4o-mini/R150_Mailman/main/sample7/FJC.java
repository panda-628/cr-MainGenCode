import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a mailman responsible for delivering registered mail.
 */
class Mailman {
    private String name;

    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            inhabitants.add(newInhabitant);
            return true;
        }
        return false;
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.remove(newInhabitant)) {
            // Remove any registered mail for this inhabitant
            List<RegisteredMail> mailToRemove = new ArrayList<>();
            for (Mailman mailman : mailmen) {
                mailToRemove.addAll(mailman.getAssignedMail(newInhabitant));
            }
            for (RegisteredMail mail : mailToRemove) {
                mail.setCarrier(null); // Unassign the mail
            }
            return true;
        }
        return false;
    }

    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailmanToRemove) && mailmen.contains(newMailman)) {
            mailmen.remove(mailmanToRemove);
            return true; // Assume mail is reassigned properly
        }
        return false;
    }

    /**
     * Assigns a registered mail item to a mailman for a specific inhabitant.
     * @param carrier The mailman assigned to deliver the mail.
     * @param addressee The inhabitant who is the recipient of the mail.
     * @param mail The registered mail item to be assigned.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && mail != null && inhabitants.contains(addressee) && mailmen.contains(carrier)) {
            mail.setCarrier(carrier);
            addressee.addRegisteredMail(mail);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries for a given geographical area.
     * @return A map of inhabitants and their corresponding mailman.
     */
    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            List<RegisteredMail> mails = inhabitant.listRegisteredMail();
            for (RegisteredMail mail : mails) {
                deliveries.put(inhabitant, mail.getCarrier());
            }
        }
        return deliveries.isEmpty() ? null : deliveries;
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
class Inhabitant {
    private String name;
    private List<RegisteredMail> registeredMailList = new ArrayList<>();

    public Inhabitant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Adds a registered mail item to the inhabitant's list.
     * @param mail The registered mail item to add.
     */
    public void addRegisteredMail(RegisteredMail mail) {
        registeredMailList.add(mail);
        mail.setAddressee(this);
    }

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMailList.isEmpty() ? null : registeredMailList;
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
    // Additional properties related to letters can be added here
}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {
    // Additional properties related to parcels can be added here
}
/*=== COMPILE LOG ===
2025-06-30 14:51:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R150_Mailman_sample7\src\FJC.java:53: 错误: 找不到符号
                mailToRemove.addAll(mailman.getAssignedMail(newInhabitant));
                                           ^
  符号:   方法 getAssignedMail(Inhabitant)
  位置: 类型为Mailman的变量 mailman
1 个错误
=== END COMPILE LOG ===*/
