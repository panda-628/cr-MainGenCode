package mailmanagemnt;

import java.util.*;

 class Mailman {
    private MailmanId id;
    private String name;
    private boolean isActive;

    public Mailman(int id) {
        this.id = id;
        this.name = "";
        this.isActive = true;
    }

    public Mailman(int id, String name) {
        this.id = id;
        this.name = name;
        this.isActive = true;
    }

    public Mailman(int id, String name, boolean isActive) {
        this.id = id;
        this.name = name;
        this.isActive = isActive;
    }

    public MailmanId getId() {
        return id;
    }

    public void setId(MailmanId id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
}

 class Inhabitant {
    private String address;
    private String name;
    private List<RegisteredMail> mail;

    public Inhabitant(String address, String name) {
        this.address = address;
        this.name = name;
        this.mail = new ArrayList<>();
    }

    public Inhabitant(String address, String name, List<RegisteredMail> mail) {
        this.address = address;
        this.name = name;
        this.mail = mail;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RegisteredMail> getMail() {
        return mail;
    }

    public void setMail(List<RegisteredMail> mail) {
        this.mail = mail;
    }
}

 class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;

    public RegisteredMail(Mailman carrier, Inhabitant addressee) {
        this.carrier = carrier;
        this.addressee = addressee;
    }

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

    public String getcarrierString() {
        return carrier == null ? "null" : carrier.toString();
    }

    public String getaddresseeString() {
        return addressee == null ? "null" : addressee.toString();
    }
}

 class Letter extends RegisteredMail {}

 class Parcel extends RegisteredMail {}

 class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;

    public GeographicalArea() {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    public GeographicalArea(int id) {
        this.mailmen = new ArrayList<>();
        this.inhabitants = new ArrayList<>();
    }

    public Mailman[] getMailmen() {
        return this.mailmen.toArray(new Mailman[0]);
    }

    public void setMailmen Mailman[] mailmen) {
        this.mailmen = mailmen;
    }

    public Inhabitant[] getInhabitants() {
        return this.inhabitants.toArray(new Inhabitant[0]);
    }

    public void setInhabitants Inhabitant[] inhabitants) {
        this.inhabitants = inhabitants;
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        this.inhabitants.add(newInhabitant);
        return true;
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        int index = findInhabitant(newInhabitant);
        if (index >= 0) {
            this.inhabitants.remove(index);
            return true;
        }
        return false;
    }

    public boolean addMailman(Mailman newMailman) {
        this.mailmen.add(newMailman);
        return true;
    }

    public boolean removeMailman(Mailman mailmanToRemove) {
        int index = findMailman(mailmanToRemove);
        if (index >= 0) {
            this.mailmen.remove(index);
            return true;
        }
        return false;
    }

    public Map<Inhabitant, Mailman> getRegisterdDeliveries() {
        Map<Inhabitant, Mailman> map = new HashMap<>();
        for (Mailman carrier : this.mailmen) {
            for (Inhabitant addressee : this.inhabitants) {
                for (RegisteredMail mail : addressee.mail) {
                    if (mail.getCarrier() == carrier) {
                        if (!map.containsKey(addressee)) {
                            map.put(addressee, carrier);
                        }
                    }
                }
            }
        }
        return map;
    }

    private int findInhabitant(Inhabitant target) {
        for (int i = 0; i < this.inhabitants.size(); i++) {
            if (this.inhabitants.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    private int findMailman(Mailman target) {
        for (int i = 0; i < this.mailmen.size(); i++) {
            if (this.mailmen.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (carrier == null || addressee == null || mail == null) {
            return false;
        }

        if (!getRegisterdDeliveries().containsKey(addressee)) {
            return false;
        }

        for (Mailman existingCarrier : getMailmen()) {
            if (getRegisterdDeliveries().containsValue(existingCarrier) != null && getRegisterdDeliveries().containsValue(existingCarrier) != carrier) {
                return false;
            }
        }

        Mailman[] allCarriers = getMailmen().toArray(new Mailman[0]);
        for (Mailman carrier2 : allCarriers) {
            if (getRegisterdDeliveries().values().contains(carrier2)) {
                return false;
            }
        }

        mail.setCarrier(carrier);
        addInhabitantToMailman(carrier, addressee, mail);
        return true;
    }

    private void addInhabitantToMailman(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        for (Inhabitant inhabitant : this.inhabitants) {
            if (inhabitant.equals(addressee)) {
                inhabitant.setCarrier(carrier);
                break;
            }
        }
    }

    public boolean retrieveAllDeliveries() {
        List<RegisteredMail> result = new ArrayList<>();
        for (Mailman carrier : getMailmen()) {
            for (Inhabitant addressee : getInhabitants()) {
                for (RegisteredMail mail : addressee.mail) {
                    if (mail.getCarrier() == carrier) {
                        result.add(mail);
                    }
                }
            }
        }
        return result;
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        Mailman oldMailman = getMailmen()[0];
        if (oldMailman != mailmanToRemove) {
            removeMailman(mailmanToRemove);
            if (getMailmen().length == 0) {
                return false;
            }
            Mailman firstMailman = getMailmen()[0];
            firstMailman.setisActive(false);
            for (Mailman mailman2 : getMailmen()) {
                if (mailman2 != firstMailman) {
                    mailman2.set mailmanTo(newMailman);
                }
            }
            removeMailman(newMailman);
            return true;
        }
        return false;
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (newInhabitant.isActive) {
            removeInhabitant(newInhabitant);
            return false;
        }
        return true;
    }

    public boolean removeMailman() {
        if (getMailmen().size() == 0) {
            return false;
        }
        Mailman firstMailman = getMailmen()[0];
        firstMailman.setisActive(false);
        for (Mailman mailman : getMailmen()) {
            if (mailman != firstMailman) {
                mailman.set mailmanTo(firstMailman);
            }
        }
        getMailmen().remove(firstMailman);
        return true;
    }

    public boolean assignMailmen() {
        Mailman carrier = getMailmen()[0];
        if (carrier.isActive == false) {
            return false;
        }
        return true;
    }

    public boolean retrieveAllMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (Mailman carrier : getMailmen()) {
            for (Inhabitant addressee : getInhabitants()) {
                if (addressee.equals(inhabitant)) {
                    for (RegisteredMail mail : addressee.mail) {
                        result.add(mail);
                    }
                }
            }
        }
        return result;
    }

    public void addMailmanToInhabitant(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        for (Inhabitant inhabitant : getInhabitants()) {
            if (inhabitant.equals(addressee)) {
                inhabitant.setCarrier(carrier);
                break;
            }
        }
    }

    public void removeMailmanAndInhabitants() {
        if (getMailmen().size() == 0) {
            return;
        }
        Mailman firstMailman = getMailmen()[0];
        firstMailman.setisActive(false);
        for (Mailman mailman : getMailmen()) {
            if (mailman != firstMailman) {
                mailman.set mailmanTo(firstMailman);
            }
        }
        getMailmen().remove(firstMailman);
    }
}

 class AssignMailman {
    public static void main(String[] args) {
        // Example usage:
        Mailman mailman = new Mailman(1, "John Doe");
        Inhabitant inhabitant = new Inhabitant("123 Main St", "John Doe");
        mailman.addInhabitantToInhabitant(inhabitant);
        // ... more code
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:13:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:151: 错误: 需要'('
    public void setMailmen Mailman[] mailmen) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:151: 错误: 需要';'
    public void setMailmen Mailman[] mailmen) {
                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:159: 错误: 需要'('
    public void setInhabitants Inhabitant[] inhabitants) {
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:159: 错误: 需要';'
    public void setInhabitants Inhabitant[] inhabitants) {
                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:286: 错误: 需要';'
                    mailman2.set mailmanTo(newMailman);
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:286: 错误: 不是语句
                    mailman2.set mailmanTo(newMailman);
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:286: 错误: 需要';'
                    mailman2.set mailmanTo(newMailman);
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:311: 错误: 需要';'
                mailman.set mailmanTo(firstMailman);
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:311: 错误: 不是语句
                mailman.set mailmanTo(firstMailman);
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:311: 错误: 需要';'
                mailman.set mailmanTo(firstMailman);
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:357: 错误: 需要';'
                mailman.set mailmanTo(firstMailman);
                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:357: 错误: 不是语句
                mailman.set mailmanTo(firstMailman);
                                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample7\src\FJC.java:357: 错误: 需要';'
                mailman.set mailmanTo(firstMailman);
                                                  ^
13 个错误
=== END COMPILE LOG ===*/
