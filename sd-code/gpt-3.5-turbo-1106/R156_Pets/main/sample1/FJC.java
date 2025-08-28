import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names (dogs and cats) living in the house.
     *
     * @return A list of pet names living in the house. Return null if there are no
     *         pets.
     */
    public List<String> getAllPetNames() {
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
     *
     * @param pet The pet to be added to the house.
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to any house (including this one).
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
     * Remove a specified pet from its current house.
     *
     * @param pet The pet to be removed from the house.
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to the current house.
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
     * Retrieve a list of pets of a specific type (dog or cat) that live in the
     * house.
     *
     * @param type The type of pet (dog or cat).
     * @return A list of pets of the specified type that live in the house. Return
     *         an empty list if there are no pets of that type.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getType().equalsIgnoreCase(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    /**
     * Count the number of pets in the house.
     *
     * @return The number of pets in the house. Return 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}

class Pet {
    private String name;
    private String type;
    private House house;

public Pet() {
        this.house = null;
    }
    public Pet(String name, String type) {
        this.name = name;
        this.type = type;
        this.house = null;
    }

    // Getter and Setter methods for name, type, and house

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Tell the pet to make noise.
     *
     * @return A string message representing the noise made by the pet.
     */
    public String makeNoise() {
        if (type.equalsIgnoreCase("dog")) {
            return "Woof!";
        } else if (type.equalsIgnoreCase("cat")) {
            return "Meow!";
        } else {
            return "Unknown pet type";
        }
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:43:14
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
