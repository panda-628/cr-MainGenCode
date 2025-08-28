import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet that can be either a Dog or a Cat. Each pet has a name and
 * belongs to a house.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with the given name.
     * 
     * @param name The name of the pet. Must not be null or empty.
     */
    public Pet(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name must not be null or empty.");
        }
        this.name = name;
        this.house = null;
    }

    /**
     * Gets the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param newName The new name. Must not be null or empty.
     * @return true if the name was successfully set; false otherwise.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Gets the house where the pet resides.
     * 
     * @return The house; null if the pet does not belong to any house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet resides. Used internally by the House class.
     * 
     * @param house The house to set.
     */
    void setHouse(House house) {
        this.house = house;
    }

    /**
     * Makes the pet produce its sound.
     * 
     * @return The sound produced by the pet.
     */
    public abstract String makeNoise();
}

/**
 * Represents a dog, which is a type of pet.
 */
class Dog extends Pet {
    /**
     * Constructs a new Dog with the given name.
     * 
     * @param name The name of the dog.
     */
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat, which is a type of pet.
 */
class Cat extends Pet {
    /**
     * Constructs a new Cat with the given name.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}

/**
 * Represents a house that can contain multiple pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new House with an empty list of pets.
     */
    public House() {
        pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of names of all pets in the house.
     * 
     * @return A list of pet names; null if there are no pets.
     */
    public List<String> retrievePetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names;
    }

    /**
     * Adds a pet to the house if it doesn't already belong to another house or this
     * one.
     * 
     * @param pet The pet to add.
     * @return true if the pet was added successfully; false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pets.contains(pet)) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a pet from the house if it belongs to this house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was removed successfully; false otherwise.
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
     * Retrieves a list of pets of a specific type (Dog or Cat) in the house.
     * 
     * @param type The type of pet to retrieve ("Dog" or "Cat").
     * @return A list of pets of the specified type; empty list if none found.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equals("Dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equals("Cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Gets the number of pets in the house.
     * 
     * @return The number of pets; 0 if there are none.
     */
    public int getPetCount() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 17:08:47
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample1\src\FJC.java:100: 错误: 需要
 * class、interface、enum 或 record
 * import java.util.ArrayList;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample1\src\FJC.java:101: 错误: 需要
 * class、interface、enum 或 record
 * import java.util.List;
 * ^
 * 2 个错误
 * === END COMPILE LOG ===
 */
