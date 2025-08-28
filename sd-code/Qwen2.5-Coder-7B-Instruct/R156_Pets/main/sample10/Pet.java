/**
 * Represents the type of pet.
 */
enum PetType {
    DOG,
    CAT
}

/**
 * Represents a pet.
 */
public abstract class Pet {
    private String name;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract PetType getType();

    public abstract void makeNoise();
}

/**
 * Represents a dog.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public PetType getType() {
        return PetType.DOG;
    }

    @Override
    public void makeNoise() {
        System.out.println("Woof!");
    }
}

/**
 * Represents a cat.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public PetType getType() {
        return PetType.CAT;
    }

    @Override
    public void makeNoise() {
        System.out.println("Meow!");
    }
}

/**
 * Represents a house.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names living in the house.
     * 
     * @return A list of pet names or null if there are no pets.
     */
    public List<String> getPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames;
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false if it already belongs to
     *         any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getPets().contains(pet)) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false if it does not belong
     *         to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type that live in the house.
     * 
     * @param type The type of pet to retrieve.
     * @return A list of pets of the specified type.
     */
    public List<Pet> getPetsByType(PetType type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getType() == type) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Count the number of pets in the house.
     * 
     * @return The number of pets in the house.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:28:57
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:12: 错误: 类 Pet 是公共的, 应在名为
 * Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:74: 错误: 找不到符号
 * private List<Pet> pets;
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:84: 错误: 找不到符号
 * public List<String> getPetNames() {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:128: 错误: 找不到符号
 * public List<Pet> getPetsByType(PetType type) {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:77: 错误: 找不到符号
 * this.pets = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:88: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:88: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:101: 错误: 找不到符号
 * if (pet.getPets().contains(pet)) {
 * ^
 * 符号: 方法 getPets()
 * 位置: 类型为Pet的变量 pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:105: 错误: 找不到符号
 * pet.setHouse(this);
 * ^
 * 符号: 方法 setHouse(House)
 * 位置: 类型为Pet的变量 pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:119: 错误: 找不到符号
 * pet.setHouse(null);
 * ^
 * 符号: 方法 setHouse(<空值>)
 * 位置: 类型为Pet的变量 pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:129: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample10\src\FJC.java:129: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * 12 个错误
 * === END COMPILE LOG ===
 */
