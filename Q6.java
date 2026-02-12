//6. Check whether a character is vowel or consonant

import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the character: ");
        char character = sc.nextLine().charAt(0);

        if(character == 'a' || character == 'e' || character == 'i' || character == 'o' || character == 'u'){
            System.out.println(character+" is a vowel.");
        }else{
            System.out.println(character+" is a consonant.");
        }

        sc.close();
    }
}
