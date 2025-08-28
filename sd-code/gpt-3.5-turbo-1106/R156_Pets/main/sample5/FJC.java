import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
     * 
     * @return A list of all pet names living in the house. Return null if there are
     *         no pets.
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
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        pets.add(pet);
        return true;
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to be removed.
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pet.setHouse(null);
            pets.remove(pet);
            return true;
        }
        return false;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a
     * particular house.
     * 
     * @param type The type of pet (dog or cat).
     * @return A list of pets of the specified type that live in the house. Return
     *         an empty list if there are no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getType().equalsIgnoreCase(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Count the number of pets in a particular house.
     * 
     * @return The number of pets in the house. Return 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}

class Pet {
    private String name;
    private String type;
    private House house;

public Pet() {
    }
    public Pet(String name, String type) {
        this.name = name;
        this.type = type;
    }

    // Getter and Setter for name, type, and house

    /**
     * Make the pet noise.
     * 
     * @return A string representing the noise made by the pet.
     */
    public String makeNoise() {
        if (this.type.equalsIgnoreCase("dog")) {
            return "Woof!";
        } else {
            return "Meow!";
        }
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:32:22
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample5\src\FJC.java:21: 错误: 找不到符号
 * petNames.add(pet.getName());
 * ^
 * 符号: 方法 getName()
 * 位置: 类型为Pet的变量 pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample5\src\FJC.java:32: 错误: 找不到符号
 * if (pet.getHouse() != null) {
 * ^
 * 符号: 方法 getHouse()
 * 位置: 类型为Pet的变量 pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample5\src\FJC.java:35: 错误: 找不到符号
 * pet.setHouse(this);
 * ^
 * 符号: 方法 setHouse(House)
 * 位置: 类型为Pet的变量 pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample5\src\FJC.java:47: 错误: 找不到符号
 * pet.setHouse(null);
 * ^
 * 符号: 方法 setHouse(<空值>)
 * 位置: 类型为Pet的变量 pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-
 * 1106\R156_Pets_sample5\src\FJC.java:62: 错误: 找不到符号
 * if (pet.getType().equalsIgnoreCase(type)) {
 * ^
 * 符号: 方法 getType()
 * 位置: 类型为Pet的变量 pet
 * 5 个错误
 * === END COMPILE LOG ===
 */
