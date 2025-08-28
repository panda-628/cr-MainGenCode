import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

enum PetType {
    DOG,
    CAT;

    private final String type;

    PetType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

class Pet {
    private final String name;
    private final PetType type;
    private House house;

public Pet() {
        this.house = null;
    }
    public Pet(String name, PetType type) {
        this.name = name;
        this.type = type;
        this.house = null;
    }

    public String getName() {
        return name;
    }

    public PetType getType() {
        return type;
    }

    public House getHouse() {
        return house;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(PetType type) {
        this.type = type;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class House {
    private final Integer houseID;
    private final String name;
    private final Set<Pet> pets;

    public House(Integer houseID, String name) {
        this.houseID = houseID;
        this.name = name;
        this.pets = new HashSet<>();
    }

    public Integer getHouseID() {
        return houseID;
    }

    public String getName() {
        return name;
    }

    public Set<Pet> getPets() {
        return pets;
    }

    public boolean addPet(Pet pet, House house) {
        if (pet.house != null) {
            return false;
        }
        if (pet.name() == null) {
            return false;
        }
        if (!house.contains(pet)) {
            return false;
        }
        pet.house = house;
        house.add(pet);
        return true;
    }

    public boolean addPet(House house, Pet pet) {
        if (pet.house != null) {
            return false;
        }
        if (!house.contains(pet)) {
            return false;
        }
        pet.house = house;
        house.add(pet);
        return true;
    }

    public boolean removePet(House house, Pet pet) {
        if (pet.house != house) {
            return false;
        }
        if (!house.contains(pet)) {
            return false;
        }
        house.remove(pet);
        return true;
    }

    public List<String> getPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.name);
        }
        return names;
    }

    public List<Pet> getPetTypes(PetType type) {
        List<Pet> pets = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.type.equals(type)) {
                pets.add(pet);
            }
        }
        return pets;
    }

    public int countPetsInHouse() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:48:43
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:7: 错误: 无法将枚举 PetType中的构造器
 * PetType应用到给定类型;
 * DOG,
 * ^
 * 需要: String
 * 找到: 没有参数
 * 原因: 实际参数列表和形式参数列表长度不同
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:8: 错误: 无法将枚举 PetType中的构造器
 * PetType应用到给定类型;
 * CAT;
 * ^
 * 需要: String
 * 找到: 没有参数
 * 原因: 实际参数列表和形式参数列表长度不同
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:45: 错误: 无法为 final 变量 name 分配值
 * this.name = name;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:49: 错误: 无法为 final 变量 type 分配值
 * this.type = type;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:81: 错误: house 在 Pet 中是 private
 * 访问控制
 * if (pet.house != null) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:84: 错误: 找不到符号
 * if (!house.contains(pet)) {
 * ^
 * 符号: 方法 contains(Pet)
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:87: 错误: house 在 Pet 中是 private
 * 访问控制
 * pet.house = house;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:88: 错误: 找不到符号
 * house.add(pet);
 * ^
 * 符号: 方法 add(Pet)
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:93: 错误: house 在 Pet 中是 private
 * 访问控制
 * if (pet.house != null) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:96: 错误: 找不到符号
 * if (!house.contains(pet)) {
 * ^
 * 符号: 方法 contains(Pet)
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:99: 错误: house 在 Pet 中是 private
 * 访问控制
 * pet.house = house;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:100: 错误: 找不到符号
 * house.add(pet);
 * ^
 * 符号: 方法 add(Pet)
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:105: 错误: house 在 Pet 中是
 * private 访问控制
 * if (pet.house != house) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:108: 错误: 找不到符号
 * if (!house.contains(pet)) {
 * ^
 * 符号: 方法 contains(Pet)
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:111: 错误: 找不到符号
 * house.remove(pet);
 * ^
 * 符号: 方法 remove(Pet)
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:121: 错误: name 在 Pet 中是 private
 * 访问控制
 * names.add(pet.name);
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:129: 错误: type 在 Pet 中是 private
 * 访问控制
 * if (pet.type.equals(type)) {
 * ^
 * 17 个错误
 * === END COMPILE LOG ===
 */
