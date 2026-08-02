import java.util.*;
public class main{
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    System.out.println("-~-~-~-~-~-~-~-~-~-~-~-~");
    System.out.println("Welcome to calculator");
    System.out.println("-~-~-~-~-~-~-~-~-~-~-~-~");
    System.out.println("");
    System.out.println("Q to Exit Calculator");
    System.out.println("C to Enter Calculator");
    String choice="a";

    while(!(choice.equals("q"))){

        System.out.print("Enter your choice: ");
        choice = scanner.nextLine().toLowerCase();
        System.out.println(" ");

        if(choice.equals("c")){
            System.out.print("Enter your first number: ");
            int num1 = scanner.nextInt();
            scanner.nextLine();
            System.out.print("\nEnter the operator: ");

            char operator = scanner.nextLine().charAt(0);
            System.out.print("\nEnter your second number: ");
            int num2 = scanner.nextInt();

            double result = 0;
            switch (operator) {
                case '+' -> result=num1 + num2;
                case '-' -> result=num1 - num2;
                case '*' -> result=num1 * num2;
                case '/' -> result=num1 / num2;
                default -> result = 0;
            }
            
            if (operator=='+' || operator=='-' || operator=='/' || operator=='*' )   {
                System.out.println(num1 + " " + operator + " " + num2 + " = " + result);
            }
            else{
                System.out.println("Please enter a valid operator");
            }
            scanner.nextLine();
        }
     
       } 
       System.out.println("Have a nice day\n");
    }
   

 }
