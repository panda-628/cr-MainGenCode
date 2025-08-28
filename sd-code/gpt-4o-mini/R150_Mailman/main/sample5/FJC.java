import java.util.ArrayList;
import java.util.List;

// Class representing a geographical area
class GeographicalArea {
    private String name;
    private List<Inhabitant> inhabitants;
    private List<Mailman> mailmen;

public GeographicalArea() {
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.inhabitants = new ArrayList<>();
        this.mailmen = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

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
            return true;
        }
        return false;
    }

    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.setGeographicalArea(this);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailman)) {
            for (RegisteredMail mail : mailman.getAssignedMails()) {
                mail.setMailman(newMailman);
                newMailman.addMail(mail);
            }
            mailmen.remove(mailman);
            mailman.setGeographicalArea(null);
            return true;
        }
        return false;
    }

    public List<RegisteredMail> getRegisteredMails() {
        List<RegisteredMail> allMails = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            allMails.addAll(mailman.getAssignedMails());
        }
        return allMails;
    }
}

// Class representing an inhabitant
class Inhabitant {
    private String name;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> receivedMails;

public Inhabitant() {
        this.receivedMails = new ArrayList<>();
    }
    public Inhabitant(String name) {
        this.name = name;
        this.receivedMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getReceivedMails() {
        return receivedMails;
    }
}

// Class representing a mailman
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> assignedMails;

public Mailman() {
        this.assignedMails = new ArrayList<>();
    }
    public Mailman(String name) {
        this.name = name;
        this.assignedMails = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public List<RegisteredMail> getAssignedMails() {
        return assignedMails;
    }

    public void addMail(RegisteredMail mail) {
        if (!assignedMails.contains(mail)) {
            assignedMails.add(mail);
            mail.setMailman(this);
        }
    }

    public void removeMail(RegisteredMail mail) {
        if (assignedMails.remove(mail)) {
            mail.setMailman(null);
        }
    }
}

// Abstract class for registered mail
abstract class RegisteredMail {
    protected Inhabitant addressee;
    protected Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(Inhabitant addressee) {
        this.addressee = addressee;
        if(addressee != null) {
            addressee.getReceivedMails().add(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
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
public Letter() {
    }
    public Letter(Inhabitant addressee) {
        super(addressee);
    }
}

// Class representing a parcel
class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(Inhabitant addressee) {
        super(addressee);
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:30:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
