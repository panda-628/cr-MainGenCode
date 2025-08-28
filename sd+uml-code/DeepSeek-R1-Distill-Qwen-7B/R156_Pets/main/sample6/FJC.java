import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names in the house.
     * 
     * @return A list of pet names, null if empty.
     */
    public List<String> retrievePetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : this.pets) {
            names.add(pet.getName());
        }
        return names.isEmpty() ? null : names;
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (this.pets.contains(pet)) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        this.pets.add(pet);
        return true;
    }

    /**
     * Remove a pet from the house.
     * 
     * @param pet The pet to remove.
     * @return true if removed successfully, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (this.pets.contains(pet)) {
            this.pets.remove(pet);
            return true;
        }
        return false;
    }

    /**
     * Retrieve all pets of a specific type in the house.
     * 
     * @param type The type of pet to retrieve (Dog or Cat).
     * @return A list of pets of the specified type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> pets = new ArrayList<>();
        for (Pet pet : this.pets) {
            if (pet instanceof Dog && "Dog".equals(type)) {
                pets.add(pet);
            } else if (pet instanceof Cat && "Cat".equals(type)) {
                pets.add(pet);
            }
        }
        return pets;
    }

    /**
     * Get the number of pets in the house.
     * 
     * @return The count of pets, 0 if none.
     */
    public int getPetCount() {
        return this.pets.size();
    }

    public House getHouse(Pet pet) {
        return pet.getHouse();
    }
}

class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        setName(name);
    }

    /**
     * Get the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the pet.
     * 
     * @param newName The new name for the pet.
     * @return true if the name was successfully set.
     */
    public boolean setName(String newName) {
        if (newName != null) {
            this.name = newName;
            return true;
        }
        return false;
    }

    /**
     * Make noise of the pet.
     * 
     * @return A string representing the noise.
     */
    public String makeNoise() {
        return "Bark";
    }

    /**
     * Get the house associated with the pet.
     * 
     * @return The house associated with this pet.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Set the house associated with the pet.
     * 
     * @param house The house to which the pet is assigned.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 03:15:53
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample6\src\FJC.java:57: 错误: 找不到符号
 * if (pet instanceof Dog && "Dog".equals(type)) {
 * ^
 * 符号: 类 Dog
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample6\src\FJC.java:59: 错误: 找不到符号
 * } else if (pet instanceof Cat && "Cat".equals(type)) {
 * ^
 * 符号: 类 Cat
 * 位置: 类 House
 * 2 个错误
 * === END COMPILE LOG ===
 */
