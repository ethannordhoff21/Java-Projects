import java.util.Scanner;

public class SalesBonusCalcExam {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in); //import keyboard

        //**********************************
        //Promt user employee rank and sales
        //**********************************
        
        System.out.print("What is your current rank?: ");
        String rank = keyboard.nextLine();

        System.out.print("What are your sales?: ");
        double sales = keyboard.nextDouble();
        
        
        //**************************************** 
        // Calculate bonus based on rank and sales
        //**************************************** 
        
        double bonus;
        if (rank.equals("Junior")) { //if employee is a junior
            if (sales <= 10000) {
                bonus = sales * 0.05;
            } else { //if sales are not less than or equal to 10,000
                bonus = sales * 0.07;
            }
        } else if (rank.equals("Mid-level")) { // if employee is a mid-level
            if (sales <= 20000) {
                bonus = sales * 0.07;
            } else { //if sales are not less than or equal to 20,000
                bonus = sales * 0.10;
            }
        } else if (rank.equals("Senior")) { // if employee is a senior
            if (sales <= 30000) {
                bonus = sales * 0.10;
            } else { //if sales are not less than or equal to 30,000
                bonus = sales * 0.15;
            }
        } else { //if employee entered a rank that wasnt specified
            System.out.println("Invalid rank.");
            return;
        }
        
        
        //******************** 
        // Display user output
        //******************** 
        System.out.println("Employee Rank: " + rank);
        System.out.println("Total Sales: $" + sales);
        System.out.println("Bonus Amount: $" + bonus);











    }
    
}
