package com.example邮区管理;

import java.util.ArrayList;
import java.util.List;

 class GeographicalArea {
    private List<Mailman> mailmen = new ArrayList<>();
    private List<Inhabitant> inhabitants = new ArrayList<>();

    public Mailman[] getMailmen() {
        return mailmen.toArray(new Mailman[0]);
    }

    public void setMailmen(Mailman[] mailmen) {
        List<Mailman> newMailmen = new ArrayList<>();
        for (Mailman existing : mailmen) {
            newMailmen.add(existing);
        }
        mailmen.clear();
        mailmen.addAll(newMailmen);
    }

    public Inhabitant[] getInhabitants() {
        return inhabitants.toArray(new Inhabitant[0]);
    }

    public void setInhabitants(Inhabitant[] inhabitants) {
        List<Inhabitant> newInhabitants = new ArrayList<>();
        for (Inhabitant existing : inhabitants) {
            newInhabitants.add(existing);
        }
        inhabitants.clear();
        inhabitants.addAll(newInhabitants);
    }

    public void addInhabitant(Inhabitant newInhabitant) {
        List<Inhabitant> newInhabitants = new ArrayList<>();
        newInhabitants.add(newInhabitant);
        inhabitants.add(newInhabitant);
        for (Inhabitant inhabitant : newInhabitants) {
            addRegisterMail(inhabitant);
        }
    }

    public boolean addInhabitant(Inhabitant newInhabitant) {
        List<Inhabitant> newInhabitants = new ArrayList<>();
        newInhabitants.add(newInhabitant);
        inhabitants.add(newInhabitant);
        for (Inhabitant inhabitant : newInhabitants) {
            addRegisterMail(inhabitant);
        }
        return true;
    }

    public void removeInhabitant(Inhabitant newInhabitant) {
        List<Inhabitant> filteredInhabitants = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            if (!inhabitant.equals(newInhabitant)) {
                filteredInhabitants.add(inhabitant);
            }
        }
        inhabitants.clear();
        inhabitants.addAll(filteredInhabitants);
        for (Inhabitant inhabitant : filteredInhabitants) {
            removeRegisterMail(inhabitant);
        }
    }

    public boolean removeInhabitant(Inhabitant newInhabitant) {
        List<Inhabitant> filteredInhabitants = new ArrayList<>();
        for (Inhabitant inhabitant : inhabitants) {
            if (!inhabitant.equals(newInhabitant)) {
                filteredInhabitants.add(inhabitant);
            }
        }
        if (filteredInhabitants.isEmpty()) {
            return false;
        }
        inhabitants.clear();
        inhabitants.addAll(filteredInhabitants);
        for (Inhabitant inhabitant : filteredInhabitants) {
            removeRegisterMail(inhabitant);
        }
        return true;
    }

    public void addMailman(Mailman newMailman) {
        List<Mailman> newMailmen = new ArrayList<>();
        newMailmen.add(newMailman);
        mailmen.add(newMailman);
    }

    public boolean addMailman(Mailman newMailman) {
        List<Mailman> newMailmen = new ArrayList<>();
        newMailmen.add(newMailman);
        mailmen.add(newMailman);
        return true;
    }

    public void removeMailman(Mailman mailmanToRemove, Mailman newMailman) {
        if (mailmen.isEmpty()) {
            return false;
        }
        if (!mailmanToRemove.equals(mailmanToRemove)) {
            return false;
        }
        if (!newMailman.equals(newMailman)) {
            return false;
        }
        List<Mailman> newMailmen = new ArrayList<>();
        for (Mailman mailman : mailmen) {
            if (!mailman.equals(mailmanToRemove)) {
                newMailmen.add(mailman);
            }
        }
        mailmen.clear();
        mailmen.addAll(newMailmen);
        for (Mailman mailman : newMailmen) {
            for (RegisteredMail mail : getAllDeliveries()) {
                if (mail.getCarrier().equals(mailman)) {
                    mail.setCarrier(newMailman);
                    Mailman addressee = mail.getAddressee();
                    if (addressee != null) {
                        Mailman carrier = mail.getCarrier();
                        mail.setAddressee(null);
                        addRegisterMail(addressee);
                        removeRegisterMail(mail.getAddressee());
                        mail.setCarrier(newMailman);
                    }
                }
            }
        }
        return true;
    }

    public Map<Inhabitant, Mailman> retrieveAllDeliveries() {
        Map<Inhabitant, Mailman> deliveries = new HashMap<>();
        for (Mailman carrier : mailmen) {
            for (RegisteredMail mail : getAllDeliveries()) {
                if (carrier.equals(mail.getCarrier())) {
                    Inhabitant addressee = mail.getAddressee();
                    if (addressee != null) {
                        Mailman newCarrier = mail.getCarrier();
                        Mailman newAddressee = addressee;
                        mail.setCarrier(null);
                        mail.setAddressee(null);
                        Mailman newCarrier = new Mailman();
                        Mailman newAddressee = new Mailman();
                        mail.setCarrier(newCarrier);
                        mail.setAddressee(newAddressee);
                        deliveries.put(newAddressee, newCarrier);
                    }
                }
            }
        }
        return deliveries;
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitant> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }

    public void addRegisterMail(Inhabitant addressee, Mailman carrier, RegisteredMail mail) {
        List<Inhabitants> newInhabitants = new ArrayList<>();
        newInhabitants.add(addressee);
        inhabitants.add(addressee);
        for (Inhabitant inhabitant : newInhabitants) {
            addIn-registerMail(inhabitant, carrier, mail);
        }
    }
/*=== COMPILE LOG ===
2025-06-29 03:13:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:164: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:173: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:182: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:191: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:200: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:209: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:218: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:227: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:236: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:245: 错误: 不是语句
            addIn-registerMail(inhabitant, carrier, mail);
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R150_Mailman_sample10\src\FJC.java:247: 错误: 进行语法分析时已到达文件结尾
    }
     ^
11 个错误
=== END COMPILE LOG ===*/
