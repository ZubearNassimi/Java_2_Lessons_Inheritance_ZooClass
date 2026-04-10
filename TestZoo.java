package Inheritance.ZooClass;
import java.util.*;

/**
 * This class +++Insert Description Here+++
 *
 * @author Zubear Nassimi
 */
public class TestZoo 
{
    public static void main(String[]args)
    {
        Animal rabbit = new Animal ("Rabbit");
        Animal deer   = new Animal ("Deer");
        Animal tiger  = new Animal ("Tiger");
        
        Cage cage0 = new Cage(0);
        Cage cage1 = new Cage(1);
        
        Zoo  zoo   = new Zoo("Sheridan Metropolitain Zoo");
        
        cage0.addAnimal (rabbit);
        cage0.addAnimal (deer);
        cage1.addAnimal (tiger);
        
        zoo.addCage (cage0);
        zoo.addCage (cage1);
        
        for (Cage cage : zoo.getCages()) //zoo get me your cages and for each cage do this.
        {
            System.out.println("Residents of cage " + cage.getNumber() + ":");
            for(Animal animal : cage.getAnimals())
            {
                System.out.println("    " + animal.toString());
            }
        }
        
        //ArrayList<String> list = new ArrayList<>(Arrays.asList(names));
    }

}

class Zoo
{
    String name;
    ArrayList<Cage> cages = new ArrayList<>();
    
    public Zoo(String name)                                                 //constructor
    {
        this.name = name;
    }
    
    public void addCage(Cage cage)                                          //setter
    {
        cages.add(cage);
    }
    
    public ArrayList<Cage> getCages()                                       //getter
    {
        return cages;
    }
}

class Cage
{
    int cageNumber;
    ArrayList<Animal> animals = new ArrayList<>();
    
    public Cage(int cageNumber)                                             //constructor
    {
        this.cageNumber = cageNumber;
    }
    
    public void addAnimal(Animal animal)                                    //setter
    {
        animals.add(animal);
    }
    
    public ArrayList<Animal> getAnimals()                                   //getter
    {
        return animals;
    }
    
    public int getNumber()                                                  //getter
    {
        return cageNumber;
    }
}

class Animal
{
    String name;
    
    public Animal(String name)                                              //constructor
    {
        this.name = name;
    }
    
    public String toString()
    {
        return name;
    }
}