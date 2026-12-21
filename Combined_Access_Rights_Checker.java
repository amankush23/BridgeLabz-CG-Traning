// 10. Combined Access Rights Checker (View, Edit, Delete)
// Scenario
// At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
// Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
// 1. Flag Weights: View = 1, Edit = 2, Delete = 4.
// 2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
// Problem Requirement
// Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
// Sample Input


// Permission Code: 5
// Sample Output


// Code 5 -> View: Yes | Edit: No | Delete: Yes

import java.util.Scanner;

public class Combined_Access_Rights_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();
        int view = 1;
        int edit = 2;
        int Delete = 4;

        // if(view+edit+Delete == code){
        //     System.out.println("View: Yes | Edit: Yes | Delete: Yes");
        // }
        // else if(view+Delete == code){
        //     System.out.println("View: Yes | Edit: No | Delete: Yes");
        // }
        // else if(edit+Delete == code){
        //     System.out.println("View: No | Edit: Yes | Delete: Yes");
        // }
        // else if(view+edit == code){
        //     System.out.println("View: Yes | Edit: Yes | Delete: No");
        // }
        // else {
        //     System.out.println("View: No | Edit: No | Delete: No");
        // }

        String check1 = (code & view) == 1 ? "Yes" : "No";
        String check2 = (code & edit) == 2 ? "Yes" : "No";
        String check3 = (code & Delete) == 4 ? "Yes" : "No";

        System.out.println("View: "+check1 +" | "+"Edit: "+check2+" | "+"Delete: "+check3);

    }
}