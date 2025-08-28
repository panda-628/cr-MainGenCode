import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private Map<Mailman, List<RegisteredMail>> deliveries = new HashMap<>();

    /**
     * Retrieves all mailmen assigned to this geographical area.
     * @return List of Mailman
     */
    public List<Mailman> getMailmen() {
        return mailmen;
    }

    /**
     * Retrieves all deliveries in this geographical area.
     * @return Map of Mailman to List of RegisteredMail
     */
    public Map<Mailman, List<RegisteredMail>> getAllDeliveries() {
        return deliveries;
    }

    /**
     * Sets the mailmen assigned to this geographical area.
     * @param mailmen List of Mailman
     */
    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    /**
     * Retrieves all inhabitants in this geographical area.
     * @return List of Inhabitant
     */
    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    /**
     * Adds a new inhabitant to the geographical area.
     * @param newInhabitant Inhabitant to add
     * @return true if the inhabitant was added successfully, false otherwise
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        return inhabitants.add(newInhabitant);
    }

    /**
     * Removes an inhabitant from the geographical area.
     * @param newInhabitant Inhabitant to remove
     * @return true if the inhabitant was removed successfully, false otherwise
     */
    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.remove(newInhabitant)) {
            deliveries.values().forEach(list -> list.removeIf(mail -> mail.getAddressee() == newInhabitant));
            return true;
        }
        return false;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param newMailman Mailman to add
     * @return true if the mailman was added successfully, false otherwise
     */
    public boolean addMailman(Mailman newMailman) {
        if (mailmen.size() == 0) {
            mailmen.add(newMailman);
            deliveries.put(newMailman, new ArrayList<>());
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman and assigns all of their deliveries to another mailman.
     * @param mailmanToRemove Mailman to remove
     * @param newMailman Mailman to take over deliveries
     * @return true if the mailman was removed successfully, false otherwise
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.remove(mailmanToRemove)) {
            deliveries.get(mailmanToRemove).forEach(mail -> mail.setCarrier(newMailman));
            deliveries.get(mailmanToRemove).forEach(mail -> newMailman.getCarrierDeliveries().add(mail));
            deliveries.remove(mailmanToRemove);
            return true;
        }
        return false;
    }

    /**
     * Assigns a registered mail item to a mailman.
     * @param carrier Mailman who will carry the mail
     * @param addressee Inhabitant the mail is intended for
     * @param mail RegisteredMail to assign
     * @return true if the assignment is successful, false otherwise
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (carrier.getGeographicalArea() == addressee.getGeographicalArea() && mail.getCarrier() == null) {
            carrier.getCarrierDeliveries().add(mail);
            deliveries.get(carrier).add(mail);
            mail.setCarrier(carrier);
            mail.setAddressee(addressee);
            return true;
        }
        return false;
    }
}

/**
 * Represents a mailman assigned to a geographical area.
 */
 class Mailman {
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> carrierDeliveries = new ArrayList<>();

    public Mailman(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Retrieves the geographical area this mailman is assigned to.
     * @return GeographicalArea
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    /**
     * Retrieves the list of mail items the mailman is carrying.
     * @return List of RegisteredMail
     */
    public List<RegisteredMail> getCarrierDeliveries() {
        return carrierDeliveries;
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
 class Inhabitant {
    private List<RegisteredMail> registeredMail = new ArrayList<>();

    /**
     * Retrieves the list of registered mail directed to this inhabitant.
     * @return List of RegisteredMail
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }
}

/**
 * Abstract class representing a registered mail item.
 */
abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    /**
     * Retrieves the mailman who carried the mail.
     * @return Mailman
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the mailman who carried the mail.
     * @param carrier Mailman
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Retrieves the inhabitant the mail is intended for.
     * @return Inhabitant
     */
    public Inhabitant getAddressee() {
        return addressee;
    }

    /**
     * Sets the inhabitant the mail is intended for.
     * @param addressee Inhabitant
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }
}

/**
 * Represents a letter as a type of registered mail.
 */
class Letter extends RegisteredMail {}

/**
 * Represents a parcel as a type of registered mail.
 */
class Parcel extends RegisteredMail {}
/*=== COMPILE LOG ===
2025-06-28 21:43:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample5\src\FJC.java:106: 错误: 找不到符号
        if (carrier.getGeographicalArea() == addressee.getGeographicalArea() && mail.getCarrier() == null) {
                                                      ^
  符号:   方法 getGeographicalArea()
  位置: 类型为Inhabitant的变量 addressee
1 个错误
=== END COMPILE LOG ===*/
