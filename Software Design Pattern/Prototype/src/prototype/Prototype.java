/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prototype;

/**
 *
 * @author Joelle Fouad Roger
 */
public class Prototype {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Animal dogProto = new Dog("Golden retriever");
        Animal catProto = new Cat("Black");
        
        AnimalClient dogClient = new AnimalClient(dogProto);
        AnimalClient catClient = new AnimalClient(catProto);
        
        Animal dog1= dogClient.createAnimal();
        Animal cat1 = catClient.createAnimal();
        
        dog1.makeSound();
        cat1.makeSound();
        
    }
    
}
