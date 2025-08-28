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
     * @param house the house to retrieve pets from
     * @return a list of pet names, or null if no pets are present
     */
    public List<String> retrievePetNames(House house) {
        List<String> names = new ArrayList<>();
        for (Pet p : this.pets) {
            names.add(p.getName());
        }
        return names.isEmpty() ? null : names;
    }

    /**
     * Add a pet to the house. Return false if the pet already belongs to any house
     * (including this one); return true if the pet is added successfully.
     * 
     * @param pet the pet to add
     * @return true if added successfully, false otherwise
     */
    public boolean addPet(Pet pet) {
        if (this.pets.contains(pet)) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        this.pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Remove a specified pet from its current house. Return false if the pet does
     * not belong to the given house; return true if it is removed successfully.
     * 
     * @param pet   the pet to remove
     * @param house the house to remove from
     * @return true if removed successfully, false otherwise
     */
    public boolean removePet(Pet pet, House house) {
        if (this.pets.contains(pet)) {
            this.pets.remove(pet);
            pet.setHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a
     * particular house. Return an empty list if there are no pets of that type.
     * 
     * @param type  the type of pet to retrieve (dog or cat)
     * @param house the house to retrieve pets from
     * @return a list of pets of the specified type
     */
    public List<Pet> getPetsByType(String type, House house) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet p : this.pets) {
            if (type.equals("dog") && p instanceof Dog ||
                    type.equals("cat") && p instanceof Cat) {
                petsByType.add(p);
            }
        }
        return petsByType;
    }

    /**
     * Count the number of pets in a particular house.
     * 
     * @param house the house to count pets in
     * @return the count of pets in the house
     */
    public int getPetCount() {
        return this.pets.size();
    }
}

class Pet {
    private String name;

    public Pet(String name) {
        this.name = name;
    }

    /**
     * Get the name of the pet.
     * 
     * @return the name of the pet
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the pet.
     * 
     * @param newName the new name of the pet
     * @throws NullPointerException if newName is null
     */
    public void setName(String newName) {
        if (newName == null) {
            throw new NullPointerException("Name cannot be null");
        }
        this.name = newName;
    }

    /**
     * Get the house the pet belongs to.
     * 
     * @return the house the pet belongs to
     */
    public House getHouse() {
        return house;
    }

    /**
     * Set the house the pet belongs to.
     * 
     * @param house the house the pet belongs to
     */
    public void setHouse(House house) {
        this.house = house;
    }

    private House house;
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 03:15:49
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:62: 错误: 找不到符号
 * if (type.equals("dog") && p instanceof Dog ||
 * ^
 * 符号: 类 Dog
 * 位置: 类 House
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-
 * Distill-Qwen-7B\R156_Pets_sample1\src\FJC.java:63: 错误: 找不到符号
 * type.equals("cat") && p instanceof Cat) {
 * ^
 * 符号: 类 Cat
 * 位置: 类 House
 * 2 个错误
 * === END COMPILE LOG ===
 */
