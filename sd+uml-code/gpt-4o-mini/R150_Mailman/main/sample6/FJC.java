import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Mailman class representing a mail carrier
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

// Inhabitant class representing a person receiving mail
class Inhabitant {
    private String name;
    private GeographicalArea area;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    public Inhabitant(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
        area.addInhabitant(this);
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public List<RegisteredMail> listRegisteredMail() {
        return registeredMails;
    }

    public void addRegisteredMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }

    public void removeRegisteredMail(RegisteredMail mail) {
        registeredMails.remove(mail);
    }
}

// Abstract class representing registered mail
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

// Letter class extending RegisteredMail
class Letter extends RegisteredMail {
    // Additional properties can be added here
}

// Parcel class extending RegisteredMail
class Parcel extends RegisteredMail {
    // Additional properties can be added here
}

// GeographicalArea class representing the area where inhabitants live and mailmen operate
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

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            // Remove all registered mail assigned to this inhabitant
            for (Mailman mailman : mailmen) {
                mailman.getArea().removeMailForInhabitant(inhabitant);
            }
            return true;
        }
        return false;
    }

    public boolean addMailman(Mailman newMailman) {
        if (!mailmen.contains(newMailman)) {
            mailmen.add(newMailman);
            newMailman.setArea(this);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailmanToRemove)) {
            // Reassign all mail to the new mailman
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
        return false;
    }

    public Map<Inhabitant, Mailman> RetrieveAllDeliveries() {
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

    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && mail.getAddressee() == addressee && carrier.getArea() == this) {
            mail.setCarrier(carrier);
            return true;
        }
        return false;
    }

    public void removeMailForInhabitant(Inhabitant inhabitant) {
        for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
            if (mail.getCarrier() != null) {
                mail.setCarrier(null); // Detach carrier
            }
        }
    }

    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> allDeliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            allDeliveries.addAll(inhabitant.listRegisteredMail());
        }
        return allDeliveries;
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:15:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
