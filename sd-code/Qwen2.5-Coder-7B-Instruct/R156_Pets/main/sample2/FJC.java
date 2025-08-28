import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a house where pets can live.
 */
class House {
    private String name;
    private List<Pet> pets = new ArrayList<>();

    /**
     * Constructs a house with a specified name.
     * 
     * @param name The name of the house.
     */
public House() {
    }
    public House(String name) {
        this.name = name;
    }

    /**
     * Adds a pet to the house.
     * 
     * @param pet The pet to add.
     * @return true if the pet is added successfully, false if it already belongs to
     *         any house.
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
     * Removes a pet from the house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet is removed successfully, false if it does not belong
     *         to the given house.
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() == this) {
            pet.setHouse(null);
            pets.remove(pet);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of all pet names in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getPetNames() {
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
     * Retrieves a list of pets of a specific type in the house.
     * 
     * @param type The type of pet ("dog" or "cat").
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
     * Counts the number of pets in the house.
     * 
     * @return The number of pets in the house.
     */
    public int countPets() {
        return pets.size();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

/**
 * Represents a pet with a name and a house.
 */
abstract class Pet {
    private String name;
    private House house;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    public abstract void makeNoise();

    // Getters and Setters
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
 * Represents a dog that can make a noise.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("Woof!");
    }
}

/**
 * Represents a cat that can make a noise.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("Meow!");
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 00:41:11
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
