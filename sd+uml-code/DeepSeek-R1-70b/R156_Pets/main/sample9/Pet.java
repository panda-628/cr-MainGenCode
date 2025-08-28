import java.util.ArrayList;
import java.util.List;

public abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    public House getHouse() {
        return house;
    }

    protected void setHouse(House house) {
        this.house = house;
    }

    public abstract void makeNoise();
}

class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for dog's sound
    }
}

class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Implementation for cat's sound
    }
}

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of names of all pets in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names.isEmpty() ? null : names;
    }

    /**
     * Adds a pet to the house if it doesn't belong to any house.
     * 
     * @param pet The pet to add.
     * @return true if the pet was added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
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
     * Removes a specified pet from its current house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was removed successfully, false otherwise.
     */
    public boolean removePet(Pet pet) {
        boolean removed = this.pets.remove(pet);
        if (removed) {
            pet.setHouse(null);
        }
        return removed;
    }

    /**
     * Retrieves a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet, either "dog" or "cat".
     * @return A list of pets of the specified type, or an empty list if there are
     *         none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        type = type.toLowerCase();
        for (Pet pet : pets) {
            if (type.equals("dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equals("cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets, which is 0 if there are no pets.
     */
    public int getPetCount() {
        return this.pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 17:08:53
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample9\src\FJC.java:4: 错误: 类 Pet 是公共的, 应在名为
 * Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
