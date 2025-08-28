import java.util.ArrayList;
import java.util.List;

 class House {
    private String name;
    private List<Pet> pets;

public House() {
        this.pets = new ArrayList<>();
    }
    public House(String name) {
        this.name = name;
        this.pets = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public boolean add(Pet pet) {
        if (this.pets.contains(pet)) {
            return false;
        }
        this.pets.add(pet);
        return true;
    }

    public boolean remove(Pet pet) {
        if (this.pets.contains(pet)) {
            this.pets.remove(pet);
            return true;
        } else {
            return false;
        }
    }

    public List<String> getPetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : this.pets) {
            names.add(pet.getName());
        }
        return names;
    }

    public int getPetCount() {
        return this.pets.size();
    }

    public List<String> getPetTypes(String type) {
        List<String> types = new ArrayList<>();
        for (Pet pet : this.pets) {
            if (pet.getType().equals(type)) {
                types.add(pet.getName());
            }
        }
        return types;
    }
}

 class Pet {
    private String name;
    private String type;
    private House house;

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

    public boolean isInHouse(House house) {
        return this.house == house;
    }

    public boolean add(House house) {
        if (house.contains(this)) {
            return false;
        }
        house.add(this);
        return true;
    }

    public boolean remove(House house) {
        if (house.contains(this)) {
            house.remove(this);
            return true;
        } else {
            return false;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:49:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R156_Pets_sample2\src\FJC.java:89: 错误: 找不到符号
        if (house.contains(this)) {
                 ^
  符号:   方法 contains(Pet)
  位置: 类型为House的变量 house
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R156_Pets_sample2\src\FJC.java:97: 错误: 找不到符号
        if (house.contains(this)) {
                 ^
  符号:   方法 contains(Pet)
  位置: 类型为House的变量 house
2 个错误
=== END COMPILE LOG ===*/
