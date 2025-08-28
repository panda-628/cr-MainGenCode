import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a mailman responsible for delivering registered mail in a geographical area.
 */
class Mailman {
    private String name;
    private GeographicalArea area;

    public Mailman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public GeographicalArea getArea() {
        return area;
    }
}

/**
 * Represents a geographical area that contains inhabitants and mailmen.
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

    /**
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the inhabitant was added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            inhabitants.add(newInhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from the geographical area and deletes their registered mail.
     * @param newInhabitant The inhabitant to remove.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.remove(newInhabitant)) {
            // Remove mail associated with the inhabitant
            for (Mailman mailman : mailmen) {
                mailman.getArea().getAllDeliveries().removeIf(mail -> mail.getAddressee() == newInhabitant);
            }
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param newMailman The mailman to add.
     * @return true if the mailman was added successfully, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            newMailman.setArea(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from the geographical area.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The mailman to take over deliveries.
     * @return true if the operation was successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() <= 1) {
            return false; // Cannot remove the last mailman
        }
        if (mailmen.contains(mailmanToRemove) && mailmen.contains(newMailman)) {
            mailmen.remove(mailmanToRemove);
            // Reassign deliveries
            for (RegisteredMail mail : getAllDeliveries()) {
                if (mail.getCarrier() == mailmanToRemove) {
                    mail.setCarrier(newMailman);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries in the geographical area.
     * @return A list of registered mail.
     */
    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            deliveries.addAll(inhabitant.listRegisteredMail());
        }
        return deliveries;
    }

    /**
     * Assigns a registered mail item to a mailman for delivery.
     * @param carrier The mailman who will deliver the mail.
     * @param addressee The inhabitant to whom the mail is addressed.
     * @param mail The mail item to be delivered.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && mail.getAddressee() == addressee && mail.getAddressee().getArea() == this) {
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }
}

/**
 * Represents an inhabitant who can receive registered mail.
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

    /**
     * Lists all registered mail directed to this inhabitant.
     * @return A list of registered mail items.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMailList;
    }

    /**
     * Adds a registered mail item to this inhabitant.
     * @param mail The registered mail item to add.
     */
    public void addRegisteredMail(RegisteredMail mail) {
        registeredMailList.add(mail);
        mail.setAddressee(this);
    }

    /**
     * Removes a registered mail item from this inhabitant.
     * @param mail The registered mail item to remove.
     */
    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMailList.remove(mail);
        mail.setAddressee(null);
    }
}

/**
 * Represents a registered mail item.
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
 * Represents a letter which is a type of registered mail.
 */
class Letter extends RegisteredMail {
    // Additional properties for Letter can be added here
}

/**
 * Represents a parcel which is a type of registered mail.
 */
class Parcel extends RegisteredMail {
    // Additional properties for Parcel can be added here
}
/*=== COMPILE LOG ===
2025-06-30 14:51:19
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R150_Mailman_sample9\src\FJC.java:131: 错误: 找不到符号
        if (mail.getCarrier() == null && mail.getAddressee() == addressee && mail.getAddressee().getArea() == this) {
                                                                                                ^
  符号:   方法 getArea()
  位置: 类 Inhabitant
1 个错误
=== END COMPILE LOG ===*/
