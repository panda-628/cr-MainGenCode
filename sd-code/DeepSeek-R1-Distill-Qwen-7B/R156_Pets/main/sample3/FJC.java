import java.util.*;

class House {
    private final Map<House, Set<Pet>> petMap = new HashMap<>();
    private final Set<Pet> pets = new HashSet<>();

public House() {
    }
    public House(String name) {
        this.name = name;
    }

    public Set<Pet> getPets() {
        return new HashSet<>(pets);
    }

    public boolean addPet(Pet pet, House house) {
        if (house.getpetMap().containsKey(pet)) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        house.pets.add(pet);
        house.getpetMap().put(pet, house);
        return true;
    }

    public boolean removePet(Pet pet, House house) {
        if (!house.getpetMap().containsKey(pet)) {
            return false;
        }
        house.pets.remove(pet);
        house.getpetMap().remove(pet);
        return true;
    }

    public List<String> getPetNamesInHouse(House house) {
        Set<Pet> petSet = house.getpetMap().values();
        List<String> names = new ArrayList<>();
        for (Pet pet : petSet) {
            names.add(pet.getName());
        }
        if (names.isEmpty()) {
            return null;
        }
        return names;
    }

    public List<String> getPetTypesInHouse(House house) {
        Set<House, Set<Pet>> petMap = house.getpetMap();
        Set<String> types = new HashSet<>();
        for (Set<Pet> petsInHouse : petMap.values()) {
            for (Pet pet : petsInHouse) {
                types.add(pet.getType());
            }
        }
        return new ArrayList<>(types);
    }

    public int countPetsInHouse(House house) {
        return house.pets.size();
    }
}

class Pet {
    private final String name;
    private final String type;
    private final House house;

public Pet() {
    }
    public Pet(String name, String type, House house) {
        this.name = name;
        this.type = type;
        this.house = house;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public House getHouse() {
        return house;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:49:20
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:8: 错误: 找不到符号
 * this.name = name;
 * ^
 * 符号: 变量 name
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:16: 错误: 找不到符号
 * if (house.getpetMap().containsKey(pet)) {
 * ^
 * 符号: 方法 getpetMap()
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:20: 错误: 找不到符号
 * house.getpetMap().put(pet, house);
 * ^
 * 符号: 方法 getpetMap()
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:25: 错误: 找不到符号
 * if (!house.getpetMap().containsKey(pet)) {
 * ^
 * 符号: 方法 getpetMap()
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:29: 错误: 找不到符号
 * house.getpetMap().remove(pet);
 * ^
 * 符号: 方法 getpetMap()
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:34: 错误: 找不到符号
 * Set<Pet> petSet = house.getpetMap().values();
 * ^
 * 符号: 方法 getpetMap()
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:46: 错误: 类型变量数目错误; 需要1
 * Set<House, Set<Pet>> petMap = house.getpetMap();
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:46: 错误: 找不到符号
 * Set<House, Set<Pet>> petMap = house.getpetMap();
 * ^
 * 符号: 方法 getpetMap()
 * 位置: 类型为House的变量 house
 * 8 个错误
 * === END COMPILE LOG ===
 */
