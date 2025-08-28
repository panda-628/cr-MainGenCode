import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class House {
    private Set<House> ownedHouses;
    private List<Pet> pets;

    public House() {
        this.pets = new HashSet<>();
        this.ownedHouses = new HashSet<>();
    }

    public boolean add(Pet pet) {
        // Check if the Pet is already owned by any house
        if (ownedHouses.contains(getOwner())) {
            return false;
        }
        // Check if the Pet has a name
        if (pet.getName() == null) {
            return false;
        }
        // Check if the Pet is already in this house
        if (contains(pet)) {
            return false;
        }
        // Add the Pet to the house and update the owned Houses set
        pets.add(pet);
        ownedHouses.add(getOwner());
        return true;
    }

    public boolean remove(Pet pet) {
        House currentOwner = getOwner();
        // Check if the Pet is owned by this house
        if (!ownedHouses.contains(currentOwner)) {
            return false;
        }
        // Check if the Pet is in the house
        if (!contains(pet)) {
            return false;
        }
        // Remove the Pet from the house and the owned Houses set
        pets.remove(pet);
        ownedHouses.remove(currentOwner);
        return true;
    }

    public List<Pet> getPetsOfType(House house, String type) {
        if (house == null) {
            return null;
        }
        List<Pet> pets = new ArrayList<>();
        for (Pet pet : house.pets) {
            if (pet.getType.equals(type)) {
                pets.add(pet);
            }
        }
        return pets;
    }

    public int countPets(House house) {
        if (house == null) {
            return 0;
        }
        return house.pets.size();
    }

    private boolean contains(Pet pet) {
        return pets.contains(pet);
    }

    public House getOwner() {
        return owner;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:49:00
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:8: 错误: 找不到符号
 * private List<Pet> pets;
 * ^
 * 符号: 类 Pet
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:15: 错误: 找不到符号
 * public boolean add(Pet pet) {
 * ^
 * 符号: 类 Pet
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:30: 错误: 找不到符号
 * public boolean remove(Pet pet) {
 * ^
 * 符号: 类 Pet
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:46: 错误: 找不到符号
 * public List<Pet> getPetsOfType(House house, String type) {
 * ^
 * 符号: 类 Pet
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:66: 错误: 找不到符号
 * private boolean contains(Pet pet) {
 * ^
 * 符号: 类 Pet
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:50: 错误: 找不到符号
 * List<Pet> pets = new ArrayList<>();
 * ^
 * 符号: 类 Pet
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:51: 错误: 找不到符号
 * for (Pet pet : house.pets) {
 * ^
 * 符号: 类 Pet
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:71: 错误: 找不到符号
 * return owner;
 * ^
 * 符号: 变量 owner
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:75: 错误: 找不到符号
 * return name;
 * ^
 * 符号: 变量 name
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:79: 错误: 找不到符号
 * return type;
 * ^
 * 符号: 变量 type
 * 位置: 类 House
 * 10 个错误
 * === END COMPILE LOG ===
 */
