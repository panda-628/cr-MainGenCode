import java.util.ArrayList;
import java.util.List;

abstract class Pet {
    private String name;
    private House house;

    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String newName) {
        if (newName == null || newName.isEmpty()) {
            return false;
        }
        this.name = newName;
        return true;
    }

    public House getHouse() {
        return house;
    }

    protected void setHouse(House house) {
        this.house = house;
    }

    public abstract String makeNoise();
}

class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "bark";
    }
}

class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "meow";
    }
}

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of names of all pets in the house.
     * Returns null if there are no pets.
     * 
     * @return A list of pet names or null if none.
     */
    public List<String> retrievePetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names;
    }

    /**
     * Adds a pet to the house if it doesn't already belong to any house.
     * 
     * @param pet The pet to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pet.getHouse() != null) {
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
     * Removes a pet from the house.
     * 
     * @param pet The pet to remove.
     * @return true if removed, false if the pet doesn't belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (!pets.remove(pet)) {
            return false;
        }
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of the specified type in the house.
     * 
     * @param type The type, either "Dog" or "Cat".
     * @return A list of pets of the specified type, or empty list if none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equals("Dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equals("Cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets, 0 if none.
     */
    public int getPetCount() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-28 17:19:58
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
