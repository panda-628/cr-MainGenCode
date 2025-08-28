import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Initializes a new House with an empty list of pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of names of all pets in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> retrievePetNames() {
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames.isEmpty() ? null : petNames;
    }

    /**
     * Adds a pet to the house if it doesn't already belong to another house.
     * 
     * @param pet The pet to add.
     * @return true if the pet was added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        this.pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from the house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was removed successfully, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (!this.pets.remove(pet)) {
            return false;
        }
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type (Dog or Cat) living in the house.
     * 
     * @param type The type of pet to retrieve ("Dog" or "Cat").
     * @return A list of pets of the specified type, or an empty list if there are
     *         none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        if (type.equals("Dog")) {
            for (Pet pet : pets) {
                if (pet instanceof Dog) {
                    result.add(pet);
                }
            }
        } else if (type.equals("Cat")) {
            for (Pet pet : pets) {
                if (pet instanceof Cat) {
                    result.add(pet);
                }
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int getPetCount() {
        return this.pets.size();
    }

    /**
     * Gets the list of pets in the house.
     * 
     * @return The list of pets.
     */
    public List<Pet> getPets() {
        return new ArrayList<>(this.pets);
    }

    /**
     * Sets the list of pets in the house.
     * 
     * @param pets The new list of pets.
     */
    public void setPets(List<Pet> pets) {
        this.pets.clear();
        this.pets.addAll(pets);
        for (Pet pet : pets) {
            pet.setHouse(this);
        }
    }
}

/**
 * Abstract class representing a pet with a name and a house.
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
        return this.name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param newName The new name for the pet.
     * @return true if the name was set successfully, false if the new name is
     *         invalid.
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
     * Gets the house where the pet lives.
     * 
     * @return The pet's house, or null if it doesn't belong to any house.
     */
    public House getHouse() {
        return this.house;
    }

    /**
     * Sets the house where the pet lives.
     * 
     * @param house The new house for the pet.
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

    /**
     * Makes the dog bark.
     * 
     * @return The sound a dog makes ("Woof").
     */
    @Override
    public String makeNoise() {
        return "Woof";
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

    /**
     * Makes the cat meow.
     * 
     * @return The sound a cat makes ("Meow").
     */
    @Override
    public String makeNoise() {
        return "Meow";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 17:22:59
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
