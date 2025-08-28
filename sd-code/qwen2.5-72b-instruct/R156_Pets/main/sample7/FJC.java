import java.util.ArrayList;
import java.util.List;

// Abstract class representing a generic pet
abstract class Pet {
    private String name;
    private House house;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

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

    // Abstract method for making noise
    public abstract String makeNoise();
}

// Concrete class representing a dog
class Dog extends Pet {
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

// Concrete class representing a cat
class Cat extends Pet {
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

// Class representing a house
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from its current house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of all pet names (dogs and cats) living in the specified
     * house.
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
     * Retrieves a list of pets of a specific type (dog or cat) that live in the
     * specified house.
     * 
     * @param petType The type of pet to retrieve (Dog.class or Cat.class).
     * @return A list of pets of the specified type, or an empty list if there are
     *         no pets of that type.
     */
    public <T extends Pet> List<T> getPetsByType(Class<T> petType) {
        List<T> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (petType.isInstance(pet)) {
                petsByType.add(petType.cast(pet));
            }
        }
        return petsByType;
    }

    /**
     * Counts the number of pets in the specified house.
     * 
     * @return The number of pets in the house, or 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }

    // Getter and setter for pets list
    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 10:19:14
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
