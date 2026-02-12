// 10. Calculate electricity bill using slabs

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter electricity units consumed: ");
        int units = sc.nextInt();

        double bill = 0;

        if (units <= 100) {
            bill = units * 5;
        }
        else if (units <= 200) {
            bill = (100 * 5) + (units - 100) * 10;
        }
        else if (units <= 300) {
            bill = (100 * 5) + (100 * 10) + (units - 200) * 15;
        }
        else {
            bill = (100 * 5) + (100 * 10) + (100 * 15) + (units - 300) * 20;
        }

        System.out.println("Total Electricity Bill = Rs. " + bill);

        sc.close();
    }
}
