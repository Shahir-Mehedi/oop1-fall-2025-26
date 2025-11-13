package Lab;

import java.util.Scanner;

public class Task1 {
     public static void main(String[] args ){
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter student 1 score : ");
        double score1 = scanner.nextDouble();

        System.out.print("Enter student 2 score : ");
        double score2 = scanner.nextDouble();

        System.out.print("Enter student 3 score : ");
        double score3 = scanner.nextDouble();

        double avg=(score1+score2+score3)/3;

        System.out.print("The average number is : "+avg);
    
    
    } 
}
