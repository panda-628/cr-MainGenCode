import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    public boolean addPet(Pet pet) {
        for (Pet p : get Pets()) {
            if (p.equals(pet)) {
                return false;
            }
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        return true;
    }

    public boolean removePet(Pet pet) {
        for (Pet p : get Pets()) {
            if (p.equals(pet)) {
                pets.remove(pet);
                return true;
            }
        }
        return false;
    }

    public List<Pet> getPetsByType(String type) {
        List<Pet> pets = new ArrayList<>();
        for (Pet p : get Pets()) {
            if (p.getName().equals(type)) {
                pets.add(p);
            }
        }
        return pets;
    }

    public int getPetCount() {
        return pets.size();
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
        this.house = null;
    }

    public Pet(String name, House house) {
        this.name = name;
        this.house = house;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    // Abstract methods
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 03:15:37
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:12: 错误: 需要')'
 * for (Pet p : get Pets()) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:12: 错误: 需要';'
 * for (Pet p : get Pets()) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:22: 错误: 需要')'
 * for (Pet p : get Pets()) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:22: 错误: 需要';'
 * for (Pet p : get Pets()) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:33: 错误: 需要')'
 * for (Pet p : get Pets()) {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample9\src\FJC.java:33: 错误: 需要';'
 * for (Pet p : get Pets()) {
 * ^
 * 6 个错误
 * === END COMPILE LOG ===
 */
