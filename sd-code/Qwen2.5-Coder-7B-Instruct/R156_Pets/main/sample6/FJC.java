import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a house that can have pets living in it.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to the house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to a house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        this.pets.add(pet);
        return true;
    }

    /**
     * Removes a pet from the house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        pet.setHouse(null);
        this.pets.remove(pet);
        return true;
    }

    /**
     * Retrieves a list of all pet names living in the house.
     * 
     * @return A list of pet names or null if there are no pets.
     */
    public List<String> getPetNames() {
        if (this.pets.isEmpty()) {
            return null;
        }
        return this.pets.stream().map(Pet::getName).collect(Collectors.toList());
    }

    /**
     * Retrieves a list of pets of a specific type that live in the house.
     * 
     * @param type The type of pet (dog or cat).
     * @return A list of pets of the specified type.
     */
    public List<Pet> getPetsByType(PetType type) {
        return this.pets.stream()
                .filter(pet -> pet.getType() == type)
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets.
     */
    public int countPets() {
        return this.pets.size();
    }

    // Getter and Setter for pets
    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

/**
 * Represents a pet that can be in a house.
 */
class Pet {
    private String name;
    private PetType type;
    private House house;

public Pet() {
    }
    public Pet(String name, PetType type) {
        this.name = name;
        this.type = type;
    }

    /**
     * Retrieves the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param name The name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the type of the pet.
     * 
     * @return The type of the pet.
     */
    public PetType getType() {
        return type;
    }

    /**
     * Sets the type of the pet.
     * 
     * @param type The type of the pet.
     */
    public void setType(PetType type) {
        this.type = type;
    }

    /**
     * Retrieves the house where the pet lives.
     * 
     * @return The house where the pet lives.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet lives.
     * 
     * @param house The house where the pet lives.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Enum representing the type of pet.
 */
enum PetType {
    DOG, CAT
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:39:59
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
