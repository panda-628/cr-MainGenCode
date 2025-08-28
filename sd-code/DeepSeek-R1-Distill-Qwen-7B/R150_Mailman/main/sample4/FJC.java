import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashMap;

class Inhabitant {
    private String name;
    private Set<Area> areas;

public Inhabitant() {
    }
    public Inhabitant(String name) {
        this.name = name;
    }

    public void addArea(Area area) {
        areas.add(area);
    }

    public boolean removeArea(Area area) {
        areas.remove(area);
        return true;
    }

    public List<Area> getAreas() {
        return new ArrayList<>(areas);
    }

    public String getName() {
        return name;
    }
}

class Mailman {
    private String name;
    private Set<Area> areas;
    private Set<RegisteredMail> mailItems;

public Mailman() {
    }
    public Mailman(String name) {
        this.name = name;
    }

    public void addMailItem(RegisteredMail mailItem) {
        mailItems.add(mailItem);
    }

    public void removeMailItem(RegisteredMail mailItem) {
        mailItems.remove(mailItem);
    }

    public boolean removeArea(Area area) {
        areas.remove(area);
        return true;
    }

    public boolean removeMailman(Mailman newMailman) {
        if (newMailman.getAreas().isEmpty()) {
            return false;
        }
        Area area = newMailman.getArea();
        area.getMailmen().add(newMailman);
        if (this == area.getMailmen().iterator().next()) {
            area.getMailmen().remove(this);
        }
        for (RegisteredMail mail : area.getMailmen().getMailItems()) {
            mail.addMailman(newMailman);
            mail.removeAssignedMailman(this);
        }
        return true;
    }

    public void addArea(Area area) {
        areas.add(area);
    }

    public void isInArea(Inhabitant other, Mailman mailman) {
        for (Area area : other.getAreas()) {
            if (area.getMailmen().contains(mailman)) {
                return true;
            }
        }
        return false;
    }
}

class Area {
    private String name;
    private Set<Mailman> mailmen;

public Area() {
    }
    public Area(String name) {
        this.name = name;
        mailmen = new HashSet<>();
    }

    public void addMailman(Mailman mailman) {
        mailmen.add(mailman);
    }

    public void removeMailman(Mailman mailman) {
        mailmen.remove(mailman);
    }

    public Set<Mailman> getMailmen() {
        return mailmen;
    }

    public void addArea(Area area) {
        // This method is not directly used as mailmen add their areas via their addArea method
    }

    public void removeArea(Area area) {
        // This method is not directly used as mailmen remove their areas via their removeArea method
    }
}

class RegisteredMail {
    private Inhabitant addressee;
    private String type;
    private double price;
    private Set<Mailman> assignedMailmen;

public RegisteredMail() {
        this.assignedMailmen = new HashSet<>();
    }
    public RegisteredMail(Inhabitant addressee, String type, double price) {
        this.addressee = addressee;
        this.type = type;
        this.price = price;
        this.assignedMailmen = new HashSet<>();
    }

    public void addMailman(Mailman mailman) {
        assignedMailmen.add(mailman);
    }

    public void removeAssignedMailman(Mailman mailman) {
        assignedMailmen.remove(mailman);
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public void addMail(RegisteredMail mail) {
        // This method is not directly relevant as mail is assigned through the mailman
    }

    public void removeMail() {
        // This method is not directly relevant as mail is managed by mailmen
    }
}

// Example Javadoc comments for the methods:

/**
 * Adds a new area to the inhabitant's list of areas.
 * @param area The area to be added.
 */
public void addArea(Area area) {
    areas.add(area);
}

/**
 * Removes an area from the inhabitant's list of areas.
 * @param area The area to be removed.
 */
public boolean removeArea(Area area) {
    areas.remove(area);
    return true;
}

/**
 * Retrieves the list of areas the inhabitant is associated with.
 */
public List<Area> getAreas() {
    return new ArrayList<>(areas);
}

/**
 * Checks if the mailman is in the area where the inhabitant lives.
 */
private boolean isInArea(Inhabitant other, Mailman mailman) {
    for (Area area : other.getAreas()) {
        if (area.getMailmen().contains(mailman)) {
            return true;
        }
    }
    return false;
}

/**
 * Assigns a mail item to a mailman for delivery.
 */
public void AssignMailMailman(Mailman mailman, Inhabitant addressee, RegisteredMail mailItem) {
    if (isInArea(addressee, mailman)) {
        if (!mailItem.getAssignedMailmen().isEmpty()) {
            return false;
        }
        mailman.addAssignedMailman(mailItem);
        mailItem.addAssignedMailman(mailman);
        return true;
    }
    return false;
}

/**
 * Retrieves all mail items for an area.
 */
public List<RegisteredMail> GetMailForArea(Area area) {
    Set<RegisteredMail> mailSet = new HashSet<>();
    for (Mailman mailman : area.getMailmen()) {
        mailSet.addAll(mailman.getMailItems());
    }
    return new ArrayList<>(mailSet);
}

/**
 * Retrieves all mail items for an inhabitant.
 */
public List<RegisteredMail> GetMailForInhabitant(Inhabitant inhabitant) {
    List<RegisteredMail> mailList = new ArrayList<>();
    for (Area area : inhabitant.getAreas()) {
        mailList.addAll(GetMailForArea(area));
    }
    return mailList;
}

/**
 * Removes an area from the inhabitant's list of areas.
 */
public boolean removeArea(Area area) {
    areas.remove(area);
    return true;
}
/*=== COMPILE LOG ===
2025-06-29 17:46:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample4\src\FJC.java:162: 错误: 隐式声明的类 是预览功能，默认情况下禁用。
public void addArea(Area area) {
       ^
  （请使用 --enable-preview 以启用 隐式声明的类）
1 个错误
=== END COMPILE LOG ===*/
