/**
 * Represents a pet living in a house.
 */
class Pet {
    private String name;

public Pet() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Make the pet noise.
     * 
     * @return The noise made by the pet.
     */
    public String makeNoise() {
        if (this instanceof Dog) {
            return "Woof!";
        } else if (this instanceof Cat) {
            return "Meow!";
        } else {
            return "Unknown pet noise";
        }
    }
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
public Dog() {
}
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
public Cat() {
}
}

/**
 * Represents a house where pets live.
 */
class House {
    private List<Pet> pets;

public House() {
    }
    public List<Pet> getPets() {
        return pets;
    }

    /**
     * Retrieve a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names. Return null if there are no pets.
     */
    public List<String> getAllPetNames() {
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
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (pet instanceof Dog && pets.contains(pet)) {
            return false;
        } else if (pet instanceof Cat && pets.contains(pet)) {
            return false;
        } else if (pet.getName() == null) {
            return false;
        } else {
            pets.add(pet);
            return true;
        }
    }

    /**
     * Remove a specified pet from the house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to the house.
     */
    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pets.remove(pet);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in the
     * house.
     * 
     * @param type The type of pet (dog or cat).
     * @return A list of pets of the specified type. Return an empty list if there
     *         are no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("dog") && pet instanceof Dog) {
                petsByType.add(pet);
            } else if (type.equalsIgnoreCase("cat") && pet instanceof Cat) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Count the number of pets in the house.
     * 
     * @return The number of pets in the house. Return 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:32:21
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample2\src\FJC.java:46: 错误: 找不到符号
 * private List<Pet> pets;
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample2\src\FJC.java:48: 错误: 找不到符号
 * public List<Pet> getPets() {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample2\src\FJC.java:56: 错误: 找不到符号
 * public List<String> getAllPetNames() {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample2\src\FJC.java:102: 错误: 找不到符号
 * public List<Pet> getPetsByType(String type) {
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample2\src\FJC.java:60: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample2\src\FJC.java:60: 错误: 找不到符号
 * List<String> petNames = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample2\src\FJC.java:103: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 List
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample2\src\FJC.java:103: 错误: 找不到符号
 * List<Pet> petsByType = new ArrayList<>();
 * ^
 * 符号: 类 ArrayList
 * 位置: 类 House
 * 8 个错误
 * === END COMPILE LOG ===
 */
