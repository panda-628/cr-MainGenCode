import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Adds a pet to this house. Returns true if the pet was successfully added,
     * false otherwise.
     * 
     * @param pet The Pet object to add.
     */
    public boolean addPet(Pet pet) {
        if (this.pets.contains(pet)) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        this.pets.add(pet);
        return true;
    }

    /**
     * Removes a specified pet from this house. Returns true if the pet was
     * successfully removed, false otherwise.
     * 
     * @param pet The Pet object to remove.
     */
    public boolean removePet(Pet pet) {
        if (this.pets.contains(pet)) {
            this.pets.remove(pet);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of all pet names living in this house. Returns null if there
     * are no pets.
     * 
     * @return A list of pet names or null if there are no pets.
     */
    public List<String> getPetNames() {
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
     * Returns the number of pets in this house.
     * 
     * @return The count of pets in the house.
     */
    public int getPetsCount() {
        return this.pets.size();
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

    /**
     * Returns the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the type of the pet (either "dog" or "cat").
     * 
     * @return The type of the pet.
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param name The new name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the type of the pet.
     * 
     * @param type The new type of the pet.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Sets the house that the pet belongs to.
     * 
     * @param house The House to which the pet belongs.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 17:57:09
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
