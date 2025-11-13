//package Lab;

public class OOP1MidTask2 {
    public static void main(String[] args){
        String name1="Shahir ";
        String name2="Mehedi";

        System.out.println("Que 1 : ");
        System.out.println(name1+name2);  //1

        System.out.println(" ");

        String ProductName="Phone";
        int ProductId=42207;

        System.out.println("Que 2 : ");
        System.out.println("Product code : "+ProductName+ProductId); //2
        
        System.out.println(" ");

        String email="shahir0571@gmail.com";
        String subString=email.substring(0,6);

        System.out.println("Que 3 : ");
        System.out.println("After Extract : "+subString); //3

        System.out.println(" ");

        String message= "Class schedule for tomorrow is at 8:30 AM";
        int total=message.length();
        System.out.println("Que 4 : ");
        System.out.println("Total charecters : "+total);

    }   
}
