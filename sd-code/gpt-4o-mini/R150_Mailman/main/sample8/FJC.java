import java.util.ArrayList;
import java.util.List;

// Class representing a geographical area
class GeographicArea {
    private String name;

public GeographicArea() {
    }
    public GeographicArea(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Class representing a mailman
class Mailman {
    private String name;
    private GeographicArea area;
    private List<RegisteredMail> deliveredMails;

public Mailman() {
        this.deliveredMails = new ArrayList<>();
    }
    public Mailman(String name, GeographicArea area) {
        this.name = name;
        this.area = area;
        this.deliveredMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public GeographicArea getArea() {
        return area;
    }

    public List<RegisteredMail> getDeliveredMails() {
        return deliveredMails;
    }

    public boolean assignMail(RegisteredMail mail) {
        if(mail.getMailman() == null && mail.getInhabitant().getArea().equals(this.area)) {
            mail.setMailman(this);
            deliveredMails.add(mail);
            return true;
        }
        return false;
    }
}

// Class representing an inhabitant
class Inhabitant {
    private String name;
    private GeographicArea area;
    private List<RegisteredMail> registeredMails;

public Inhabitant() {
        this.registeredMails = new ArrayList<>();
    }
    public Inhabitant(String name, GeographicArea area) {
        this.name = name;
        this.area = area;
        this.registeredMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public GeographicArea getArea() {
        return area;
    }

    public List<RegisteredMail> getRegisteredMails() {
        return registeredMails;
    }

    public void addMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }

    public void removeMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }
}

// Abstract class for registered mail
abstract class RegisteredMail {
    private Inhabitant inhabitant;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(Inhabitant inhabitant) {
        this.inhabitant = inhabitant;
        inhabitant.addMail(this);
    }

    public Inhabitant getInhabitant() {
        return inhabitant;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }
}

// Class representing a letter
class Letter extends RegisteredMail {
    private String content;

public Letter() {
    }
    public Letter(Inhabitant inhabitant, String content) {
        super(inhabitant);
        this.content = content;
    }
}

// Class representing a parcel
class Parcel extends RegisteredMail {
    private double weight;

public Parcel() {
    }
    public Parcel(Inhabitant inhabitant, double weight) {
        super(inhabitant);
        this.weight = weight;
    }
}

// Class to manage the overall delivery system
class DeliverySystem {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    public DeliverySystem() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    /**
     * Assign a mailman to deliver a registered inhabitant's mail item.
     * @param mail The registered mail item to assign.
     * @param mailman The mailman to assign to the mail item.
     * @return true if the assignment is successful; false otherwise.
     */
    public boolean assignMailToMailman(RegisteredMail mail, Mailman mailman) {
        if (mail.getInhabitant().getArea().equals(mailman.getArea())) {
            return mailman.assignMail(mail);
        }
        return false;
    }
    
    /**
     * Retrieve all registered mail deliveries for a given geographical area.
     * @param area The geographical area to filter deliveries.
     * @return A list of registered mail items in the specified area.
     */
    public List<RegisteredMail> retrieveDeliveriesByArea(GeographicArea area) {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            if (mailman.getArea().equals(area)) {
                deliveries.addAll(mailman.getDeliveredMails());
            }
        }
        return deliveries.isEmpty() ? new ArrayList<>() : deliveries;
    }

    /**
     * Add a new inhabitant to a geographical area.
     * @param inhabitant The new inhabitant to add.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            return true;
        }
        return false;
    }

    /**
     * Remove an inhabitant from the geographical area.
     * @param inhabitant The inhabitant to remove.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if(inhabitants.remove(inhabitant)) {
            // Remove any registered mail for this inhabitant
            for(RegisteredMail mail : inhabitant.getRegisteredMails()) {
                if(mail.getMailman() != null) {
                    mail.getMailman().getDeliveredMails().remove(mail);
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Add a mailman to the delivery system.
     * @param mailman The mailman to add.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            return true;
        }
        return false;
    }

    /**
     * Remove a mailman from the delivery system.
     * @param mailman The mailman to remove.
     * @param newMailman The new mailman to take over deliveries.
     * @return true if the operation is successful; false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailman)) {
            for (RegisteredMail mail : mailman.getDeliveredMails()) {
                newMailman.assignMail(mail);
            }
            mailmen.remove(mailman);
            return true;
        }
        return false;
    }

    /**
     * List all registered mail items directed to a specified inhabitant.
     * @param inhabitant The inhabitant to check for registered mail.
     * @return A list of registered mail items for the specified inhabitant, or null if none exist.
     */
    public List<RegisteredMail> listRegisteredMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> mails = inhabitant.getRegisteredMails();
        return mails.isEmpty() ? null : mails;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:23:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
