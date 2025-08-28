package personnel_management;

import java.util.ArrayList;
import java.util.List;

 class Region {
    private final List<Agency> agencies = new ArrayList<>();
    private final String directorateCode;
    private final String directorateWord;

public Region() {
    }
    public Region(String directorateCode, String directorateWord) {
        this.directorateCode = directorateCode;
        this.directorateWord = directorateWord;
    }

    public boolean setDirectorate(DIRECTORATE directorate) {
        if (directorate.code == null || directorate.word == null) {
            return false;
        }
        if (directorate.code.equals(directorateCode) && 
            directorate.word.equals(directorateWord)) {
            return false;
        }
        this.directorateCode = directorate.code;
        this.directorateWord = directorate.word;
        return true;
    }

    public boolean addAgency(Agency agency) {
        if (agency == null) {
            return false;
        }
        if (this.agencies.contains(agency)) {
            return false;
        }
        this.agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (!this.agencies.contains(agency)) {
            return false;
        }
        this.agencies.remove(agency);
        return true;
    }

    public List<Agency> getAgencies() {
        return this.agencies;
    }

    public String getDirectorateCode() {
        return directorateCode;
    }

    public String getDirectorateWord() {
        return directorateWord;
    }
}

 class Agency {
    private final List<Person> persons = new ArrayList<>();
    private final String name;

public Agency() {
    }
    public Agency(String name) {
        this.name = name;
    }

    public boolean addPerson(Person person) {
        if (person == null) {
            return false;
        }
        if (this.persons.contains(person)) {
            return false;
        }
        this.persons.add(person);
        return true;
    }

    public boolean removePerson(Person person) {
        if (!this.persons.contains(person)) {
            return false;
        }
        this.persons.remove(person);
        return true;
    }

    public List<Person> getPersons() {
        return new ArrayList<>(this.persons);
    }

    public String getName() {
        return name;
    }
}

 class Person {
    private final String name;
    private final int age;

public Person() {
    }
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:38:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample8\src\FJC.java:16: 错误: 找不到符号
    public boolean setDirectorate(DIRECTORATE directorate) {
                                  ^
  符号:   类 DIRECTORATE
  位置: 类 Region
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample8\src\FJC.java:24: 错误: 无法为 final 变量 directorateCode 分配值
        this.directorateCode = directorate.code;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample8\src\FJC.java:25: 错误: 无法为 final 变量 directorateWord 分配值
        this.directorateWord = directorate.word;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample8\src\FJC.java:115: 错误: 无法为 final 变量 name 分配值
        this.name = name;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample8\src\FJC.java:119: 错误: 无法为 final 变量 age 分配值
        this.age = age;
            ^
5 个错误
=== END COMPILE LOG ===*/
