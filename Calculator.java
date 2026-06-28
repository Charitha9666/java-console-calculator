import java.util.Scanner;
public class Calculator {
    public static double add(double a,double b){
        return a+b;
    }
    public static double subtract(double a,double b){
        return a-b;
    }
    public static double multiply(double a,double b){
        return a*b;
    }
    public static double division(double a,double b){
        if(b==0){
            System.out.println("Cannot be divisible by zero");
            return 0;
        }
            return a/b;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println(" Simple Calculator ");
        //Enter first number
        System.out.print("Enter first number: ");
        double num1=sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2=sc.nextDouble();
        System.out.println("\n Choose an Operation");
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiply");
        System.out.println("4.Division");
        System.out.println("Enter your choice: ");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Result: "+ add(num1,num2));
                break;

            case 2:
                System.out.println("Result: "+ subtract(num1,num2));
                break;
            case 3:
                System.out.println("Result: "+ multiply(num1,num2));
                break;
            case 4:
                System.out.println("Result: "+ division(num1,num2));
                break;
            default:
                System.out.println("Invalid Choice");

        }
        sc.close();

    }

    }


