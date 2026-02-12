//9. Check whether a number is a palindrome

import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();

        int original_num = num;
        int rev = 0;
        while (num > 0) {
            int last_digit = num % 10;
            rev = (rev * 10) + last_digit;
            num = num/10;
        }

        if(rev == original_num){
            System.out.println("Number is palindrome.");
        }else{
            System.out.println("Number is not a palindrome.");
        }

        sc.close();
    }
}
