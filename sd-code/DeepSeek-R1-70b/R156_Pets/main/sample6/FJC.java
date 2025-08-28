/**
 * Represents a pet that can live in a house. This is an abstract class
 * with methods common to both dogs and cats.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with the given name.
     * @param name The name of the pet. Must not be null.
     */
public Pet() {
        this.house = null;
    }
    public Pet(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
        this.name = name;
        this.house = null;
    }

    /**
     * Gets the name of the pet.
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * @param name The new name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the house this pet belongs to.
     * @return The house, or null if the pet has no house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house this pet belongs to. This method is called by the House class
     * when the pet is added or removed.
     * @param house The new house, or null if the pet is removed.
     */
    void setHouse(House house) {
        this.house = house;
    }

    /**
     * Gets the type of this pet. Subclasses should implement this to return "dog" or "cat".
     * @return The type of pet.
     */
    public abstract String getType();

    /**
     * Makes the pet create its typical noise.
     */
    public abstract void makeNoise();
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
    /**
     * Constructs a new Dog with the given name.
     * 
     * @param name The name of the dog.
     */
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "dog";
    }

    @Override
    public void makeNoise() {
        // Implementation of the noise a dog makes
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
    /**
     * Constructs a new Cat with the given name.
     * 
     * @param name The name of the cat.
     */
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "cat";
    }

    @Override
    public void makeNoise() {
        // Implementation of the noise a cat makes
    }
}

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain multiple pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new House with no pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to this house.
     * 
     * @param pet The pet to add. Must not be null and must not belong to any house.
     * @return true if the pet was successfully added, false if the pet already
     *         belongs to a house.
     * @throws IllegalArgumentException if pet is null.
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet cannot be null");
        }
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (this.pets.contains(pet)) {
            return false;
        }
        this.pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to remove. Must not be null and must belong to this house.
     * @return true if the pet was successfully removed, false otherwise.
     * @throws IllegalArgumentException if pet is null.
     */
    public boolean removePet(Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet cannot be null");
        }
        if (pet.getHouse() != this) {
            return false;
        }
        boolean removed = this.pets.remove(pet);
        if (removed) {
            pet.setHouse(null);
        }
        return removed;
    }

    /**
     * Retrieves a list of names of all pets living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getAllPetNames() {
        if (this.pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet pet : this.pets) {
            names.add(pet.getName());
        }
        return names;
    }

    /**
     * Retrieves a list of pets of the specified type living in this house.
     * 
     * @param type The type of pet, either "dog" or "cat". Case-insensitive.
     * @return A list of pets of the specified type. Empty list if none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        if (type == null) {
            return result;
        }
        String lowerType = type.toLowerCase();
        for (Pet pet : this.pets) {
            if (pet.getType().toLowerCase().equals(lowerType)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets, 0 if none.
     */
    public int countPets() {
        return this.pets.size();
    }

    public static void main(String[] args) {
        // Example usage:
        House house = new House();
        Dog dog = new Dog("Buddy");
        Cat cat = new Cat("Whiskers");

        house.addPet(dog);
        house.addPet(cat);

        System.out.println("All pet names: " + house.getAllPetNames());
        System.out.println("Number of pets: " + house.countPets());
        System.out.println("Dogs in house: " + house.getPetsByType("dog").size());
        System.out.println("Cats in house: " + house.getPetsByType("cat").size());

        house.removePet(dog);
        System.out.println("Pets after removing dog: " + house.countPets());
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:00:39
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample6\src\FJC.java:112: 错误: 需要
 * class、interface、enum 或 record
 * import java.util.ArrayList;
 * ^
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample6\src\FJC.java:113: 错误: 需要
 * class、interface、enum 或 record
 * import java.util.List;
 * ^
 * 2 个错误
 * === END COMPILE LOG ===
 */
