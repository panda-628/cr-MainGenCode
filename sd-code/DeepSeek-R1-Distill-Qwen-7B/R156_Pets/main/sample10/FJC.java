import java.util.*;

 class Pet {
    private final String name;
    private final House house;
    private final Set<House> houses;

public Pet() {
    }
    public Pet(String name, House house) {
        this.name = name;
        this.house = house;
        this.houses.add(house);
    }

    public String getName() {
        return name;
    }

    public House getHouse() {
        return house;
    }

    public boolean isInAnotherHouse() {
        return houses.size() > 1;
    }

    public boolean isCurrentHouse(Pet pet) {
        return this.house == pet.getHouse();
    }
}

 class House {
    private final Set<Pet> pets;

    public House() {
        this.pets = new HashSet<>();
    }

    public Set<Pet> getPets() {
        return this.pets;
    }

    public boolean add(Pet pet) {
        for (House other : this.pets.stream().mapToInt(house::id).collect(Collectors.toSet())).stream().sorted().map(House::id).collect(Collectors.toList())) {
            if (other != this && other.contains(pet)) {
                return false;
            }
        }
        this.pets.add(pet);
        return true;
    }

    public boolean remove(Pet pet) {
        if (!this.pets.stream().anyMatch(house -> house.contains(pet))) {
            return false;
        }
        for (House other : this.pets.stream().mapToInt(house::id).collect(Collectors.toSet())).stream().sorted().map(House::id).collect(Collectors.toList())) {
            if (other != this && other.contains(pet)) {
                return false;
            }
        }
        this.pets.remove(pet);
        return true;
    }

    public Set<Pet> getPetsOfType(String type) {
        Set<Pet> pets = new HashSet<>();
        for (Pet p : this.pets) {
            House house = p.getHouse();
            if (house.getName().equals(type)) {
                pets.add(p);
            }
        }
        return pets;
    }

    public int getCount() {
        return this.pets.size();
    }

    private boolean contains(Pet pet) {
        return pet.getHouse() == this;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:49:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R156_Pets_sample10\src\FJC.java:43: 错误: 非法的表达式开始
        for (House other : this.pets.stream().mapToInt(house::id).collect(Collectors.toSet())).stream().sorted().map(House::id).collect(Collectors.toList())) {
                                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R156_Pets_sample10\src\FJC.java:43: 错误: 需要';'
        for (House other : this.pets.stream().mapToInt(house::id).collect(Collectors.toSet())).stream().sorted().map(House::id).collect(Collectors.toList())) {
                                                                                                                                                            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R156_Pets_sample10\src\FJC.java:56: 错误: 非法的表达式开始
        for (House other : this.pets.stream().mapToInt(house::id).collect(Collectors.toSet())).stream().sorted().map(House::id).collect(Collectors.toList())) {
                                                                                              ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R156_Pets_sample10\src\FJC.java:56: 错误: 需要';'
        for (House other : this.pets.stream().mapToInt(house::id).collect(Collectors.toSet())).stream().sorted().map(House::id).collect(Collectors.toList())) {
                                                                                                                                                            ^
4 个错误
=== END COMPILE LOG ===*/
