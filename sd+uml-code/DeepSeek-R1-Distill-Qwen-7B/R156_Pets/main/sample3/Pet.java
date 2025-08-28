import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    public List<Pet> getPets() {
        return this.pets;
    }

    private void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    public boolean addPet(Pet pet) {
        for (Pet existing : getPets()) {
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
        for (int i = 0; i < getPets().size(); i++) {
            if (getPets().get(i).getName().equals(pet.getName())) {
                getPets().remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Pet> getPetsByType(String type) {
        List<Pet> pets = new ArrayList<>();
        for (Pet pet : getPets()) {
            if (pet instanceof Dog && type.equals("dog")) {
                pets.add(pet);
            } else if (pet instanceof Cat && type.equals("cat")) {
                pets.add(pet);
            }
        }
        return pets;
    }

    public int getPetCount() {
        return getPets().size();
    }
}

public abstract class Pet {
    private String name;

    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        this.name = newName;
        return true;
    }

    public void makeNoise() {
        System.out.println("The " + getName() + " is making noise.");
    }

    public House getHouse() {
        return this.house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    public Dog(String name) {
        setName(name);
    }
}

class Cat extends Pet {
    public Cat(String name) {
        setName(name);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 03:15:32
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:57: 错误: 类 Pet 是公共的, 应在名为
 * Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:74: 错误: 找不到符号
 * return this.house;
 * ^
 * 符号: 变量 house
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample3\src\FJC.java:78: 错误: 找不到符号
 * this.house = house;
 * ^
 * 符号: 变量 house
 * 3 个错误
 * === END COMPILE LOG ===
 */
