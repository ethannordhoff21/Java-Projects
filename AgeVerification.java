import java.util.Scanner;
import java.util.Random;



public class AgeVerification {
    public static void main(String[] args) {


        Scanner keyboard = new Scanner(System.in); //import keyboard

       //********************************
       //Prompt user to enter their age 
       //********************************
        System.out.print("How old are you?: ");
        int age = keyboard.nextInt();

        //************************************************************************* 
        //While loop that takes in user input and determines if it is valid or not
        //if not valid it will ask the user for a valid number 
        //************************************************************************* 
        
        while (age < 1 || age > 119) {
            System.out.println("Invalid Age");
            System.out.println("Please enter a number between 1 and 119.");
            age = keyboard.nextInt();
        }
        System.out.println("Your age is " + age);
        

    }
}
