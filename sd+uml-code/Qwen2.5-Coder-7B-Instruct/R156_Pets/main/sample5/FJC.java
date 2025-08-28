import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents a house where pets can live.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new house with an empty list of pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names (dogs and cats) living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        return pets.stream().map(Pet::getName).collect(Collectors.toList());
    }

    /**
     * Adds a pet to this house. Returns false if the pet already belongs to any
     * house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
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
     * Removes a specified pet from its current house. Returns false if the pet does
     * not belong to this house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (pets.remove(pet)) {
            pet.setHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of pets of a specific type (dog or cat) that live in this
     * house.
     * 
     * @param type The type of pet ("dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         none.
     */
    public List<Pet> getPetsByType(String type) {
        return pets.stream()
                .filter(pet -> pet.getClass().getSimpleName().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets.
     */
    public int getPetCount() {
        return pets.size();
    }

    /**
     * Gets the list of pets in this house.
     * 
     * @return The list of pets.
     */
    public List<Pet> getPets() {
        return pets;
    }

    /**
     * Sets the list of pets in this house.
     * 
     * @param pets The new list of pets.
     */
    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

/**
 * Represents an abstract pet with a name and a house.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new pet with a name and no house.
     * 
     * @param name The name of the pet.
     */
    public Pet(String name) {
        this.name = name;
        this.house = null;
    }

    /**
     * Retrieves the name of this pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of this pet.
     * 
     * @param newName The new name of the pet.
     * @return true if the name is changed successfully, false otherwise.
     */
    public boolean setName(String newName) {
        if (!name.equals(newName)) {
            name = newName;
            return true;
        }
        return false;
    }

    /**
     * Makes this pet make noise.
     */
    public abstract void makeNoise();

    /**
     * Retrieves the house where this pet lives.
     * 
     * @return The house, or null if the pet does not belong to any house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where this pet lives.
     * 
     * @param house The new house.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog with a name and a house.
 */
class Dog extends Pet {
    /**
     * Constructs a new dog with a name and no house.
     * 
     * @param name The name of the dog.
     */
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes this dog bark.
     */
    @Override
    public void makeNoise() {
        System.out.println("Woof!");
    }
}

/**
 * Represents a cat with a name and a house.
 */
class Cat extends Pet {
    /**
     * Constructs a new cat with a name and no house.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes this cat meow.
     */
    @Override
    public void makeNoise() {
        System.out.println("Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 22:04:50
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
