import java.util.ArrayList;
import java.util.List;

enum PetType {
    DOG,
    CAT
}

class Pet {
    private String name;
    private PetType type;
    private House house;

public Pet() {
        this.house = null;
    }
    public Pet(String name, PetType type) {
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

    public PetType getType() {
        return type;
    }

    public void setType(PetType type) {
        this.type = type;
    }

    public House getHouse() {
        return house;
    }

    protected void setHouse(House house) {
        this.house = house;
    }

    public String makeNoise() {
        switch (type) {
            case DOG:
                return "Woof";
            case CAT:
                return "Meow";
            default:
                return "";
        }
    }
}

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to this house if it doesn't belong to any other house.
     * 
     * @param pet the pet to add
     * @return true if the pet was successfully added, false otherwise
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
     * @param pet the pet to remove
     * @return true if the pet was successfully removed, false otherwise
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        if (pets.remove(pet)) {
            pet.setHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of all pet names living in this house.
     * 
     * @return A list of pet names. Returns null if there are no pets in the house.
     */
    public List<String> getAllPetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names.isEmpty() ? null : names;
    }

    /**
     * Retrieves a list of pets of a specific type living in this house.
     * 
     * @param type the type of pets to retrieve (DOG or CAT)
     * @return A list of pets of the specified type. Returns an empty list if there
     *         are no such pets.
     */
    public List<Pet> getPetsByType(PetType type) {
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
     * @return The number of pets. Returns 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:14:45
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
