package Project;

import java.util.Scanner;

public class MortgageCalculatorV2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double salary = checkDouble(scanner,"Enter your monthly salary :  ");
        int credit = CheckCredit(scanner);

        if (credit < 300){
            System.out.println("Loan Request Denied ");
            System.out.println("Reason: Credit must be upper then 300 or equal to 300 ");
        }


        boolean criminal = checkCriminalRecord(scanner);

        if(criminal == true){
            System.out.println("Loan Request Denied ");
            System.out.println("Reason: For your criminal report ");
        }

        double loanAmmount = checkDouble(scanner, "Enter your desierd loan ammount ");

        if(2*salary < loanAmmount){
            System.out.println("Loan Request Denied ");
            System.out.println("Reason: Loan must be under 2 times your salary ");
        }

        double rateOfIneterest = checkDouble(scanner, "Enter annual interest rate (in %): ");

        double time = checkDouble(scanner, "Enter loan period in years : ");

        scanner.close();

        double mortgage = mortgageCalculate(loanAmmount, rateOfIneterest, time);

        System.out.println("=== Mortage Summary === ");
        System.out.println("Loan ammount : "+loanAmmount);
        System.out.println("Monthly Payment : "+mortgage);
        System.out.println("Total Payment : " + mortgage*time/12);
        System.out.println("Total Interest : " + ((mortgage*(time/12))-loanAmmount));
    }

    public static double checkDouble (Scanner scanner , String message) {
        double salary;

        while (true) {
            System.out.print(message);

            if (scanner.hasNextDouble()) {
                salary = scanner.nextDouble();
                break;
            } else {
                System.out.println("Please enter a numaric value.");
                scanner.next();  
            }
        }

        return salary;
    }

    public static int CheckCredit(Scanner scanner) {
        int credit;

        while(true){
            System.out.print("Enter your credit score : ");

            if(scanner.hasNextInt()){
                credit = scanner.nextInt();

                if(credit >= 0 && credit <= 500 ){
                    break;
                }

                else{
                    System.out.println("Please follow the range of 0 - 500 ");
                }
            }

            else{
                System.out.println("Please Enter a Numaric value ");
                scanner.next();
            }
        }

        return credit;
    }

    public static boolean checkCriminalRecord(Scanner scanner) { 
        boolean criminal;

        while(true){
            System.out.print("Do you have any criminal record ? (true/false) : ");

            if(scanner.hasNextBoolean()){
                criminal = scanner.nextBoolean();

                if(criminal == true){
                    return true;
                }

                else {
                    return false;
                }
             }

             else {
                System.out.println("Pleaese enter true or false ");
                scanner.next();
             }
        }
    }

    public static double mortgageCalculate (double p , double r , double n ){

        n = n*12;
        r = (r/100)/12;

        double mortgage = p * ((r*Math.pow(1+r, n))/(Math.pow(1+r,n)-1));

        return mortgage;
    }
}


