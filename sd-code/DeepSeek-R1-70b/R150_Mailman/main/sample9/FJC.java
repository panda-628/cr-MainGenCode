import java.util.ArrayList;
import java.util.List;

class GeographicalArea {
    private String name;
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;
    private List<Mail> deliveries;

public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
        this.deliveries = new ArrayList<>();
    }
    public GeographicalArea(String name) {
        this.name = name;
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
        this.deliveries = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public List<Mail> getDeliveries() {
        return deliveries;
    }
}

class Mailman {
    private String name;
    private GeographicalArea area;
    private List<Mail> assignedMails;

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

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<Mail> getAssignedMails() {
        return assignedMails;
    }
}

class Inhabitant {
    private String name;
    private GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public GeographicalArea getArea() {
        return area;
    }

    public void setArea(GeographicalArea area) {
        this.area = area;
    }
}

abstract class Mail {
    private int id;
    private String sender;
    private Inhabitant addressee;
    private boolean delivered;
    private Mailman assignedMailman;

public Mail() {
        this.delivered = false;
        this.assignedMailman = null;
    }
    public Mail(int id, String sender, Inhabitant addressee) {
        this.id = id;
        this.sender = sender;
        this.addressee = addressee;
        this.delivered = false;
        this.assignedMailman = null;
    }

    public int getId() {
        return id;
    }

    public String getSender() {
        return sender;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public boolean isDelivered() {
        return delivered;
    }

    public void setDelivered(boolean delivered) {
        this.delivered = delivered;
    }

    public Mailman getAssignedMailman() {
        return assignedMailman;
    }

    public void setAssignedMailman(Mailman assignedMailman) {
        this.assignedMailman = assignedMailman;
    }

    public abstract void deliver();
}

class Letter extends Mail {
public Letter() {
    }
    public Letter(int id, String sender, Inhabitant addressee) {
        super(id, sender, addressee);
    }

    @Override
    public void deliver() {
        // Deliver logic for letter
    }
}

class Parcel extends Mail {
public Parcel() {
    }
    public Parcel(int id, String sender, Inhabitant addressee) {
        super(id, sender, addressee);
    }

    @Override
    public void deliver() {
        // Deliver logic for parcel
    }
}

class MailDeliveryService {
public MailDeliveryService() {
    }
    public static boolean assignMailman(Mail mail, Mailman mailman) {
        if (mail.getAddressee() == null || mail.getAssignedMailman() != null) {
            return false;
        }
        GeographicalArea addresseeArea = mail.getAddressee().getArea();
        if (addresseeArea == null || addresseeArea != mailman.getArea()) {
            return false;
        }
        mail.setAssignedMailman(mailman);
        mailman.getAssignedMails().add(mail);
        addresseeArea.getDeliveries().add(mail);
        return true;
    }

    public static List<Delivery> retrieveDeliveries(GeographicalArea area) {
        List<Delivery> deliveries = new ArrayList<>();
        for (Mail mail : area.getDeliveries()) {
            deliveries.add(new Delivery(mail, mail.getAssignedMailman(), mail.getAddressee()));
        }
        return deliveries.isEmpty() ? new ArrayList<>() : deliveries;
    }

    public static boolean addInhabitant(GeographicalArea area, Inhabitant inhabitant) {
        if (area.getInhabitants().contains(inhabitant)) {
            return false;
        }
        area.getInhabitants().add(inhabitant);
        inhabitant.setArea(area);
        return true;
    }

    public static boolean removeInhabitant(GeographicalArea area, Inhabitant inhabitant) {
        if (!area.getInhabitants().remove(inhabitant)) {
            return false;
        }
        for (Mail mail : new ArrayList<>(area.getDeliveries())) {
            if (mail.getAddressee() == inhabitant && mail.getAssignedMailman() != null) {
                Mailman mailman = mail.getAssignedMailman();
                mailman.getAssignedMails().remove(mail);
                area.getDeliveries().remove(mail);
                mail.setAssignedMailman(null);
            }
        }
        inhabitant.setArea(null);
        return true;
    }

    public static boolean addMailman(GeographicalArea area, Mailman mailman) {
        if (area.getMailmen().contains(mailman)) {
            return false;
        }
        area.getMailmen().add(mailman);
        mailman.setArea(area);
        return true;
    }

    public static boolean removeMailman(GeographicalArea area, Mailman mailmanToRemove, Mailman replacementMailman) {
        if (area.getMailmen().size() <= 1) {
            return false;
        }
        if (!area.getMailmen().contains(mailmanToRemove)) {
            return false;
        }
        if (!area.getMailmen().contains(replacementMailman)) {
            return false;
        }
        for (Mail mail : mailmanToRemove.getAssignedMails()) {
            mail.setAssignedMailman(replacementMailman);
            replacementMailman.getAssignedMails().add(mail);
        }
        area.getMailmen().remove(mailmanToRemove);
        mailmanToRemove.setArea(null);
        return true;
    }

    public static List<Mail> listMailForInhabitant(Inhabitant inhabitant) {
        GeographicalArea area = inhabitant.getArea();
        if (area == null) {
            return null;
        }
        List<Mail> result = new ArrayList<>();
        for (Mail mail : area.getDeliveries()) {
            if (mail.getAddressee() == inhabitant) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }

    public static class Delivery {
        private Mail mail;
        private Mailman mailman;
        private Inhabitant addressee;

        public Delivery(Mail mail, Mailman mailman, Inhabitant addressee) {
            this.mail = mail;
            this.mailman = mailman;
            this.addressee = addressee;
        }

        public Mail getMail() {
            return mail;
        }

        public Mailman getMailman() {
            return mailman;
        }

        public Inhabitant getAddressee() {
            return addressee;
        }
    }
}n addressee;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 20:59:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
