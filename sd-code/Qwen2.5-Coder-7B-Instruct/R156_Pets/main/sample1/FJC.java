import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house where pets can live.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names living in the specified house.
     * 
     * @return A list of pet names or null if there are no pets.
     */
public House() {
    }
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
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.remove(pet)) {
            return false;
        }
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type that live in the particular
     * house.
     * 
     * @param type The type of pet (either "dog" or "cat").
     * @return A list of pets of the specified type or an empty list if there are no
     *         pets of that type.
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
     * Counts the number of pets in the particular house.
     * 
     * @return The number of pets in the house.
     */
    public int countPets() {
        return pets.size();
    }
}

/**
 * Represents a generic pet that can be either a dog or a cat.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Retrieves the name of the pet.
     * 
     * @return The name of the pet.
     */
public Pet() {
    }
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

    /**
     * Makes the pet make noise.
     */
    public abstract void makeNoise();
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
    @Override
public Dog() {
    }
    public void makeNoise() {
        System.out.println("Woof!");
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
    @Override
public Cat() {
    }
    public void makeNoise() {
        System.out.println("Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:41:25
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
