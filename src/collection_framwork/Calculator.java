package collection_framwork;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        int oprator;
        int n1 = 0;
        int n2 = 0;
        System.out.println("1 - Add \n  2 - Subtract \n 3 - Multiplication \n 4 - Divid  ");
        System.out.print("Enter a number : ");
        Scanner cs = new Scanner(System.in);
         oprator = cs.nextInt();
        System.out.print("enter first number : ");
        n1 = cs.nextInt();
        System.out.print("enter second number : ");
        n2 = cs.nextInt();
        int result = 0 ;

        switch (oprator){
            case 1 :
                result = n1 + n2;
                break;
            case 2:
                result = n1 - n2;
                break;
            case 3:
                result = n1 * n2;
                break;
            case 4:
                result = n1 / n2;
                break;
            default:
                System.out.println("the enterd number or not valid");

        }
        System.out.println(result);
    }
}
