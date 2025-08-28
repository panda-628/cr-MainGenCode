import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
     * 
     * @return A list of pet names living in the house. Return null if there are no
     *         pets.
     */
    public List<String> retrievePetNames() {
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
     * @return Return false if the pet already belongs to any house; return true if
     *         the pet is added successfully.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to be removed.
     * @throws IllegalArgumentException if the pet does not belong to the given
     *                                  current house.
     */
    public void removePet(Pet pet) {
        if (!pets.contains(pet)) {
            throw new IllegalArgumentException("Pet does not belong to this house");
        }
        pets.remove(pet);
        pet.setHouse(null);
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a
     * particular house.
     * 
     * @param type The type of pet (dog or cat).
     * @return A list of pets of the specified type living in the house. Return an
     *         empty list if there are no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petList = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equalsIgnoreCase(type)) {
                petList.add(pet);
            }
        }
        return petList;
    }

    /**
     * Count the number of pets in a particular house.
     * 
     * @return The number of pets in the house. Return 0 if there are no pets.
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
            this.name = newName;
            return true;
        } else {
            return false;
        }
    }

    public void makeNoise() {
        // To be implemented by subclasses
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }
}

class Dog extends Pet {
    @Override
    public void makeNoise() {
        // Dog specific noise
    }
}

class Cat extends Pet {
    @Override
    public void makeNoise() {
        // Cat specific noise
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 05:08:59
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
