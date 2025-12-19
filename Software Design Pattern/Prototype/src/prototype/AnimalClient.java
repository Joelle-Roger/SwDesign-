/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prototype;

/**
 *
 * @author Joelle Fouad Roger
 */
public class AnimalClient {
    private Animal prototype;
    
    
    //constructor
    public AnimalClient(Animal prototype){
        this.prototype = prototype;
    }
    
    public Animal createAnimal(){
        return prototype.clone();
    }
}
