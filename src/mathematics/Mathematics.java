package mathematics;

import Addition.Addition;
import Devision.Devision;
import Multiplication.Multiplication;
import Subtraction.Subtraction;
import java.text.DecimalFormat;
import java.util.Scanner;


public class Mathematics {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        DecimalFormat formatter = new DecimalFormat("0.00");
        
        int num1,num2, answer1;
        double num3,num4, answer2;
        int option;
        
        System.out.println("=====Four basic oparation=====");
        System.out.println("======Choose one option=======");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Devision");
        System.out.println("4. Maltiplication");
        System.out.println("=====Four basic oparation=====");
        
        System.out.print("Enter your choice here:" );
        option = scanner.nextInt();
        
        if(option == 1){
            System.out.println("======Addition=======");
            System.out.print("Enter the first number:");
            num1 = scanner.nextInt();
            System.out.print("Enter the second number");
            num2 = scanner.nextInt();
            Addition add = new Addition();
            answer1 = add.add(num1, num2);
            System.out.println("Your answer is: " + answer1);
        }
        
        else if(option == 2){
            System.out.println("======Subtraction=======");
            System.out.print("Enter the first number:");
            num1 = scanner.nextInt();
            System.out.print("Enter the second number");
            num2 = scanner.nextInt();
            Subtraction sub = new Subtraction();
            answer1 = sub.sub(num1, num2);
            System.out.println("Your answer is: " + answer1);
        }
        else if(option == 3){
            System.out.println("======Devision=======");
            System.out.print("Enter the first number:");
            num3 = scanner.nextDouble();
            System.out.print("Enter the second number");
            num4 = scanner.nextDouble();
            Devision dev = new Devision();
            answer2 = dev.dev(num3, num4);
            System.out.println("Your answer is: " + formatter.format(answer2));
            
        }
        
        else if(option == 4){
            
            System.out.println("======Multiplication=======");
            System.out.print("Enter the first number:");
            num1 = scanner.nextInt();
            System.out.print("Enter the second number");
            num2 = scanner.nextInt();
            Multiplication multi = new Multiplication();
            answer1 = multi.multi(num1, num2);
            System.out.println("Your answer is: " + answer1);
        }
           
    }
    
}
