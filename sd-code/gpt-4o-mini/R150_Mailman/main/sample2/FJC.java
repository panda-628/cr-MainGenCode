import java.util.ArrayList;
import java.util.List;

/**
 * Represents a mailman who delivers registered mail in a geographical area.
 */
class Mailman {
    private String name;
    private GeographicalArea geographicalArea;
    private List<RegisteredMail> deliveries;

public Mailman() {
        this.deliveries = new ArrayList<>();
    }
    public Mailman(String name, GeographicalArea geographicalArea) {
        this.name = name;
        this.geographicalArea = geographicalArea;
        this.deliveries = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    public boolean addMailDelivery(RegisteredMail mail) {
        if (!deliveries.contains(mail)) {
            deliveries.add(mail);
            mail.setMailman(this);
            return true;
        }
        return false;
    }

    public boolean removeMailDelivery(RegisteredMail mail) {
        if (deliveries.remove(mail)) {
            mail.setMailman(null);
            return true;
        }
        return false;
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
class Inhabitant {
    private String name;
    private GeographicalArea geographicalArea;

public Inhabitant() {
    }
    public Inhabitant(String name, GeographicalArea geographicalArea) {
        this.name = name;
        this.geographicalArea = geographicalArea;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Abstract class for registered mail.
 */
abstract class RegisteredMail {
    private String id;
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(String id, Inhabitant addressee) {
        this.id = id;
        this.addressee = addressee;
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

    public abstract String getDetails();
}

/**
 * Represents a registered letter.
 */
class Letter extends RegisteredMail {
    private String content;

public Letter() {
    }
    public Letter(String id, Inhabitant addressee, String content) {
        super(id, addressee);
        this.content = content;
    }

    @Override
    public String getDetails() {
        return "Letter to " + getAddressee().getName() + ": " + content;
    }
}

/**
 * Represents a registered parcel.
 */
class Parcel extends RegisteredMail {
    private double weight;

public Parcel() {
    }
    public Parcel(String id, Inhabitant addressee, double weight) {
        super(id, addressee);
        this.weight = weight;
    }

    @Override
    public String getDetails() {
        return "Parcel to " + getAddressee().getName() + ": Weight = " + weight;
    }
}

/**
 * Represents a geographical area containing inhabitants and mailmen.
 */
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

    public boolean addInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            inhabitants.add(inhabitant);
            return true;
        }
        return false;
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitants.remove(inhabitant)) {
            // Additional logic to remove registered mail assigned to this inhabitant could go here.
            return true;
        }
        return false;
    }

    public boolean addMailman(Mailman mailman) {
        if (!mailmen.contains(mailman)) {
            mailmen.add(mailman);
            return true;
        }
        return false;
    }

    public boolean removeMailman(Mailman mailman, Mailman newMailman) {
        if (mailmen.size() > 1 && mailmen.contains(mailman) && mailmen.contains(newMailman)) {
            mailmen.remove(mailman);
            // Logic to reassign mail deliveries could go here.
            return true;
        }
        return false;
    }

    public List<String> listAllDeliveries() {
        List<String> deliveries = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            for (RegisteredMail mail : mailman.deliveries) {
                deliveries.add(mail.getDetails());
            }
        }
        return deliveries.isEmpty() ? List.of() : deliveries;
    }
}
/*=== COMPILE LOG ===
2025-06-30 09:59:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R150_Mailman_sample2\src\FJC.java:197: 错误: deliveries 在 Mailman 中是 private 访问控制
            for (RegisteredMail mail : mailman.deliveries) {
                                              ^
1 个错误
=== END COMPILE LOG ===*/
