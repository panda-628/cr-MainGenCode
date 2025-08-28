import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Mailman {
    private List<RegisteredMail> deliveries = new ArrayList<>();
    private GeographicalArea area;

    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }
}

class Inhabitant {
    private List<RegisteredMail> registeredMails = new ArrayList<>();
    private GeographicalArea area;

    public List<RegisteredMail> listRegisteredMail() {
        return registeredMails;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    /**
     * Lists all registered mail items directed to this inhabitant.
     * @return A list of mail items, or null if none exist.
     */
    public List<RegisteredMail> listMailDirectedToInhabitant() {
        List<RegisteredMail> mails = new ArrayList<>(registeredMails);
        return mails.isEmpty() ? null : mails;
    }
}

abstract class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman newCarrier) {
        if (carrier != null) {
            carrier.getDeliveries().remove(this);
        }
        carrier = newCarrier;
        if (newCarrier != null) {
            newCarrier.getDeliveries().add(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant newAddressee) {
        if (addressee != null) {
            addressee.listRegisteredMail().remove(this);
        }
        addressee = newAddressee;
        if (newAddressee != null) {
            newAddressee.listRegisteredMail().add(this);
        }
    }
}

class Letter extends RegisteredMail {}

class Parcel extends RegisteredMail {}

 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public void setMailmen(List<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        if (inhabitants.contains(newInhabitant)) {
            return false;
        }
        inhabitants.add(newInhabitant);
        newInhabitant.setArea(this);
        return true;
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.remove(inhabitant)) {
            return false;
        }
        inhabitant.setArea(null);

        List<RegisteredMail> mails = new ArrayList<>(inhabitant.listRegisteredMail());
        for (RegisteredMail mail : mails) {
            if (mail.getCarrier() != null) {
                mail.getCarrier().getDeliveries().remove(mail);
                mail.setCarrier(null);
            }
            mail.setAddressee(null);
        }
        return true;
    }

    public boolean addMailman(Mailman newMailman) {
        if (mailmen.contains(newMailman)) {
            return false;
        }
        mailmen.add(newMailman);
        newMailman.setArea(this);
        return true;
    }

    public boolean removeMailman(Mailman mailman) {
        if (!mailmen.remove(mailman)) {
            return false;
        }
        mailman.setArea(null);

        List<RegisteredMail> deliveries = new ArrayList<>(mailman.getDeliveries());
        List<Mailman> otherMailmen = new ArrayList<>(mailmen);
        for (RegisteredMail mail : deliveries) {
            if (!otherMailmen.isEmpty()) {
                mail.setCarrier(otherMailmen.get(0));
            } else {
                mail.setCarrier(null);
            }
        }
        return true;
    }

    public Map<Inhabitant, Mailman> RetrieveAllDeliveries() {
        Map<Inhabitant, Mailman> map = new HashMap<>();
        for (Inhabitant inhabitant : inhabitants) {
            for (RegisteredMail mail : inhabitant.listRegisteredMail()) {
                map.put(inhabitant, mail.getCarrier());
            }
        }
        return map;
    }

    public Boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee) {
        return mailmen.contains(carrier) && inhabitants.contains(addressee);
    }

    /**
     * Retrieves all registered mail deliveries for this geographical area.
     * @return A list of all registered mail items in the area.
     */
    public List<RegisteredMail> getAllDeliveries() {
        List<RegisteredMail> deliveries = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            deliveries.addAll(inhabitant.listRegisteredMail());
        }
        return deliveries;
    }

    /**
     * Lists all registered mail items directed to the specified inhabitant.
     * @param inhabitant The addressee to filter mail items.
     * @return A list of mail items addressed to the inhabitant, or null if none exist.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return null;
        }
        List<RegisteredMail> mails = inhabitant.listRegisteredMail();
        return mails.isEmpty() ? null : new ArrayList<>(mails);
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:23:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
