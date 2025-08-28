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

// Dog class
class Dog extends Pet {
public Dog() {
    }
    public void makeNoise() {
        // Dog specific noise logic
    }
}

// Cat class
class Cat extends Pet {
public Cat() {
    }
    public void makeNoise() {
        // Cat specific noise logic
    }
}

// House class
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
     * 
     * @return List of pet names or null if there are no pets.
     */
public House() {
    }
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
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if the pet already
     *         belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (!pets.contains(pet) && pet.getName() != null) {
            pets.add(pet);
            return true;
        }
        return false;
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if the pet does not
     *         belong to the current house.
     */
    public boolean removePet(Pet pet) {
        return pets.remove(pet);
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a
     * particular house.
     * 
     * @param type The type of pet (dog or cat).
     * @return List of pets of the specified type or an empty list if there are no
     *         pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if ((type.equals("dog") && pet instanceof Dog) || (type.equals("cat") && pet instanceof Cat)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Count the number of pets in the house.
     * 
     * @return The number of pets in the house.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:47:41
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
