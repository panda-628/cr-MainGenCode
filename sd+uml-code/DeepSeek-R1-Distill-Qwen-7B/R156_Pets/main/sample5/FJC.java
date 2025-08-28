import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets = new ArrayList<>();

    public List<String> retrievePetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names;
    }

    public boolean addPet(Pet pet) {
        for (Pet existing : pets) {
            if (existing.getName().equals(pet.getName())) {
                return false;
            }
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        return true;
    }

    public void removePet(Pet pet) {
        for (Pet existing : pets) {
            if (existing.getName().equals(pet.getName())) {
                pets.remove(existing);
                return;
            }
        }
    }

    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getType().equals(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    public int getPetCount() {
        return pets.size();
    }
}

abstract class Pet extends AbstractPet {
    private String name;
    private House house;

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
        return true;
    }

    public void makeNoise() {
        // Placeholder method
    }

    public House getHouse() {
        return house;
    }
}

class Dog extends Pet {
    public House getHouse() {
        return super.getHouse();
    }
}

class Cat extends Pet {
    public House getHouse() {
        return super.getHouse();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 03:15:47
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample5\src\FJC.java:49: 错误: 找不到符号
 * abstract class Pet extends AbstractPet {
 * ^
 * 符号: 类 AbstractPet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample5\src\FJC.java:37: 错误: 找不到符号
 * if (pet.getType().equals(type)) {
 * ^
 * 符号: 方法 getType()
 * 位置: 类型为Pet的变量 pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample5\src\FJC.java:59: 错误: 不兼容的类型: 意外的返回值
 * return true;
 * ^
 * 3 个错误
 * === END COMPILE LOG ===
 */
