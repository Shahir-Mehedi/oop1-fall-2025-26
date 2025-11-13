package Lab;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args ){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enetr the Celcious temperature : ");
        double temC=scanner.nextDouble();
        double temF=(temC*9/5)+32;
        System.out.println("Temperature Fehrenheit :"+temF);


    }
    
}
