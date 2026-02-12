//Find the largest of 3 numbers

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter 2st number: ");
        int num2 = sc.nextInt();
        System.out.print("Enter 3st number: ");
        int num3 = sc.nextInt();

        if (num1 > num2 && num1 > num3) {
            System.out.println(num1 +" is largest. ");
        }else if(num2 > num1 && num2 > num3){
            System.out.println(num2 + " is the largest.");
        }else if(num3 > num1 && num3 > num2){
            System.out.println(num3+ " is the largest.");
        }else{
            System.out.println("Please enter valid integer!");
        }

        sc.close();
    }
}
