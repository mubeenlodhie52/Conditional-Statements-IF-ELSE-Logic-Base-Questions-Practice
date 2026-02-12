//2. Check whether a number is positive, negative, or zero

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();

        if(num < 0){
            System.out.println("Number is negative.");
        }else if(num > 0){
            System.out.println("Number is positive.");
        }else if(num == 0){
            System.out.println("Number is zero.");
        }else{
            System.out.println("Please enter valid number");
        }

        sc.close();
    }
}
