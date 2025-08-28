/**
 * Represents a Pet that can either be a Dog or a Cat.
 */
class Pet {
    private String name;
    private House currentHouse;

    /**
     * Constructor for a Pet.
     * 
     * @param name The name of the pet.
     */
public Pet() {
        this.currentHouse = null;
    }
    public Pet(String name) {
        this.name = name;
        this.currentHouse = null;
    }

    /**
     * Returns the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param name The new name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the current house of the pet.
     * 
     * @return The current house of the pet.
     */
    public House getCurrentHouse() {
        return currentHouse;
    }

    /**
     * Sets the current house of the pet.
     * 
     * @param currentHouse The new current house of the pet.
     */
    public void setCurrentHouse(House currentHouse) {
        this.currentHouse = currentHouse;
    }

    /**
     * Makes the pet make noise.
     * 
     * @return A message indicating the pet is making noise.
     */
    public String makeNoise() {
        return "Pet";
    }
}

/**
 * Represents a Dog, a type of pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes the dog make noise.
     * 
     * @return A message indicating the dog is barking.
     */
    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a Cat, a type of pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes the cat make noise.
     * 
     * @return A message indicating the cat is meowing.
     */
    @Override
    public String makeNoise() {
        return "Meow!";
    }
}

/**
 * Represents a House that can have pets living in it.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructor for a House.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names living in the house.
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
     * Adds a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false;
        }
        pet.setCurrentHouse(this);
        pets.add(pet);
        return true;
    }

    /**
     * Removes a specified pet from its current house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (pet.getCurrentHouse() != this) {
            return false;
        }
        pet.setCurrentHouse(null);
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type that live in the house.
     * 
     * @param petType The type of pet (Dog or Cat).
     * @return A list of pets of the specified type.
     */
    public List<Pet> getPetsByType(String petType) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (petType.equalsIgnoreCase("Dog") && pet instanceof Dog) {
                petsByType.add(pet);
            } else if (petType.equalsIgnoreCase("Cat") && pet instanceof Cat) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets in the house.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:28:54
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample8\src\FJC.java:98: 错误: 找不到符号
 * private List<Pet> pets;
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample8\src\FJC.java:111: 错误: 找不到符号
 * public List<String> getPetNames() {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample8\src\FJC.java:155: 错误: 找不到符号
 * public List<Pet> getPetsByType(String petType) {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample8\src\FJC.java:104: 错误: 找不到符号
 * this.pets = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample8\src\FJC.java:115: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample8\src\FJC.java:115: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample8\src\FJC.java:156: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-
 * Coder-7B-Instruct\R156_Pets_sample8\src\FJC.java:156: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * 8 个错误
 * === END COMPILE LOG ===
 */
