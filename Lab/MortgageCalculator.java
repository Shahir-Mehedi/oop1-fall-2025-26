package Lab;

import java.util.Scanner;

public class MortgageCalculator {
    public static void main(String[] args ){
        Scanner scanner = new Scanner(System.in);

        double salary;

        while(true){
            System.out.print("Enter yout monthly salary : ");

            if(scanner.hasNextDouble()){
                salary = scanner.nextDouble();
                break;
            }

            else{
                System.out.println("Pleaese Enter a Number ");
                scanner.next();                
            }
        }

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
                System.out.println("Please Enter a Number ");
                scanner.next();
            }
        }

        double loanAmmount;

        while(true){
            System.out.print("Enter your desierd loan ammount : ");

            if(scanner.hasNextDouble()){
                loanAmmount = scanner.nextDouble();
                break;
            }

            else{
                System.out.println("Please Enter a Number ");
                scanner.next();
            }
        }

        double x2salary = salary*2;

        if(loanAmmount > x2salary){
            System.out.println("Loan Request Denied ");
            System.out.println("Reason: Loan must be under 2 times your salary ");
        }

        else{
            System.out.println("You are eligbale for loan.");
            System.out.println("Emter information for loan : ");

            double p = loanAmmount;

            System.out.print("Enter time for loan (Year): ");
            double time = scanner.nextDouble();
            System.out.print("Enter rate of interest : ");
            double rate = scanner.nextDouble();

            scanner.close();

            double n = time*12;

            double r = (rate/100)/12;

            double mortgage = p * ((r*Math.pow(1+r, n))/(Math.pow(1+r,n)-1));

            System.out.println();

            System.out.println("=== Mortage Summary === ");
            System.out.println("Loan ammount : "+p);
            System.out.println("Monthly Payment : "+mortgage);
            System.out.println("Total Payment : " + mortgage*n);
            System.out.println("Total Interest : " + ((mortgage*n)-p));
            
        }

    }

}

