import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new House with an empty list of pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names.isEmpty() ? null : names;
    }

    /**
     * Adds a pet to this house.
     * 
     * @param pet The pet to add.
     * @return true if the pet was added successfully, false if the pet already
     *         belongs to another house or is already in this house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pets.contains(pet)) {
            return false;
        }
        pet.setHouse(this);
        return pets.add(pet);
    }

    /**
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was successfully removed, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (pets.remove(pet)) {
            pet.setHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of pets of a specific type (Dog or Cat) that live in this
     * house.
     * 
     * @param type The type of pet to retrieve, either "Dog" or "Cat".
     * @return A list of pets of the specified type, or an empty list if there are
     *         none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        if (type == null) {
            return result;
        }
        for (Pet pet : pets) {
            if (type.equals("Dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equals("Cat") && pet instanceof Cat) {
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
    public int getPetCount() {
        return pets.size();
    }
}

/**
 * Abstract class representing a pet with a name and the ability to make noise.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with the given name.
     * 
     * @param name The name of the pet.
     */
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the pet.
     * 
     * @return The pet's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param newName The new name for the pet.
     * @return true if the name was successfully changed, false if the new name is
     *         invalid.
     */
    public boolean setName(String newName) {
        if (newName != null && !newName.isEmpty()) {
            this.name = newName;
            return true;
        }
        return false;
    }

    /**
     * Makes the pet produce its characteristic noise.
     * 
     * @return The noise the pet makes.
     */
    public abstract String makeNoise();

    /**
     * Gets the house where this pet resides.
     * 
     * @return The house, or null if the pet does not belong to any house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house for this pet.
     * 
     * @param house The house to associate with this pet.
     */
    public void setHouse(House house) {
        this.house = house;
    }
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
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Bark";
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
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 17:23:17
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
