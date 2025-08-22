import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        
        calculate();

    }

    //************************************ 
    //method to get a number from the user
    //************************************ 
    public static double getNumber(){
        Scanner keyboard = new Scanner(System.in);
        
        double number = keyboard.nextInt();
        return number;
    }

    //**************************************** 
    //method to get the operator from the user
    // (+,-,*,/)******************************
    public static String getOperator(){
        Scanner keyboard = new Scanner(System.in);

        String operator = keyboard.nextLine();

        String returnValue;
        if (operator.equals("+"))
            returnValue = operator;//add
        else if (operator.equals("-"))
            returnValue = operator;//subtract
        else if (operator.equals("/"))
            returnValue = operator;//divide
        else if (operator.equals("*"))
            returnValue = operator;//multiply
        else
            returnValue = "This is not a valid operator. Please enter (+, -, *, /).";
        
        return returnValue;
    }

    //******************************
    //method for additon opperation
    //****************************** 
    public static double add(double num1, double num2, String operator){
        double result = 0;

        if (operator.equals("+")) 
            result = num1 + num2;   //add

        return result;
    }

    //********************************* 
    //method for subtraction opperation
    //********************************* 
    public static double subtract(double num1, double num2, String operator){
        double result = 0;

        if (operator.equals("-"))
            result = num1 - num2;   //subtract

        return result;
    }

    //*********************************** 
    //method for multiplication operation
    //*********************************** 
    public static double multiply(double num1, double num2, String operator){
        double result = 0;

        if (operator.equals("*"))
            result = num1 * num2;   //multiply

        return result;
    }

    //***************************** 
    //method for division operation
    //***************************** 
    public static double divide(double num1, double num2, String operator){
        double result = 0;
        boolean isError;

        if (operator.equals("/") && num2 == 0){
            System.out.println("Error. Division by zero is not allowed.");
            calculate();
            return result; 
        } else
            result = num1 / num2;   //divide

        return result;
    }

    //******************************** 
    // create method to display result
    //******************************** 
    public static void displayResult(double num1, double num2, String operator, double result){

        System.out.println("The result of " + num1 + " " + operator + " " + num2 + " is " + result);

    }




    //******************************************
    //create a method to perform the calculation
    //******************************************
    public static void calculate(){
        //INPUT
        System.out.print("Enter 1st Number: ");
        double num1 = getNumber();
        System.out.print("Enter 2nd Number: ");
        double num2 = getNumber();

        String operator;
        do {
            System.out.print("Enter operator (+, -, *, /): ");
            operator = getOperator();
        } while (operator.equals("ERROR"));


        double result;
        if (operator.equals("+")) {
            result = add(num1, num2, operator);
        } else if (operator.equals("-")) {
            result = subtract(num1, num2, operator);
        } else if (operator.equals("*")) {
            result = multiply(num1, num2, operator);
        } else {
            result = divide(num1, num2, operator);
        }



        displayResult(num1, num2, operator, result);

    }


}

//**************
//in the division method i couldnt figure out how to keep the result from printing twice when you 
//hit the error message after dividing by zero
//************** */ */