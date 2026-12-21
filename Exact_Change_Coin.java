// 13. Exact Change Coin & Note Minimum Breakdown
// Scenario
// At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
// Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
// Change Owed: Paid amount minus ticket fare.
// Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
// Problem Requirement
// Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
// Sample Input
// Paid: Rs 2000 | Ticket Fare: Rs 637
// Sample Output
// Change Owed: Rs 1363 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1

import java.util.Scanner;

public class Exact_Change_Coin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int fare = sc.nextInt();

        int owed = paid - fare;
        int countFh = 0;
        int countTh = 0;
        int countOh = 0;
        int countF = 0;
        int countT = 0;
        int countTwo =0;
        int countOne = 0;

        countFh = owed / 500;
        owed = owed % 500;
        countTh = owed / 200;
        owed = owed % 200;
        countOh = owed / 100;
        owed = owed % 100;
        countF = owed / 50;
        owed = owed % 50;
        countT = owed / 10;
        owed = owed % 10;
        countTwo = owed / 2;
        owed = owed % 2;
        countOne = owed / 1;

        System.out.println("Change Owed: Rs : "+owed);
        System.out.println("500 x: "+ countFh);
        System.out.println("200 x: "+ countTh);
        System.out.println("100 x: "+ countOh);
        System.out.println("50 x: "+ countF);
        System.out.println("10 x: "+ countT);
        System.out.println("2 x: "+ countTwo);
        System.out.println("1 x: "+ countOne);

    }
}
