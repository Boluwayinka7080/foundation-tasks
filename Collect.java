import java.util.Scanner;
public class Collect{

        public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        double numberOne = input.nextDouble();
    
        System.out.print("Enter two numbers: ");
        double numberTwo = input.nextDouble();

        if(numberOne > numberTwo){ 
            System.out.println("Larger number is " + numberOne);
        }else{
            System.out.println("Larger number is " + numberTwo);
        }
        


}    
}
