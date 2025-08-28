import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class RegionalDirectorate {
    private final String code;
    private final String word;

public RegionalDirectorate() {
    }
    public RegionalDirectorate(String code, String word) {
        this.code = code;
        this.word = word;
    }

    public String getCode() {
        return code;
    }

    public String getWord() {
        return word;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setWord(String word) {
        this.word = word;
    }
}

 class Personnel {
    private String name;
    private String position;
    private Agency agency;

public Personnel() {
    }
    public Personnel(String name, String position, Agency agency) {
        this.name = name;
        this.position = position;
        this.agency = agency;
    }

    public String getName() {
        return name;
    }

    public String get Position() {
        return position;
    }

    public String get Agency() {
        return agency != null ? agency.getRegion() : null;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }
}

 class Agency {
    private Region region;
    private Set<Personnel> personnel;

public Agency() {
    }
    public Agency(Region region, Set<Personnel> personnel) {
        this.region = region;
        this.personnel = personnel;
    }

    public Region getRegion() {
        return region;
    }

    public Set<Personnel> getPersonnel() {
        return personnel;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public void setPersonnel(Set<Personnel> personnel) {
        this.personnel = personnel;
    }

    public boolean addPersonnel(Personnel personnel) {
        if (personnel == null) {
            return false;
        }
        if (this.getPersonnel().contains(personnel)) {
            return false;
        }
        this.getPersonnel().add(personnel);
        return true;
    }

    public boolean removePersonnel(Personnel personnel) {
        if (personnel == null || !this.getPersonnel().contains(personnel)) {
            return false;
        }
        this.getPersonnel().remove(personnel);
        return true;
    }
}

 class Region {
    private String directorateCode;
    private String directorateWord;
    private final Set<Agency> agencies;

public Region() {
    }
    public Region(RegionalDirectorate directorate, Set<Agency> agencies) {
        this.directorateCode = directorate.getCode();
        this.directorateWord = directorate.getWord();
        this.agencies = agencies;
    }

    public RegionalDirectorate getDirectorate() {
        return new RegionalDirectorate(directorateCode, directorateWord);
    }

    public String getDirectorateCode() {
        return directorateCode;
    }

    public String getDirectorateWord() {
        return directorateWord;
    }

    public void setDirectorate(RegionalDirectorate newDirectorate) {
        if (newDirectorate == null) {
            return false;
        }
        if (newDirectorate.getCode() == null || newDirectorate.getWord() == null) {
            return false;
        }
        if (newDirectorate.getCode().equals(directorateCode) && newDirectorate.getWord().equals(directorateWord)) {
            return false;
        }
        directorateCode = newDirectorate.getCode();
        directorateWord = newDirectorate.getWord();
        return true;
    }

    public boolean addAgency(Agency agency) {
        if (agency == null || agency.getRegion() != this) {
            return false;
        }
        if (this.agencies.contains(agency)) {
            return false;
        }
        this.agencies.add(agency);
        return true;
    }

    public boolean removeAgency(Agency agency) {
        if (agency == null || !this.agencies.contains(agency)) {
            return false;
        }
        this.agencies.remove(agency);
        return true;
    }

    public int getTotalPersonnel() {
        int total = 0;
        for (Agency agency : getAgencies()) {
            total += agency.getPersonnel().size();
        }
        return total;
    }

    public List<Personnel> retrievePersonnelByRegion(Region region) {
        if (region == null) {
            return null;
        }
        List<Personnel> personnel = new ArrayList<>();
        for (Agency agency : getAgencies()) {
            if (region.equals(agency.getRegion())) {
                personnel.addAll(agency.getPersonnel());
            }
        }
        return personnel;
    }

    public Set<Region> getRegions() {
        return new HashSet<>(getAgencies().stream().map(Region::class).collect(Collectors.toSet()));
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:39:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:47: 错误: 需要';'
    public String get Position() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:47: 错误: 方法声明无效; 需要返回类型
    public String get Position() {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:51: 错误: 需要';'
    public String get Agency() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:51: 错误: 方法声明无效; 需要返回类型
    public String get Agency() {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:192: 错误: 需要<标识符>
        return new HashSet<>(getAgencies().stream().map(Region::class).collect(Collectors.toSet()));
                                                                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R140_InformationSystem_sample1\src\FJC.java:192: 错误: 需要<标识符>
        return new HashSet<>(getAgencies().stream().map(Region::class).collect(Collectors.toSet()));
                                                                     ^
6 个错误
=== END COMPILE LOG ===*/
