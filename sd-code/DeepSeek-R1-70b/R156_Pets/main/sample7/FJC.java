import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    /**
     * Retrieves a list of all pet names living in this house.
     * Returns null if there are no pets.
     * 
     * @return List of pet names or null
     */
    public List<String> getAllPetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names.isEmpty() ? null : names;
    }

    /**
     * Adds a pet to this house if it doesn't already belong to any house.
     * 
     * @param pet The pet to add
     * @return true if added successfully, false otherwise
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
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removePet(Pet pet) {
        if (!pets.remove(pet)) {
            return false;
        }
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type living in this house.
     * 
     * @param type The type of pets to retrieve
     * @return List of pets of the specified type
     */
    public List<Pet> getPetsByType(Pet.Type type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getType() == type) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return Number of pets, 0 if none
     */
    public int getPetCount() {
        return pets.size();
    }
}

class Pet {
    private String name;
    private Type type;
    private House house;

public Pet() {
        this.house = null;
    }
    public Pet(String name, Type type) {
        this.name = name;
        this.type = type;
        this.house = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Makes the pet create its specific noise.
     * 
     * @return A string representing the noise
     */
    public String makeNoise() {
        switch (type) {
            case DOG:
                return "barks";
            case CAT:
                return "meows";
            default:
                return "";
        }
    }

    enum Type {
        DOG, CAT
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:15:55
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
