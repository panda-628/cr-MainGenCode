import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class GeographicalArea {
    private String areaId;
    private List<Inhabitant> inhabitants = new ArrayList<>();
    private List<Mailman> mailmen = new ArrayList<>();
    private List<RegisteredMail> mails = new ArrayList<>();

public GeographicalArea() {
    }
    public GeographicalArea(String areaId) {
        this.areaId = areaId;
    }

    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public List<Inhabitant> getInhabitants() {
        return Collections.unmodifiableList(inhabitants);
    }

    public List<Mailman> getMailmen() {
        return Collections.unmodifiableList(mailmen);
    }

    public List<RegisteredMail> getMails() {
        return Collections.unmodifiableList(mails);
    }

    public void addMail(RegisteredMail mail) {
        mails.add(mail);
    }

    /**
     * Assigns a mailman to deliver a registered mail item if:
     * - The mailman and the mail's addressee belong to this area.
     * - The mail is not already assigned.
     * 
     * @param mail The mail item to assign.
     * @param mailman The mailman to assign.
     * @return true if assignment is successful, false otherwise.
     */
    public boolean assignMailman(RegisteredMail mail, Mailman mailman) {
        if (mail.getMailman() != null) {
            return false;
        }
        if (!this.equals(mailman.getArea()) || !this.equals(mail.getAddressee().getArea())) {
            return false;
        }
        mail.setMailman(mailman);
        mailman.getAssignedMail().add(mail);
        return true;
    }

    /**
     * Retrieves all assigned mail deliveries in this area.
     * 
     * @return List of assigned mail items. Empty list if none.
     */
    public List<RegisteredMail> getDeliveriesForArea() {
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : mails) {
            if (mail.getMailman() != null) {
                result.add(mail);
            }
        }
        return result;
    }

    /**
     * Adds an inhabitant to this area if not already present.
     * 
     * @param inhabitant The inhabitant to add.
     * @return true if added, false if already present.
     */
    public boolean addInhabitant(Inhabitant inhabitant) {
        if (inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.add(inhabitant);
        inhabitant.setArea(this);
        return true;
    }

    /**
     * Removes an inhabitant from this area and deletes their assigned mail.
     * 
     * @param inhabitant The inhabitant to remove.
     * @return true if removed, false if not found.
     */
    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (!inhabitants.contains(inhabitant)) {
            return false;
        }
        inhabitants.remove(inhabitant);
        inhabitant.setArea(null);

        List<RegisteredMail> toRemove = new ArrayList<>();
        for (RegisteredMail mail : mails) {
            if (mail.getAddressee().equals(inhabitant) && mail.getMailman() != null) {
                toRemove.add(mail);
            }
        }
        for (RegisteredMail mail : toRemove) {
            mail.getMailman().getAssignedMail().remove(mail);
            mails.remove(mail);
        }
        return true;
    }

    /**
     * Adds a mailman to this area if not already present.
     * 
     * @param mailman The mailman to add.
     * @return true if added, false if already present.
     */
    public boolean addMailman(Mailman mailman) {
        if (mailmen.contains(mailman)) {
            return false;
        }
        mailmen.add(mailman);
        mailman.setArea(this);
        return true;
    }

    /**
     * Removes a mailman after reassigning their mail to another mailman.
     * Conditions:
     * - At least one other mailman must remain.
     * - The new mailman must exist in this area and be different.
     * - All mail is successfully reassigned.
     * 
     * @param mailmanToRemove The mailman to remove.
     * @param newMailman The mailman taking over deliveries.
     * @return true if removal is successful, false otherwise.
     */
    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.size() <= 1 || 
            !mailmen.contains(mailmanToRemove) || 
            !mailmen.contains(newMailman) || 
            mailmanToRemove.equals(newMailman)) {
            return false;
        }

        List<RegisteredMail> toReassign = new ArrayList<>(mailmanToRemove.getAssignedMail());
        for (RegisteredMail mail : toReassign) {
            mail.setMailman(newMailman);
            mailmanToRemove.getAssignedMail().remove(mail);
            newMailman.getAssignedMail().add(mail);
        }

        mailmen.remove(mailmanToRemove);
        mailmanToRemove.setArea(null);
        return true;
    }

    /**
     * Lists all mail items addressed to a specified inhabitant.
     * 
     * @param inhabitant The addressee.
     * @return List of mail items addressed to the inhabitant, or null if none.
     */
    public List<RegisteredMail> listMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : mails) {
            if (mail.getAddressee().equals(inhabitant)) {
                result.add(mail);
            }
        }
        return result.isEmpty() ? null : result;
    }
}

 class Inhabitant {
    private String id;
    private GeographicalArea area;

public Inhabitant() {
    }
    public Inhabitant(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public GeographicalArea getArea() {
        return area;
    }

    void setArea(GeographicalArea area) {
        this.area = area;
    }
}

 class Mailman {
    private String id;
    private GeographicalArea area;
    private List<RegisteredMail> assignedMail = new ArrayList<>();

public Mailman() {
    }
    public Mailman(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public GeographicalArea getArea() {
        return area;
    }

    void setArea(GeographicalArea area) {
        this.area = area;
    }

    public List<RegisteredMail> getAssignedMail() {
        return assignedMail;
    }
}

 class RegisteredMail {
    private String id;
    private Inhabitant addressee;
    private Mailman mailman;
    private MailType type;

public RegisteredMail() {
    }
    public RegisteredMail(String id, Inhabitant addressee, MailType type) {
        this.id = id;
        this.addressee = addressee;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public MailType getType() {
        return type;
    }

    public void setType(MailType type) {
        this.type = type;
    }
}

 enum MailType {
    LETTER,
    PARCEL
}
/*=== COMPILE LOG ===
2025-07-01 17:33:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
