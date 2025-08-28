import java.util.*;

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

class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<RegisteredMail> deliveries = new ArrayList<>();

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
            // Remove all mail assigned to this inhabitant
            deliveries.removeIf(mail -> mail.getAddressee() == newInhabitant && mail.getCarrier() != null);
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
        if (mailmen.size() <= 1) {
            return false; // Must retain at least one mailman
        }
        if (mailmen.remove(mailmanToRemove)) {
            // Reassign deliveries to the new mailman
            for (RegisteredMail mail : deliveries) {
                if (mail.getCarrier() == mailmanToRemove) {
                    mail.setCarrier(newMailman);
                }
            }
            return true;
        }
        return false;
    }

    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() == null && mailmen.contains(carrier) && inhabitants.contains(addressee)) {
            mail.setCarrier(carrier);
            mail.setAddressee(addressee);
            deliveries.add(mail);
            return true;
        }
        return false;
    }

    public List<RegisteredMail> getAllDeliveries() {
        return new ArrayList<>(deliveries);
    }

    public Map<Inhabitant, Mailman> RetrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveryMap = new HashMap<>();
        for (RegisteredMail mail : deliveries) {
            deliveryMap.put(mail.getAddressee(), mail.getCarrier());
        }
        return deliveryMap;
    }
}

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

class Letter extends RegisteredMail {
    // Additional properties specific to Letter could be added here
}

class Parcel extends RegisteredMail {
    // Additional properties specific to Parcel could be added here
}

class Inhabitant {
    private String name;
    private List<RegisteredMail> registeredMails = new ArrayList<>();

    public Inhabitant(String name) {
        this.name = name;
    }

    public List<RegisteredMail> listRegisteredMail() {
        return new ArrayList<>(registeredMails);
    }

    public void addRegisteredMail(RegisteredMail mail) {
        registeredMails.add(mail);
    }
}
/*=== COMPILE LOG ===
2025-06-30 15:10:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
