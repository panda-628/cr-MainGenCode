import java.util.ArrayList;
import java.util.List;

// Pet class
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
        // Implementation of noise making
    }
}

// Dog class
class Dog extends Pet {
    // Additional properties and methods specific to Dog
public Dog() {
    }
}

// Cat class
class Cat extends Pet {
    // Additional properties and methods specific to Cat
public Cat() {
    }
}

// House class
class House {
    private List<Pet> pets = new ArrayList<>();

public House() {
    }
    public List<String> retrieveAllPetNames() {
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames.isEmpty() ? null : petNames;
    }

    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false;
        } else {
            pet.setHouse(this);
            pets.add(pet);
            return true;
        }
    }

    public boolean removePet(Pet pet) {
        if (pets.contains(pet)) {
            pet.setHouse(null);
            pets.remove(pet);
            return true;
        } else {
            return false;
        }
    }

    public List<Pet> retrievePetsByType(Class<? extends Pet> type) {
        List<Pet> typePets = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.isInstance(pet)) {
                typePets.add(pet);
            }
        }
        return typePets;
    }

    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:47:28
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
