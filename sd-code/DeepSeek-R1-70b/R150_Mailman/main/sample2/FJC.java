import java.util.ArrayList;
import java.util.List;

// Enum for MailItem type
class MailItem {
    protected Inhabitant addressee;
    protected Delivery delivery;
    private final MailType type;

 enum MailType {
        LETTER, PARCEL
    }

public MailItem() {
        this.delivery = null;
    }
    public MailItem(Inhabitant addressee, MailType type) {
        this.addressee = addressee;
        this.type = type;
        this.delivery = null;
        if (addressee.getArea() != null) {
            addressee.getArea().addMailItem(this);
        }
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Delivery getDelivery() {
        return delivery;
    }

    public void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }

    public MailType getType() {
        return type;
    }
}

class Letter extends MailItem {
public Letter() {
    }
    public Letter(Inhabitant addressee) {
        super(addressee, MailType.LETTER);
    }
}

class Parcel extends MailItem {
public Parcel() {
    }
    public Parcel(Inhabitant addressee) {
        super(addressee, MailType.PARCEL);
    }
}

class Delivery {
    private Mailman mailman;
    private MailItem mailItem;

public Delivery() {
    }
    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    public MailItem getMailItem() {
        return mailItem;
    }

    public void setMailItem(MailItem mailItem) {
        this.mailItem = mailItem;
    }
}

class Inhabitant {
    private String name;
    private GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }
}

class Mailman {
    private String name;
    private GeographicalArea area;

public Mailman() {
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }
}

class GeographicalArea {
    private String name;
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Delivery> deliveries = new ArrayList<>();
    private List<MailItem> mailItems = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String name) {
        this.name = name;
    }

    public boolean assignMailItem(Mailman mailman, MailItem mailItem) {
        if (mailman == null || mailItem == null) {
            throw new IllegalArgumentException("Mailman and MailItem cannot be null.");
        }
        if (!this.mailmen.contains(mailman)) {
            return false;
        }
        Inhabitant addressee = mailItem.getAddressee();
        if (!this.inhabitants.contains(addressee)) {
            return false;
        }
        if (mailItem.getDelivery() != null) {
            return false;
        }
        Delivery delivery = new Delivery();
        delivery.setMailman(mailman);
        delivery.setMailItem(mailItem);
        this.deliveries.add(delivery);
        mailItem.setDelivery(delivery);
        return true;
    }

    public List<Delivery> getDeliveries() {
        return new ArrayList<>(deliveries);
    }

    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            inhabitant.setArea(this);
            return true;
        }
        return false;
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        List<Delivery> toRemove = new ArrayList<>();
        for (Delivery delivery : deliveries) {
            if (delivery.getMailItem().getAddressee().equals(inhabitant)) {
                toRemove.add(delivery);
            }
        }
        deliveries.removeAll(toRemove);
        for (Delivery delivery : toRemove) {
            MailItem mailItem = delivery.getMailItem();
            mailItem.setDelivery(null);
        }
        return true;
    }

    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            mailman.setArea(this);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacementMailman) {
        if (mailmen.size() <= 1) {
            return false;
        }
        if (!mailmen.contains(mailmanToRemove)) {
            return false;
        }
        if (!mailmen.contains(replacementMailman) || replacementMailman == mailmanToRemove) {
            return false;
        }
        for (Delivery delivery : deliveries) {
            if (delivery.getMailman().equals(mailmanToRemove)) {
                delivery.setMailman(replacementMailman);
            }
        }
        mailmen.remove(mailmanToRemove);
        return true;
    }

    public List<MailItem> getMailItemsForInhabitant(Inhabitant inhabitant) {
        List<MailItem> result = new ArrayList<>();
        for (MailItem mailItem : mailItems) {
            if (mailItem.getAddressee().equals(inhabitant)) {
                result.add(mailItem);
            }
        }
        return result.isEmpty() ? null : result;
    }

    void addMailItem(MailItem mailItem) {
        this.mailItems.add(mailItem);
    }

    // Getters for testing purposes
    public List<Mailman> getMailmen() {
        return new ArrayList<>(mailmen);
    }

    public List<Inhabitant> getInhabitants() {
        return new ArrayList<>(inhabitants);
    }

    public List<MailItem> getMailItems() {
        return new ArrayList<>(mailItems);
    }
}
/*=== COMPILE LOG ===
2025-06-29 21:06:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
