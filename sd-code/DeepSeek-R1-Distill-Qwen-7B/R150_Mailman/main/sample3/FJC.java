import java.util.ArrayList;
import java.util.List;

 class Inhabitant {
    private String name;
    private Location location;
    private List<MailItem> mailItems;

public Inhabitant() {
        this.mailItems = new ArrayList<>();
    }
    public Inhabitant(String name, Location location) {
        this.name = name;
        this.location = location;
        this.mailItems = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Location getLocation() {
        return location.toString();
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public List<MailItem> getMailItems() {
        return mailItems;
    }

    @Override
public String toString() {
    return "Inhabitant: " + name + ", Location: " + getLocation();
}
}

 class Mailman {
    private String name;
    private Location location;
    private List<MailItem> mailItems;

public Mailman() {
        this.mailItems = new ArrayList<>();
    }
    public Mailman(String name, Location location) {
        this.name = name;
        this.location = location;
        this.mailItems = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Location getLocation() {
        return location.toString();
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public List<MailItem> getMailItems() {
        return mailItems;
    }

    @Override
    public String toString() {
        return "Mailman: " + name + ", Location: " + getLocation();
    }
}

 class MailItem {
    private Addressee addressee;
    private String type;
    private Mailman assignedMailman;
    private Location location;

public MailItem() {
    }
    public MailItem(Addressee addressee, String type, Mailman assignedMailman, Location location) {
        this.addressee = addressee;
        this.type = type;
        this.assignedMailman = assignedMailman;
        this.location = location.toString();
    }

    public Addressee getAddressee() {
        return addressee;
    }

    public String getType() {
        return type;
    }

    public Mailman getAssignedMailman() {
        return assignedMailman;
    }

    public void setAssignedMailman(Mailman mailman) {
        this.assignedMailman = mailman;
    }

    public Location getLocation() {
        return location;
    }

    @Override
public String toString() {
    return "MailItem: Addressee: " + addressee.getName() + ", Type: " + type + ", Mailman: " + assignedMailman.getName() + ", Location: " + getLocation();
}
}

 class Area {
    private List<Mailman> mailmen;
    private List<MailItem> mailItems;

public Area() {
    }
    public Area(List<Mailman> mailmen, List<MailItem> mailItems) {
        this.mailmen = mailmen;
        this.mailItems = mailItems;
    }

    public void addMailman(Mailman mailman) {
        if (mailman != null && !mailman.isMailman()) {
            throw new IllegalArgumentException("Invalid mailman");
        }
        if (mailman.getName().equals(mailman.getName())) {
            return;
        }
        mailmen.add(mailman);
        return true;
    }

    public boolean removeMailman(Mailman mailman) {
        if (mailman == null || !mailman.isMailman()) {
            return false;
        }
        if (mailman.isMailman() && mailman.isMailman()) {
            Mailman newMailman = null;
            for (Mailman m : mailmen) {
                if (!m.equals(mailman)) {
                    newMailman = m;
                    break;
                }
            }
            if (newMailman != null) {
                for (MailItem item : mailItems) {
                    if (item.getAssignedMailman() == mailman) {
                        item.setAssignedMailman(null);
                    }
                }
                mailmen.remove(mailman);
                mailmen.add(newMailman);
                mailItems.removeAll(mailItems);
                mailItems.addAll(newMailman.getMailItems());
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public void addInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null) {
            return false;
        }
        if (!isInhabitant(inhabitant)) {
            return false;
        }
        Location currentLocation = inhabitant.getLocation();
        Mailman currentMailman = null;
        for (Mailman m : mailmen) {
            if (m.getLocation().equals(currentLocation)) {
                currentMailman = m;
                break;
            }
        }
        if (currentMailman == null) {
            mailmen.add(inhabitant);
            return true;
        } else {
            return false;
        }
    }

    public boolean removeInhabitant(Inhabitant inhabitant) {
        if (inhabitant == null) {
            return false;
        }
        if (!isInhabitant(inhabitant)) {
            return false;
        }
        Location currentLocation = inhabitant.getLocation();
        Mailman currentMailman = null;
        for (Mailman m : mailmen) {
            if (m.getLocation().equals(currentLocation)) {
                currentMailman = m;
                break;
            }
        }
        if (currentMailman == null) {
            return false;
        }
        mailmen.remove(currentMailman);
        List<MailItem> mailItemsToRemove = new ArrayList<>();
        for (MailItem item : mailItems) {
            if (item.getAssignedMailman() == currentMailman) {
                mailItemsToRemove.add(item);
            }
        }
        for (MailItem item : mailItemsToRemove) {
            item.setAssignedMailman(null);
        }
        Mailman newMailman = null;
        for (Mailman m : mailmen) {
            if (!m.equals(currentMailman)) {
                newMailman = m;
                break;
            }
        }
        if (newMailman != null) {
            for (MailItem item : mailItemsToRemove) {
                newMailman.addMailItem(item);
            }
            return true;
        } else {
            return false;
        }
    }

    public void addMailman(Mailman mailman, Area area) {
        if (mailman == null || !mailman.isMailman()) {
            return false;
        }
        area.getMailmen().add(mailman);
        return true;
    }

    public boolean removeMailman(Mailman mailman, Area area) {
        if (mailman == null || !mailman.isMailman()) {
            return false;
        }
        if (area.getMailmen().contains(mailman)) {
            area.getMailmen().remove(mailman);
            List<MailItem> mailItemsToRemove = new ArrayList<>();
            for (MailItem item : area.getMailItems()) {
                if (item.getAssignedMailman() == mailman) {
                    mailItemsToRemove.add(item);
                }
            }
            for (MailItem item : mailItemsToRemove) {
                item.setAssignedMailman(null);
            }
            Mailman newMailman = null;
            for (Mailman m : area.getMailmen()) {
                if (!m.equals(mailman)) {
                    newMailman = m;
                    break;
                }
            }
            if (newMailman != null) {
                for (MailItem item : mailItemsToRemove) {
                    newMailman.addMailItem(item);
                }
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public boolean getAllMailItems() {
        List<MailItem> result = new ArrayList<>();
        for (Mailman m : getMailmen()) {
            result.addAll(m.getMailItems());
        }
        return result;
    }

    public List<MailItem> getAllMailItemsForInhabitant(Inhabitant inhabitant) {
        List<MailItem> result = new ArrayList<>();
        for (Mailman m : getMailmen()) {
            for (MailItem item : m.getMailItems()) {
                if (item.getAddressee().getName().equals(inhabitant.getName())) {
                    result.add(item);
                }
            }
        }
        return result;
    }

    public void getAllMailItemsForArea(Area area) {
        List<MailItem> result = new ArrayList<>();
        for (Mailman m : area.getMailmen()) {
            result.addAll(m.getMailItems());
        }
        return result;
    }

    @Override
public String toString() {
    return "Area with " + mailmen.size() + " Mailmen and " + mailItems.size() + " MailItems";
}
/*=== COMPILE LOG ===
2025-06-29 17:46:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample3\src\FJC.java:308: 错误: 进行语法分析时已到达文件结尾
}
 ^
1 个错误
=== END COMPILE LOG ===*/
