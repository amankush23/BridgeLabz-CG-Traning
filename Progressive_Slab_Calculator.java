// Annual Personal Income Tax Progressive Slab Calculator
// Scenario
// At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
// Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.
// Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
// Cess: Add 4% cess on the computed base tax.
// Report: Print base tax, cess, total tax, and net take-home income.
// Problem Requirement
// Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.

// Sample Input
// Annual Taxable Income: Rs 1400000.00
// Sample Output
// Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00


import java.util.*;
public class Progressive_Slab_Calculator{
   public static void main(String args[]) {
    Scanner sc =new Scanner(System.in);
    int ammount = sc.nextInt();

   
    // double tax = ( 3- 0) * 0 + (7-3) * 1000000 * 0.05 + (12-7) * 1000000 * 0.1+ (14-12) * 1000000 * 0.15;


    // double cess_tax = tax * 0.04;

    // double final_take_home_money = ammount - cess_tax;
    // System.out.println(final_take_home_money);
    double tax = 0;

    if(ammount > 300000) tax += (Math.min(ammount, 700000) - 300000 ) * 0.05;
    if(ammount > 700000) tax += (Math.min(ammount, 1200000) - 700000 ) * 0.1;
    if(ammount > 1200000) tax += (ammount- 1200000 )* 0.15;
    
    double cess_tax = tax * 0.04;
    double total_tax = tax + cess;
    System.out.println(ammount - total);
 }

}
