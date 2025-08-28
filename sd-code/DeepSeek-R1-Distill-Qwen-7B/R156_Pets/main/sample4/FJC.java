import java.util.Set;
import java.util.ArrayList;
import java.util.List;

class House {
    private final Set<Pet> pets;

    public House() {
        this.pets = new HashSet<>();
    }

    public Set<Pet> getPets() {
        return pets;
    }

    public boolean addPet(Pet pet) {
        if (pets.contains(pet)) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        return true;
    }

    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pets.remove(pet);
            return true;
        } else {
            return false;
        }
    }

    public List<String> getPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet p : pets) {
            names.add(p.getName());
        }
        return names;
    }

    public int getPetCount() {
        return pets.size();
    }

    public void setPets(Set<Pet> pets) {
        this.pets = pets;
    }
}

class Pet {
    private final String name;
    private final House house;
    private final String type;

public Pet() {
    }
    public Pet(String name, House house, String type) {
        this.name = name;
        this.house = house;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getHouse() {
        return house;
    }

    public String getType() {
        return type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    public void setType(String type) {
        this.type = type;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:49:18
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:9: 错误: 找不到符号
 * this.pets = new HashSet<>();
 * ^
 * 符号: 类 HashSet
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:49: 错误: 无法为 final 变量 pets 分配值
 * this.pets = pets;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:69: 错误: 不兼容的类型:
 * House无法转换为String
 * return house;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:77: 错误: 无法为 final 变量 name 分配值
 * this.name = name;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:81: 错误: 无法为 final 变量 house 分配值
 * this.house = house;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:85: 错误: 无法为 final 变量 type 分配值
 * this.type = type;
 * ^
 * 6 个错误
 * === END COMPILE LOG ===
 */
