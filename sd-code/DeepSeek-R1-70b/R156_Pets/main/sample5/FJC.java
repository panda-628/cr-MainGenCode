import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet that can be a dog or a cat.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a Pet with the given name.
     * 
     * @param name The name of the pet.
     */
public Pet() {
        this.house = null;
    }
    public Pet(String name) {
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
     * @param name The new name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the house where the pet resides.
     * 
     * @return The house where the pet resides.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet resides. This method is package-private and
     * should only be called by the House class.
     * 
     * @param house The house to set.
     */
    void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog, which is a type of pet.
 */
class Dog extends Pet {

    /**
     * Constructs a Dog with the given name.
     * 
     * @param name The name of the dog.
     */
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }
}

/**
 * Represents a cat, which is a type of pet.
 */
class Cat extends Pet {

    /**
     * Constructs a Cat with the given name.
     * 
     * @param name The name of the cat.
     */
public Cat() {
    }
    public Cat(String name) {
        super(name);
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
     * Adds a pet to this house if it doesn't already belong to another house or
     * this one.
     * 
     * @param pet The pet to add.
     * @return true if the pet was successfully added, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pets.contains(pet)) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a pet from this house if it belongs to this house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was successfully removed, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pet.getHouse() != this) {
            return false;
        }
        boolean removed = pets.remove(pet);
        if (removed) {
            pet.setHouse(null);
        }
        return removed;
    }

    /**
     * Retrieves a list of names of all pets in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getAllPetNames() {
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
     * Retrieves a list of pets of a specific type (dog or cat) in this house.
     * 
     * @param type The type of pet, either "dog" or "cat".
     * @return A list of pets of the specified type, or an empty list if none.
     */
    public List<Pet> getPetsOfType(String type) {
        List<Pet> result = new ArrayList<>();
        if (!type.equalsIgnoreCase("dog") && !type.equalsIgnoreCase("cat")) {
            return result;
        }
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equalsIgnoreCase("cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:12:30
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
