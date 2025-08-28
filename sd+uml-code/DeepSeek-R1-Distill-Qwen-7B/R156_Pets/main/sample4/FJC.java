import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    public List<Pet> getPets() {
        return pets;
    }

    public boolean addPet(Pet pet) {
        for (Pet existing : this.pets) {
            if (existing.getName().equals(pet.getName())) {
                return false;
            }
        }
        if (pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        this.pets.add(pet);
        return true;
    }

    public boolean removePet(Pet pet) {
        for (int i = 0; i < this.pets.size(); i++) {
            Pet current = this.pets.get(i);
            if (current.getName().equals(pet.getName())) {
                current.setHouse(null);
                this.pets.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Pet> getPetsByType(String type) {
        List<Pet> pets = new ArrayList<>();
        for (Pet pet : this.pets) {
            if (pet instanceof Dog && type.equals("dog")) {
                pets.add(pet);
            } else if (pet instanceof Cat && type.equals("cat")) {
                pets.add(pet);
            }
        }
        return pets;
    }

    public int getPetCount() {
        return this.pets.size();
    }

    public List<String> retrievePetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : this.pets) {
            names.add(pet.getName());
        }
        return names.isEmpty() ? null : names;
    }
}

interface Pet {
    String getName();

    boolean setName(String newName);

    void setHouse(House house);
}

class Dog extends Pet {
    private House house;

    public Dog(House house) {
        this.house = house;
    }

    @Override
    public String getName() {
        return house != null ? house.getName() : "";
    }

    public boolean setName(String newName) {
        return super.setName(newName);
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class Cat extends Pet {
    private House house;

    public Cat(House house) {
        this.house = house;
    }

    @Override
    public String getName() {
        return house != null ? house.getName() : "";
    }

    public boolean setName(String newName) {
        return super.setName(newName);
    }

    public void setHouse(House house) {
        this.house = house;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 03:15:22
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:69: 错误: 此处不需要接口
 * class Dog extends Pet {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:90: 错误: 此处不需要接口
 * class Cat extends Pet {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:41: 错误: 不兼容的类型: Pet无法转换为Dog
 * if (pet instanceof Dog && type.equals("dog")) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:43: 错误: 不兼容的类型: Pet无法转换为Cat
 * } else if (pet instanceof Cat && type.equals("cat")) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:76: 错误: 方法不会覆盖或实现超类型的方法
 * 
 * @Override
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:78: 错误: 找不到符号
 * return house != null ? house.getName() : "";
 * ^
 * 符号: 方法 getName()
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:82: 错误: 找不到符号
 * return super.setName(newName);
 * ^
 * 符号: 变量 super
 * 位置: 类 Dog
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:97: 错误: 方法不会覆盖或实现超类型的方法
 * 
 * @Override
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:99: 错误: 找不到符号
 * return house != null ? house.getName() : "";
 * ^
 * 符号: 方法 getName()
 * 位置: 类型为House的变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample4\src\FJC.java:103: 错误: 找不到符号
 * return super.setName(newName);
 * ^
 * 符号: 变量 super
 * 位置: 类 Cat
 * 10 个错误
 * === END COMPILE LOG ===
 */
