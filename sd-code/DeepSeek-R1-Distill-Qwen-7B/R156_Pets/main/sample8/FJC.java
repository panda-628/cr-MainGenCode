import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Pet {
    private String name;
    private String type;

public Pet() {
    }
    public Pet(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}

class House {
    private String name;
    private Set<Pet> pets;

public House() {
        this.pets = new HashSet<>();
    }
    public House(String name) {
        this.name = name;
        this.pets = new HashSet<>();
    }

    public boolean addPet(Pet pet) {
        if (allPets.contains(pet)) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        allPets.add(pet);
        return true;
    }

    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false;
        }
        pets.remove(pet);
        allPets.remove(pet);
        return true;
    }

    public List<String> getAllPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet p : pets) {
            names.add(p.getName());
        }
        return names;
    }

    public List<Pet> getPetsOfType(String type) {
        List<Pet> pets = new ArrayList<>();
        for (Pet p : pets) {
            if (p.getType().equals(type)) {
                pets.add(p);
            }
        }
        return pets;
    }

    public int getPetCount() {
        return pets.size();
    }

    private static final Set<Pet> allPets = new HashSet<>();
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 18:09:25
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
