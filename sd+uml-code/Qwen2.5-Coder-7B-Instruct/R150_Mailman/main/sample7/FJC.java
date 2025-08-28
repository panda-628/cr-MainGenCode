import java.util.*;

/**
 * Represents a geographical area with inhabitants, mailmen, and registered mail.
 */
 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    /**
     * Adds a mailman to the geographical area.
     * @param newMailman The mailman to add.
     * @return true if the mailman is added successfully, false otherwise.
     */
    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            return true;
        }
        return false;
    }

    /**
     * Removes a mailman from the geographical area by reassigning all mail to a new mailman.
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The new mailman to take over deliveries.
     * @return true if the mailman is removed successfully, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.contains(mailmanToRemove) && !mailmen.contains(newMailman)) {
            List<RegisteredMail> mailToRemove = new ArrayList<>();
            for (RegisteredMail mail : getAllDeliveries()) {
                if (mail.getCarrier() == mailmanToRemove) {
                    mailToRemove.add(mail);
                    mail.setCarrier(newMailman);
                }
            }
            mailToRemove.forEach(mail -> mail.setCarrier(null));
            mailmen.remove(mailmanToRemove);
            addMailman(newMailman);
            return true;
        }
        return false;
    }

    /**
     * Assigns a registered mail item to a mailman.
     * @param carrier The mailman who will deliver the mail.
     * @param addressee The inhabitant who is the addressee of the mail.
     * @param mail The registered mail item to assign.
     * @return true if the assignment is successful, false otherwise.
     */
    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (!mail.getCarrier() && mail.getAddressee() == addressee) {
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all registered mail deliveries along with the responsible mailman and addressees.
     * @return A list of registered mail deliveries.
     */
    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> allDeliveries = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.getDeliveredMails()) {
                allDeliveries.add(mail);
            }
        }
        return allDeliveries;
    }

    /**
     * Adds an inhabitant to the geographical area.
     * @param newInhabitant The inhabitant to add.
     * @return true if the inhabitant is added successfully, false otherwise.
     */
    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (!inhabitants.contains(newInhabitant)) {
            inhabitants.add(newInhabitant);
            return true;
        }
        return false;
    }

    /**
     * Removes an inhabitant from the geographical area and deletes any registered mail.
     * @param inhabitant The inhabitant to remove.
     * @return true if the inhabitant is removed successfully, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            inhabitants.remove(inhabitant);
            Iterator<RegisteredMail> iterator = getAllDeliveries().iterator();
            while (iterator.hasNext()) {
                RegisteredMail mail = iterator.next();
                if (mail.getAddressee() == inhabitant) {
                    iterator.remove();
                    mail.setCarrier(null);
                }
            }
            return true;
        }
        return false;
    }
}

/**
 * Represents a registered mail item with a carrier and an addressee.
 */
public abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    /**
     * Sets the mailman who will deliver the mail.
     * @param carrier The mailman who will deliver the mail.
     */
    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }

    /**
     * Returns the mailman who will deliver the mail.
     * @return The mailman who will deliver the mail.
     */
    public Mailman getCarrier() {
        return carrier;
    }

    /**
     * Sets the inhabitant who is the addressee of the mail.
     * @param addressee The inhabitant who is the addressee of the mail.
     */
    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    /**
     * Returns the inhabitant who is the addressee of the mail.
     * @return The inhabitant who is the addressee of the mail.
     */
    public Inhabitant getAddressee() {
        return addressee;
    }
}

/**
 * Represents a mailman who delivers registered mail.
 */
 class Mailman {
    private List<RegisteredMail> deliveredMails = new ArrayList<>();

    /**
     * Returns the list of mail items delivered by this mailman.
     * @return The list of mail items delivered by this mailman.
     */
    public List<RegisteredMail> getDeliveredMails() {
        return deliveredMails;
    }
}

/**
 * Represents an inhabitant with a list of registered mail.
 */
 class Inhabitant {
    private List<RegisteredMail> registeredMail = new ArrayList<>();

    /**
     * Returns the list of registered mail for this inhabitant.
     * @return The list of registered mail for this inhabitant.
     */
    public List<RegisteredMail> listRegisteredMail() {
        return registeredMail;
    }
}
/*=== COMPILE LOG ===
2025-06-28 21:43:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:113: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:54: 错误: 一元运算符 '!' 的操作数类型Mailman错误
        if (!mail.getCarrier() && mail.getAddressee() == addressee) {
            ^
2 个错误
=== END COMPILE LOG ===*/
