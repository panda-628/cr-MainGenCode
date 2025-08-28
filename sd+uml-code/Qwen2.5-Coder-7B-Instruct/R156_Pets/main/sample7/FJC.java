import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have pets living in it.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new house.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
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
     * Adds a pet to this house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to a house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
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
     *         belong to this house.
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
     * Retrieves a list of pets of a specific type that live in this house.
     * 
     * @param type The type of pet to retrieve ("dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equalsIgnoreCase(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets.
     */
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Represents a pet with a name and a house.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new pet with the given name.
     * 
     * @param name The name of the pet.
     */
    public Pet(String name) {
        this.name = name;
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
     * @param newName The new name of the pet.
     * @return true if the name is set successfully, false if the name is empty.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes a noise based on the pet type.
     */
    public abstract void makeNoise();

    /**
     * Retrieves the house the pet belongs to.
     * 
     * @return The house the pet belongs to, or null if the pet does not belong to
     *         any house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house the pet belongs to.
     * 
     * @param house The house the pet belongs to.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog pet.
 */
class Dog extends Pet {
    /**
     * Constructs a new dog with the given name.
     * 
     * @param name The name of the dog.
     */
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes a noise (barks).
     */
    @Override
    public void makeNoise() {
        System.out.println("Woof!");
    }
}

/**
 * Represents a cat pet.
 */
class Cat extends Pet {
    /**
     * Constructs a new cat with the given name.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes a noise (meows).
     */
    @Override
    public void makeNoise() {
        System.out.println("Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 22:04:28
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
