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
     * Retrieves a list of names of all pets living in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
        if (this.pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet pet : this.pets) {
            names.add(pet.getName());
        }
        return names;
    }

    /**
     * Adds a pet to this house if it doesn't already belong to any house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet was successfully added, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pet.getHouse() != null) {
            return false;
        }
        if (this.pets.contains(pet)) {
            return false;
        }
        pet.setHouse(this);
        this.pets.add(pet);
        return true;
    }

    /**
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet was successfully removed, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (!this.pets.remove(pet)) {
            return false;
        }
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type (dog or cat) living in this house.
     * 
     * @param type The type of pet to retrieve ("dog" or "cat").
     * @return A list of pets of the specified type, or an empty list if there are none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        type = type.toLowerCase();
        for (Pet pet : this.pets) {
            if (type.equals("dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equals("cat") && pet instanceof Cat) {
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
        return this.pets.size();
    }
}

/**
 * Represents a pet that can make noise and belongs to a house.
 */
abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with the specified name.
     * 
     * @param name The name of the pet.
     */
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
        return this.name;
    }

    /**
     * Sets the name of the pet if the new name is valid.
     * 
     * @param newName The new name for the pet.
     * @return true if the name was successfully changed, false otherwise.
     */
    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    /**
     * Makes the pet produce its characteristic noise.
     * 
     * @return The noise made by the pet.
     */
    public abstract String makeNoise();

    /**
     * Gets the house where the pet currently resides.
     * 
     * @return The house, or null if the pet doesn't belong to any house.
     */
    public House getHouse() {
        return this.house;
    }

    /**
     * Sets the house for this pet. This method is typically called by the House class.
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
     * Constructs a new Dog with the specified name.
     * 
     * @param name The name of the dog.
     */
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
     * Constructs a new Cat with the specified name.
     * 
     * @param name The name of the cat.
     */
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:23:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
