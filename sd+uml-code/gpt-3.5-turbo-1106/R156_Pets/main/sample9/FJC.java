import java.util.ArrayList;
import java.util.List;

 class House {
    private List<Pet> pets;

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
     * @return List of pet names, or null if there are no pets.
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
     * Add a pet to the house.
     * @param pet The pet to be added.
     * @return true if the pet is added successfully, false if the pet already belongs to any house.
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
     * Remove a specified pet from its current house.
     * @param pet The pet to be removed.
     * @return true if the pet is removed successfully, false if the pet does not belong to the given current house.
     */
    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pet.setHouse(null);
            pets.remove(pet);
            return true;
        }
        return false;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a particular house.
     * @param type The type of pet (dog or cat).
     * @return List of pets of the specified type, or an empty list if there are no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> specificTypePets = new ArrayList<>();
        for (Pet pet : pets) {
            if ((pet instanceof Dog && type.equals("dog")) || (pet instanceof Cat && type.equals("cat"))) {
                specificTypePets.add(pet);
            }
        }
        return specificTypePets;
    }

    /**
     * Count the number of pets in a particular house.
     * @return The number of pets in the house, or 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }
}

abstract class Pet {
    private String name;
    private House house;

    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        if (newName != null && !newName.isEmpty()) {
            name = newName;
            return true;
        }
        return false;
    }

    public void makeNoise() {
        // Implementation of making noise
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House newHouse) {
        house = newHouse;
    }
}

class Dog extends Pet {
    // Additional properties and methods specific to Dog
}

class Cat extends Pet {
    // Additional properties and methods specific to Cat
}
/*=== COMPILE LOG ===
2025-06-29 05:06:50
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
