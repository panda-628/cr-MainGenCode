import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain pets.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names in the house.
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
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to another house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        pets.add(pet);
        return true;
    }

    /**
     * Removes a specified pet from its current house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to the house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false;
        }
        pet.setHouse(null);
        pets.remove(pet);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type in the house.
     * 
     * @param type The type of pet ("dog" or "cat").
     * @return A list of pets of the specified type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet instanceof Dog && "dog".equalsIgnoreCase(type)) {
                petsByType.add(pet);
            } else if (pet instanceof Cat && "cat".equalsIgnoreCase(type)) {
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

/**
 * Represents an abstract pet with a name and a house.
 */
abstract class Pet {
    private String name;
    private House house;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Retrieves the pet's name.
     * 
     * @return The pet's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the pet's house.
     * 
     * @return The pet's house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the pet's house.
     * 
     * @param house The pet's house.
     */
    protected void setHouse(House house) {
        this.house = house;
    }

    /**
     * Makes the pet make a noise.
     * 
     * @return A string representing the pet's noise.
     */
    public abstract String makeNoise();
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes the dog make a noise.
     * 
     * @return The string "Woof!".
     */
    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes the cat make a noise.
     * 
     * @return The string "Meow!".
     */
    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:44:45
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
