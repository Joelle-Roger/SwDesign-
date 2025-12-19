/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prototype;

/**
 *
 * @author Joelle Fouad Roger
 */
//Concrete Prototype 1
public class Dog implements Animal{
    private String breed; //few edit
    
    //constructor
    public Dog (String breed){
        this.breed = breed;
    }
    
    @Override
    public Animal clone(){
        return new Dog (this.breed);
    }
    
    @Override
    public void makeSound(){
        System.out.println("This " + breed + "Dog make woof sound.");
    }
}
