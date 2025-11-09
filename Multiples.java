import java.util.Scanner;
public class Multiples{

    public static void main(String[] args){

    Scanner input = new Scanner(System.in);
    System.out.println("Enter two numbers");
    int numberOne = input.nextInt();
    System.out.println("The first number is " + numberOne);

    int numberTwo = input.nextInt();
    System.out.println("The second number is " + numberTwo);
    int oneSquare = numberOne * 3;
    System.out.println("The triple of numberOne is " + oneSquare);
    int twoSquare = numberTwo * 2;
    System.out.println("The square of numberTwo is " + twoSquare);
    if(oneSquare % twoSquare == 0){           
    System.out.println("oneSquare is a multiple of twoSquare");
    }
    else{
    System.out.println("oneSquare is not a multuple of twoSquare");
}

    }
}
