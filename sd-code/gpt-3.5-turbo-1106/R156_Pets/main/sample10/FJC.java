import java.util.ArrayList;
import java.util.List;

class House {
    private List<Dog> dogs;
    private List<Cat> cats;

public House() {
    }
    public List<Dog> getDogs() {
        return dogs;
    }

    public void setDogs(List<Dog> dogs) {
        this.dogs = dogs;
    }

    public List<Cat> getCats() {
        return cats;
    }

    public void setCats(List<Cat> cats) {
        this.cats = cats;
    }

    /**
     * Retrieve a list of all pet names (dogs and cats) living in a specified house.
     * 
     * @param houseName The name of the house
     * @return A list of pet names living in the specified house
     */
    public List<String> getAllPetNames(String houseName) {
        List<String> petNames = new ArrayList<>();
        for (Dog dog : dogs) {
            petNames.add(dog.getName());
        }
        for (Cat cat : cats) {
            petNames.add(cat.getName());
        }
        return petNames;
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to be added
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to any house
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pet instanceof Dog) {
            dogs.add((Dog) pet);
        } else if (pet instanceof Cat) {
            cats.add((Cat) pet);
        }
        pet.setHouse(this);
        return true;
    }

    /**
     * Remove a specified pet from its current house.
     * 
     * @param pet The pet to be removed
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to the current house
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        if (pet instanceof Dog) {
            dogs.remove(pet);
        } else if (pet instanceof Cat) {
            cats.remove(pet);
        }
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieve a list of pets of a specific type (dog or cat) that live in a
     * particular house.
     * 
     * @param type The type of pet (dog or cat)
     * @return A list of pets of the specified type that live in the house
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> petsByType = new ArrayList<>();
        if (type.equals("dog")) {
            petsByType.addAll(dogs);
        } else if (type.equals("cat")) {
            petsByType.addAll(cats);
        }
        return petsByType;
    }

    /**
     * Count the number of pets in a particular house.
     * 
     * @return The number of pets in the house
     */
    public int countPets() {
        return dogs.size() + cats.size();
    }
}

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

    /**
     * Make the pet noise.
     * 
     * @return A string representing the noise made by the pet
     */
    public String makeNoise() {
        return "Generic pet noise";
    }
}

class Dog extends Pet {
    /**
     * Make the dog bark.
     * 
     * @return A string representing the bark made by the dog
     */
public Dog() {
    }
    public String makeNoise() {
        return "Woof!";
    }
}

class Cat extends Pet {
    /**
     * Make the cat meow.
     * 
     * @return A string representing the meow made by the cat
     */
public Cat() {
    }
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 15:47:29
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
