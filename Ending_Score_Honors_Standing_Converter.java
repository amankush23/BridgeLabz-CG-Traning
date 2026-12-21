// 11. University Ending Score & Honors Standing Converter
// Scenario
// At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
// Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
// Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
// Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
// Problem Requirement
// Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
// Sample Input
// Marks: 92, 88, 90
// Sample Output
// Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
import java.util.Scanner;

public class Ending_Score_Honors_Standing_Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();

        float avg = (s1+s2+s3) / 3.0f;
        System.out.println(avg);
        float score = avg / 10.0f;
        System.out.println(score);

        if(score >= 8.5 && s1 >= 50 && s2 >= 50 && s3 >= 50){
            System.out.println("Standing: First Division with Distinction");
        }
        else if(s1 < 40 || s2 < 40 || s3 < 40 ){
            System.out.println("Standing: Fail");
        }
        else if(score >= 6 ){
            System.out.println("Standing: First Division");
        }
        else{
            System.out.println("Standing: fail");
        }
    }
}
