public class Animal {
    private String animalName;
    private String ownerName;
    private int age;
    
    public Animal(String animalName, String ownerName, int age) {
        this.animalName = animalName;
        this.ownerName = ownerName;
        setAge(age);
    }
    public String getAnimalName() {
        return animalName;
    }
    
    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("age cant be negative");
        }
        this.age = age;
    }
    
    @Override
    public String toString() {
        return "Animal [name=" + animalName + ", owner=" + ownerName + ", age=" + age + "]";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Animal animal = (Animal) obj;
        return age == animal.age &&
               animalName.equals(animal.animalName) &&
               ownerName.equals(animal.ownerName);
    }
}


class Dog extends Animal {

    private String breed;
    
    public Dog(String animalName, String ownerName, int age, String breed) {
        super(animalName, ownerName, age);
        this.breed = breed;
    }
    public String getBreed() {
        return breed;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
    
    @Override
    public String toString() {
        return "Dog[name=" + getAnimalName() + ", owner=" + getOwnerName() + 
               ", age=" + getAge() + ", breed=" + breed + "]";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Dog dog = (Dog) obj;
        return breed.equals(dog.breed);
    }
}

class Main {
    public static void main(String[] args) {
        try {
            Animal animal1 = new Animal("Johnny", "Alice", 3);
            Animal animal2 = new Animal("Johnny", "Alice", 3);
            
            System.out.println("Animal 1: " + animal1);
            System.out.println("Animal 2: " + animal2);
            System.out.println("Animals are equal: " + animal1.equals(animal2));
            

            Dog dog1 = new Dog("Kind Dog", "Bob", 5, "Golden Retriever");
            Dog dog2 = new Dog("Kind Dog", "Bob", 5, "Golden Retriever");
            Dog dog3 = new Dog("EVIL dog", "Bob", 3, "EVIL dog breed");
            
            System.out.println("\nDog 1: " + dog1);
            System.out.println("Dog 2: " + dog2);
            System.out.println("Dog 3: " + dog3);
            System.out.println("Dogs 1 and 2 are equal: " + dog1.equals(dog2));
            System.out.println("Dogs 1 and 3 are equal: " + dog1.equals(dog3));
            

            Animal animalFromTheFuture = new Animal("Test", "Owner", -5);
            
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}