import java.util.ArrayList;
import java.util.List;

abstract class Mailman {
    private List<RegisteredMail> mail;

    public Mailman getMail() {
        return mail;
    }

    public void setMail(List<RegisteredMail> mail) {
        this.mail = mail;
    }

    public void getCarrier() {
        return mail.getMailman();
    }

    public void setCarrier(Mailman carrier) {
        mail.setMailman(carrier);
    }

    public void getAddressee() {
        return getMail().getAddressee();
    }

    public void setAddressee(Inhabitant addressee) {
        mail.setAddressee(addressee);
    }
}

abstract class Inhabitant {
    private List<RegisteredMail> mail;

    public Inhabitant getMail() {
        return mail;
    }

    public void setMail(List<RegisteredMail> mail) {
        this.mail = mail;
    }

    public Inhabitant getAddresssee() {
        return getAddresssee();
    }

    public void setAddresssee Mailman carrier) {
        mail.setMailman(carrier);
    }
}

class RegisteredMail {
    private Mailman carrier;
    private Inhabitant addressee;
    private String content;

    public RegisteredMail Mailman carrier, Inhabitant addressee, String content) {
        this.carrier = carrier;
        this.addressee = addressee;
        this.content = content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Inhabitant getAddressee() {
        return addressee;
    }

    public void setAddressee(Inhabitant addressee) {
        this.addressee = addressee;
    }

    public Mailman getCarrier() {
        return carrier;
    }

    public void setCarrier(Mailman carrier) {
        this.carrier = carrier;
    }
}

class GeographicalArea {
    private List<Mailman> mailmen;
    private List<Inhabitant> inhabitants;
    private List<RegisteredMail> allDeliveries;

    public GeographicalArea() {
        mailmen = new ArrayList<>();
        inhabitants = new ArrayList<>();
        allDeliveries = new ArrayList<>();
    }

    public List<Mailman> getMailmen() {
        return mailmen;
    }

    public List<Inhabitant> getInhabitants() {
        return inhabitants;
    }

    public void addInhabitant(Inhabitant newInhabitant) {
        if (newInhabitant == null) {
            return;
        }
        inhabitants.add(newInhabitant);
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        if (newInhabitant == null || inhabitants.size() <= 1) {
            return false;
        }
        int index = inhabitants.indexOf(newInhabitant);
        if (index == -1) {
            return false;
        }
        inhabitants.remove(index);
        for (RegisteredMail mail : allDeliveries) {
            if (mail.getAddressee() == newInhabitant) {
                mail.setCarrier(null);
            }
        }
        return true;
    }

    public void addMailman(Mailman newMailman) {
        if (newMailman == null || mailmen.isEmpty()) {
            return;
        }
        for (RegisteredMail mail : newMailman.getMail()) {
            Inhabitant addressee = mail.getAddressee();
            assignRegisteredMailDeliver(newMailman, addressee, mail);
        }
        mailmen.add(newMailman);
    }

    public boolean removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmanToRemove == null || newMailman == null) {
            return false;
        }
        if (mailmen.size() <= 1) {
            return false;
        }
        int indexToRemove = mailmen.indexOf(mailmanToRemove);
        if (indexToRemove == -1) {
            return false;
        }
        int indexNew = mailmen.indexOf(newMailman);
        if (indexNew == -1) {
            return false;
        }
        Mailman[] newMailmen = new Mailman[mailmen.size()];
        for (int i = 0; i < mailmen.size(); i++) {
            if (i == indexToRemove) {
                newMailmen[i] = newMailman;
            } else {
                newMailmen[i] = mailmen[i];
            }
        }
        mailmen.replaceAll(newMailmen);
        for (RegisteredMail mail : mailmanToRemove.getMail()) {
            Inhabitant addressee = mail.getAddressee();
            assignRegisteredMailDeliver(newMailman, addressee, mail);
        }
        return true;
    }

    public boolean assignRegisteredMailDeliver(Mailman carrier, Inhabitant addressee, RegisteredMail mail) {
        if (mail.getCarrier() != null) {
            return false;
        }
        if (!carrier.getInhabitants().contains(addressee)) {
            return false;
        }
        mail.setCarrier(carrier);
        return true;
    }

    public List<RegisteredMail> getAllDeliveries() {
        return allDeliveries;
    }

    public List<RegisteredMail> getMailForInhabitant(Inhabitant inhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : getAllDeliveries()) {
            if (mail.getAddressee() == inhabitant) {
                result.add(mail);
            }
        }
        return result;
    }

    public List<RegisteredMail> getAllRegisteredMailForInhabitant(Inhabitant newInhabitant) {
        List<RegisteredMail> result = new ArrayList<>();
        for (RegisteredMail mail : getAllDeliveries()) {
            if (mail.getAddressee() == newInhabitant) {
                result.add(mail);
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:14:22
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:47: 错误: 需要'('
    public void setAddresssee Mailman carrier) {
                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:47: 错误: 需要';'
    public void setAddresssee Mailman carrier) {
                                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:57: 错误: 需要';'
    public RegisteredMail Mailman carrier, Inhabitant addressee, String content) {
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:57: 错误: 需要<标识符>
    public RegisteredMail Mailman carrier, Inhabitant addressee, String content) {
                                         ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:57: 错误: 需要';'
    public RegisteredMail Mailman carrier, Inhabitant addressee, String content) {
                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:57: 错误: 需要<标识符>
    public RegisteredMail Mailman carrier, Inhabitant addressee, String content) {
                                                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:57: 错误: 需要';'
    public RegisteredMail Mailman carrier, Inhabitant addressee, String content) {
                                                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample6\src\FJC.java:57: 错误: 需要<标识符>
    public RegisteredMail Mailman carrier, Inhabitant addressee, String content) {
                                                                               ^
8 个错误
=== END COMPILE LOG ===*/
