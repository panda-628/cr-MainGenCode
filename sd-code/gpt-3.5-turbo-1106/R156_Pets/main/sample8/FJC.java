import java.util.ArrayList;
import java.util.List;

// Pet class to represent both dogs and cats
class Pet {
    private String name;
    private House house;

public Pet() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    public void makeNoise() {
        // Implementation of making noise
    }
}

// House class to represent a house
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    public List<String> retrieveAllPetNames() {
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames.isEmpty() ? null : petNames;
    }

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

    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        pet.setHouse(null);
        pets.remove(pet);
        return true;
    }

    public List<Pet> retrievePetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet.getClass().getSimpleName().equalsIgnoreCase(type)) {
                petsByType.add(pet);
            }
        }
        return petsByType;
    }

    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:52:10
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
