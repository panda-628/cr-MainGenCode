import java.util.ArrayList;
import java.util.List;

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private String areaId;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;

public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }
    public GeographicalArea(String areaId) {
        this.areaId = areaId;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }

    // Getters and Setters
    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void setInhabitants(List<Inhabitant> inhabitants) {
        this.inhabitants = inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    // Methods to manage inhabitants
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            inhabitant.setGeographicalArea(null);
            // Remove all assigned mail
            inhabitant.getMailItems().clear();
            return true;
        }
        return false;
    }

    // Methods to manage mailmen
    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailman) {
        if (mailmen.remove(mailman)) {
            mailman.setGeographicalArea(null);
            // Reassign all mail
            for (RegisteredMail mail : mailman.getMailItems()) {
                mail.setMailman(null);
            }
            return true;
        }
        return false;
    }

    // Methods to manage registered mail
    public boolean assignMail(RegisteredMail mail, Mailman mailman) {
        if (mail.getMailman() == null && mailman.getInhabitant().getGeographicalArea().equals(mail.getAddressee().getGeographicalArea())) {
            mail.setMailman(mailman);
            mailman.getMailItems().add(mail);
            return true;
        }
        return false;
    }

    public List<RegisteredMail> getMailDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            deliveries.addAll(mailman.getMailItems());
        }
        return deliveries;
    }
}

/**
 * Represents an inhabitant with an address and associated mail.
 */
 class Inhabitant {
    private String id;
    private String address;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> mailItems;

public Inhabitant() {
        this.mailItems = new ArrayList<>();
    }
    public Inhabitant(String id, String address) {
        this.id = id;
        this.address = address;
        this.mailItems = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getMailItems() {
        return mailItems;
    }

    public void setMailItems(List<RegisteredMail> mailItems) {
        this.mailItems = mailItems;
    }

    // Methods to manage mail items
    public void addMailItem(RegisteredMail mailItem) {
        mailItems.add(mailItem);
    }

    public void removeMailItem(RegisteredMail mailItem) {
        mailItems.remove(mailItem);
    }
}

/**
 * Represents a mailman who delivers mail to inhabitants.
 */
 class Mailman {
    private String id;
    private Inhabitant inhabitant;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> mailItems;

public Mailman() {
        this.mailItems = new ArrayList<>();
    }
    public Mailman(String id, Inhabitant inhabitant) {
        this.id = id;
        this.inhabitant = inhabitant;
        this.mailItems = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Inhabitant getInhabitant() {
        return inhabitant;
    }

    public void setInhabitant(Inhabitant inhabitant) {
        this.inhabitant = inhabitant;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getMailItems() {
        return mailItems;
    }

    public void setMailItems(List<RegisteredMail> mailItems) {
        this.mailItems = mailItems;
    }

    // Methods to manage mail items
    public void addMailItem(RegisteredMail mailItem) {
        mailItems.add(mailItem);
    }

    public void removeMailItem(RegisteredMail mailItem) {
        mailItems.remove(mailItem);
    }
}

/**
 * Represents a registered mail item (either a letter or a parcel).
 */
 class RegisteredMail {
    private String id;
    private Inhabitant addressee;
    private Mailman mailman;
    private String content;

public RegisteredMail() {
    }
    public RegisteredMail(String id, Inhabitant addressee, String content) {
        this.id = id;
        this.addressee = addressee;
        this.content = content;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:26:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
