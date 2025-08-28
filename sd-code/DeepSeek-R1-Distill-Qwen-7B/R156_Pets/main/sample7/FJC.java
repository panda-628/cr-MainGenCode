import java.util.*;

abstract class Pet {
    public abstract String getName();

    public abstract String getType();

public Pet() {
    }
    public boolean isPet(String name) {
        for (House house : allHouses) {
            for (Pet petHouse : house.pets) {
                if (petHouse.getName().equals(name)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isDog() {
        return getType().equals("dog");
    }

    public boolean isCat() {
        return getType().equals("cat");
    }
}

class House {
    private final String name;
    private final Map<HouseKey, Pet> pets = new HashMap<>();
    private final List<House> allHouses;

public House() {
        this.allHouses = new ArrayList<>();
        this.pets = new HashSet<>();
    }
    public House(String name) {
        this.name = name;
        this.allHouses = new ArrayList<>();
        this.pets = new HashSet<>();
        this.allHouses.add(this);
    }

    public String getName() {
        return name;
    }

    public Set<Pet> getPets() {
        return new HashSet<>(pets);
    }

    public void addHouse(House other) {
        allHouses.add(other);
    }

    public List<House> getAllHouses() {
        return allHouses;
    }

    public boolean addPet(Pet pet) {
        for (House other : allHouses) {
            if (other != this && other.pets.contains(pet)) {
                return false;
            }
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        return true;
    }

    public boolean removePet(Pet pet, House house) {
        if (house.pets.contains(pet)) {
            house.pets.remove(pet);
            return true;
        }
        return false;
    }

    public List<String> getPetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : getPets()) {
            names.add(pet.getName());
        }
        names.sort(Comparator.naturalOrder());
        return names.isEmpty() ? null : names;
    }

    public List<String> getPetNamesByType(House house, String type) {
        List<String> names = new ArrayList<>();
        for (Pet pet : house.pets) {
            if (pet.getType().equals(type)) {
                names.add(pet.getName());
            }
        }
        names.sort(Comparator.naturalOrder());
        return names;
    }

    public int countPetsInHouse(House house) {
        return house.pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:48:55
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample7\src\FJC.java:29: 错误: 找不到符号
 * private final Map<HouseKey, Pet> pets = new HashMap<>();
 * ^
 * 符号: 类 HouseKey
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample7\src\FJC.java:8: 错误: 找不到符号
 * for (House house : allHouses) {
 * ^
 * 符号: 变量 allHouses
 * 位置: 类 Pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample7\src\FJC.java:9: 错误: pets 在 House 中是 private
 * 访问控制
 * for (Pet petHouse : house.pets) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample7\src\FJC.java:35: 错误: 无法为 final 变量 pets 分配值
 * this.pets = new HashSet<>();
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample7\src\FJC.java:84: 错误: for-each 不适用于表达式类型
 * for (Pet pet : house.pets) {
 * ^
 * 要求: 数组或 java.lang.Iterable
 * 找到: Map<HouseKey,Pet>
 * 5 个错误
 * === END COMPILE LOG ===
 */
