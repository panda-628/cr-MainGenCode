import java.util.ArrayList;
import java.util.List;

// Pet class
class Pet {
    private String name;

public Pet() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

// House class
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names (dogs and cats) living in the house.
     * 
     * @return A list of pet names living in the house, or null if there are no
     *         pets.
     */
    public List<String> getAllPetNames() {
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames.isEmpty() ? null : petNames;
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to be added to the house.
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to another house.
     */
    public boolean addPet(Pet pet) {
        if (pet != null && !pets.contains(pet) && pet.getName() != null) {
            pets.add(pet);
            return true;
        }
        return false;
    }

    /**
     * Remove a specified pet from the house.
     * 
     * @param pet The pet to be removed from the house.
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to the house.
     */
    public boolean removePet(Pet pet) {
        return pets.remove(pet);
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in the
     * house.
     * 
     * @param type The type of pet (dog or cat).
     * @return A list of pets of the specified type living in the house, or an empty
     *         list if there are no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase("dog") && pet instanceof Dog) {
                petsByType.add(pet);
            } else if (type.equalsIgnoreCase("cat") && pet instanceof Cat) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Count the number of pets in the house.
     * 
     * @return The number of pets in the house, or 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}

// Dog class
class Dog extends Pet {
    // Additional properties and methods specific to dogs
public Dog() {
    }
}

// Cat class
class Cat extends Pet {
    // Additional properties and methods specific to cats
public Cat() {
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:46:50
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
