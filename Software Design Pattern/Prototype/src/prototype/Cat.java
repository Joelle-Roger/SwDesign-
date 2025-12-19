/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prototype;

/**
 *
 * @author Joelle Fouad Roger
 */
//concrete prototype 2
public class Cat implements Animal{
    private String color; //few edits
    
    //constructor
    public Cat(String color){
        this.color=color;
    }
    
    @Override 
    public Animal clone(){
        return new Cat(this.color);
    }
    
    @Override
    public void makeSound(){
    
        System.out.println("This " + color + " cat makes meow sound.");
    }
    
    
}
