import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a geographical area with inhabitants and mailmen.
 */
 class GeographicalArea {
    private Set<Inhabitant> inhabitants = new HashSet<>();
    private Set<Mailman> mailmen = new HashSet<>();
    private List<RegisteredMail> deliveries = new ArrayList<>();

    /**
     * Adds an inhabitant to the geographical area.
     * @param inhabitant The inhabitant to add.
     * @return true if the inhabitant was successfully added, false otherwise.
     */
public GeographicalArea() {
    }
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.add(inhabitant);
        return true;
    }

    /**
     * Removes an inhabitant from the geographical area and deletes all their registered mail.
     * @param inhabitant The inhabitant to remove.
     * @return true if the inhabitant was successfully removed, false otherwise.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        deliveries.removeIf(mail -> mail.getInhabitant().equals(inhabitant));
        inhabitants.remove(inhabitant);
        return true;
    }

    /**
     * Adds a mailman to the geographical area.
     * @param mailman The mailman to add.
     * @return true if the mailman was successfully added, false otherwise.
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        return true;
    }

    /**
     * Removes a mailman and reassigns all their registered mail to another mailman.
     * @param mailman The mailman to remove.
     * @param replacementMailman The mailman to take over deliveries.
     * @return true if the mailman was successfully removed, false otherwise.
     */
    public boolean removeMailman(Mailman mailman, Mailman replacementMailman) {
        if (!mailmen.contains(mailman) || mailmen.size() <= 1) {
            return false;
        }
        for (RegisteredMail mail : deliveries) {
            if (mail.getMailman().equals(mailman)) {
                mail.setMailman(replacementMailman);
            }
        }
        mailmen.remove(mailman);
        return true;
    }

    /**
     * Retrieves all registered mail deliveries for the geographical area.
     * @return A list of registered mail deliveries.
     */
    public List<RegisteredMail> getDeliveries() {
        return deliveries;
    }

    // Getters and setters
    public Set<Inhabitant> getInhabitants() {
        return Collections.unmodifiableSet(inhabitants);
    }

    public void setInhabitants(Set<Inhabitant> inhabitants) {
        this.inhabitants = inhabitants;
    }

    public Set<Mailman> getMailmen() {
        return Collections.unmodifiableSet(mailmen);
    }

    public void setMailmen(Set<Mailman> mailmen) {
        this.mailmen = mailmen;
    }

    public List<RegisteredMail> getDeliveries() {
        return Collections.unmodifiableList(deliveries);
    }

    public void setDeliveries(List<RegisteredMail> deliveries) {
        this.deliveries = deliveries;
    }
}

/**
 * Represents an inhabitant in a geographical area.
 */
 class Inhabitant {
    private GeographicalArea geographicalArea;

public Inhabitant() {
    }
    public Inhabitant(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Returns the geographical area the inhabitant belongs to.
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    // Getters and setters
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Represents a mailman delivering mail in a geographical area.
 */
 class Mailman {
    private GeographicalArea geographicalArea;

public Mailman() {
    }
    public Mailman(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }

    /**
     * Returns the geographical area the mailman serves.
     * @return The geographical area.
     */
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    // Getters and setters
    public GeographicalArea getGeographicalArea() {
        return geographicalArea;
    }

    public void setGeographicalArea(GeographicalArea geographicalArea) {
        this.geographicalArea = geographicalArea;
    }
}

/**
 * Represents a registered mail item (letter or parcel).
 */
public abstract class RegisteredMail {
    private Inhabitant inhabitant;
    private Mailman mailman;

public RegisteredMail() {
    }
    public RegisteredMail(Inhabitant inhabitant, Mailman mailman) {
        this.inhabitant = inhabitant;
        this.mailman = mailman;
        inhabitant.getGeographicalArea().deliveries.add(this);
    }

    /**
     * Returns the registered mail's addressee.
     * @return The inhabitant.
     */
    public Inhabitant getInhabitant() {
        return inhabitant;
    }

    /**
     * Returns the mailman who delivered the mail.
     * @return The mailman.
     */
    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }

    // Getters and setters
    public Inhabitant getInhabitant() {
        return inhabitant;
    }

    public void setInhabitant(Inhabitant inhabitant) {
        this.inhabitant = inhabitant;
    }

    public Mailman getMailman() {
        return mailman;
    }

    public void setMailman(Mailman mailman) {
        this.mailman = mailman;
    }
}

/**
 * Represents a letter as a type of registered mail item.
 */
 class Letter extends RegisteredMail {
public Letter() {
    }
    public Letter(Inhabitant inhabitant, Mailman mailman) {
        super(inhabitant, mailman);
    }
}

/**
 * Represents a parcel as a type of registered mail item.
 */
 class Parcel extends RegisteredMail {
public Parcel() {
    }
    public Parcel(Inhabitant inhabitant, Mailman mailman) {
        super(inhabitant, mailman);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:08:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:164: 错误: 类 RegisteredMail 是公共的, 应在名为 RegisteredMail.java 的文件中声明
public abstract class RegisteredMail {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:96: 错误: 已在类 GeographicalArea中定义了方法 getDeliveries()
public RegisteredMail() {
    }
    public List<RegisteredMail> getDeliveries() {
                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:195: 错误: 已在类 RegisteredMail中定义了方法 getInhabitant()
    public Inhabitant getInhabitant() {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:203: 错误: 已在类 RegisteredMail中定义了方法 getMailman()
    public Mailman getMailman() {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:207: 错误: 已在类 RegisteredMail中定义了方法 setMailman(Mailman)
    public void setMailman(Mailman mailman) {
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:152: 错误: 已在类 Mailman中定义了方法 getGeographicalArea()
    public GeographicalArea getGeographicalArea() {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:124: 错误: 已在类 Inhabitant中定义了方法 getGeographicalArea()
    public GeographicalArea getGeographicalArea() {
                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R150_Mailman_sample7\src\FJC.java:171: 错误: deliveries 在 GeographicalArea 中是 private 访问控制
        inhabitant.getGeographicalArea().deliveries.add(this);
                                        ^
8 个错误
=== END COMPILE LOG ===*/
