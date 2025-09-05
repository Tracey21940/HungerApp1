/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerapp;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class HungerApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        
        System.out.println("Hi, what is your name?");
        String name = obj.nextLine();
        System.out.println("Hey " + name+ ", what is your favourite meal?");
        String favMeal = obj.nextLine();
        
        System.out.println(name + " are you hungry?");
        String hungry = obj.nextLine().toLowerCase();
        
//        while(hungry.equals("yes")){
//            System.out.println( name +" you can take another bite of your "+ favMeal);
            
            
//            System.out.println(name + " are you still hungry?");
//            hungry = obj.nextLine().toLowerCase();
//        }   
//        System.out.println("You  are full now.");
        
//        while(hungry.equalsIgnoreCase("yes") && !hungry.equalsIgnoreCase("no")){
//            System.out.println("Please select either YES or NO.");
//            System.out.println("You can take another bite of " + favMeal);
//            
//            System.out.println(name + " are you still hungry?");
//            hungry = obj.nextLine().toLowerCase();
//        }
//        
//        System.out.println("You  are full now.");
//    }
 while (!hungry.equals("no")) {
            if (hungry.equals("yes")) {
                System.out.println(name + ", you can take another bite of your " + favMeal);
            } else {
                System.out.println("Please select either YES or NO.");
            }

            System.out.println(name + ", are you still hungry? (yes/no)");
            hungry = obj.nextLine().toLowerCase();
        }

        System.out.println("You are full now.");
    }
}
