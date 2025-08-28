import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet living in a house.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a pet with a given name.
     * 
     * @param name The name of the pet.
     */
public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Makes the pet produce its characteristic noise.
     * 
     * @return A string representing the noise made by the pet.
     */
    public abstract String makeNoise();

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
    /**
     * Constructs a dog with a given name.
     * 
     * @param name The name of the dog.
     */
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
    /**
     * Constructs a cat with a given name.
     * 
     * @param name The name of the cat.
     */
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}

/**
 * Represents a house where pets live.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a house with no pets initially.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to the house if it doesn't already belong to any house.
     * 
     * @param pet The pet to add.
     * @return True if the pet was added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false; // Pet already belongs to a house
        }
        pets.add(pet);
        pet.setHouse(this); // Update back-reference
        return true;
    }

    /**
     * Removes a specified pet from the house.
     * 
     * @param pet The pet to remove.
     * @return True if the pet was removed successfully, false if it doesn't belong
     *         to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null); // Clear back-reference
        return true;
    }

    /**
     * Retrieves the names of all pets living in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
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
     * Retrieves pets of a specific type living in the house.
     * 
     * @param type The type of pet to retrieve (e.g., Dog.class or Cat.class).
     * @return A list of pets of the specified type, or an empty list if none exist.
     */
    public <T extends Pet> List<T> getPetsByType(Class<T> type) {
        List<T> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.isInstance(pet)) {
                filteredPets.add(type.cast(pet));
            }
        }
        return filteredPets;
    }

    /**
     * Counts the number of pets living in the house.
     * 
     * @return The number of pets, or 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 10:13:02
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
