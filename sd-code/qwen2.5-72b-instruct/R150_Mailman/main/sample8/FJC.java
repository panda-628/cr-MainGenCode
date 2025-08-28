import java.util.*;

/**
 * Represents a geographical area where mailmen and inhabitants are associated.
 */
 class GeographicalArea {
    private String name;
    private Set<Mailman> mailmen = new HashSet<>();
    private Set<Inhabitant> inhabitants = new HashSet<>();
    private Set<RegisteredMail> registeredMail = new HashSet<>();

public GeographicalArea() {
    }
    public GeographicalArea(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Mailman> getMailmen() {
        return mailmen;
    }

    public Set<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public Set<RegisteredMail> getRegisteredMail() {
        return registeredMail;
    }

    /**
     * Assign a specific mailman to deliver a registered mail item.
     * @param mail The registered mail item to assign.
     * @param mailman The mailman to assign.
     * @return True if the assignment is successful, false otherwise.
     */
    public boolean assignMailmanToMail(RegisteredMail mail, Mailman mailman) {
        if (!mailmen.contains(mailman) || !inhabitants.contains(mail.getAddressee()) || mail.getMailman() != null) {
            return false;
        }
        mail.setMailman(mailman);
        mailman.addAssignedMail(mail);
        return true;
    }

    /**
     * Retrieve all registered mail deliveries for a given geographical area.
     * @return A list of deliveries with mailman and addressee details.
     */
    public List<String> getDeliveriesByArea() {
        List<String> deliveries = new ArrayList<>();
        for (RegisteredMail mail : registeredMail) {
            if (mail.getMailman() != null) {
                deliveries.add("Mail: " + mail + ", Delivered by: " + mail.getMailman().getName() +
                        ", To: " + mail.getAddressee().getName());
            }
        }
        return deliveries.isEmpty() ? Collections.emptyList() : deliveries;
    }

    /**
     * Add a new inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        return inhabitants.add(inhabitant);
    }

    /**
     * Remove an inhabitant from the geographical area.
     * Deletes any registered mail whose addressee is that inhabitant and which has already been assigned to a mailman.
     * @param inhabitant The inhabitant to remove.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        Iterator<RegisteredMail> iterator = registeredMail.iterator();
        while (iterator.hasNext()) {
            RegisteredMail mail = iterator.next();
            if (mail.getAddressee().equals(inhabitant) && mail.getMailman() != null) {
                iterator.remove();
            }
        }
        return inhabitants.remove(inhabitant);
    }

    /**
     * Add a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        return mailmen.add(mailman);
    }

    /**
     * Remove a mailman from the geographical area.
     * Requires keeping at least one mailman in the area, specifying a different mailman to take over deliveries,
     * and successfully reassigning all mail before removal.
     * @param mailmanToRemove The mailman to remove.
     * @param replacementMailman The mailman to take over deliveries.
     * @return True if the operation is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman replacementMailman) {
        if (!mailmen.contains(mailmanToRemove) || !mailmen.contains(replacementMailman) || mailmen.size() <= 1) {
            return false;
        }
        for (RegisteredMail mail : registeredMail) {
            if (mail.getMailman() != null && mail.getMailman().equals(mailmanToRemove)) {
                mail.setMailman(replacementMailman);
                replacementMailman.addAssignedMail(mail);
            }
        }
        mailmanToRemove.clearAssignedMail();
        return mailmen.remove(mailmanToRemove);
    }
}

/**
 * Represents a mailman who delivers registered mail.
 */
 class Mailman {
    private String name;
    private GeographicalArea area;
    private Set<RegisteredMail> assignedMail = new HashSet<>();

public Mailman() {
    }
    public Mailman(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
    }

    // Getters and setters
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

    public Set<RegisteredMail> getAssignedMail() {
        return assignedMail;
    }

    public void addAssignedMail(RegisteredMail mail) {
        assignedMail.add(mail);
    }

    public void clearAssignedMail() {
        assignedMail.clear();
    }
}

/**
 * Represents an inhabitant who receives registered mail.
 */
 class Inhabitant {
    private String name;
    private GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String name, GeographicalArea area) {
        this.name = name;
        this.area = area;
    }

    // Getters and setters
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

/**
 * Abstract class representing registered mail (letters and parcels).
 */
public abstract class RegisteredMail {
    private Inhabitant addressee;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(Inhabitant addressee) {
        this.addressee = addressee;
    }

    // Getters and setters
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
}

/**
 * Represents a letter as a type of registered mail.
 */
 class Letter extends RegisteredMail {
    private String content;

public Letter() {
    }
    public Letter(Inhabitant addressee, String content) {
        super(addressee);
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Letter{" + "content='" + content + '\'' + '}';
    }
}

/**
 * Represents a parcel as a type of registered mail.
 */
 class Parcel extends RegisteredMail {
    private double weight;

public Parcel() {
    }
    public Parcel(Inhabitant addressee, double weight) {
        super(addressee);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Parcel{" + "weight=" + weight + '}';
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:47:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R150_Mailman_sample8\src\FJC.java:204: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
1 个错误
=== END COMPILE LOG ===*/
public RegisteredMail() {
}
