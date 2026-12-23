// 3. Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// Dual Condition: Cell must be minimum in its row and maximum in its column.
// Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Input


// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output



// Saddle Point: 15 at (Row 3, Col 1)

import java.util.Scanner;

public class Saddle_Point {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        int[] min = new int[3];
        int[] max = new int[3];
        for(int i = 0; i < 3; i++ ){
            for(int j = 0; j < 3; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i < arr.length; i++){
            int Min = Integer.MAX_VALUE;
            for(int j = 0; j < 3; j++){
                if(arr[i][j] < Min){
                    Min = arr[i][j];
                }
            }
            min[i] = Min;
        }
        for(int j = 0; j < 3; j++){
            int Max = Integer.MIN_VALUE;

            for(int i = 0; i < 3; i++){
                if(arr[i][j] > Max){
                    Max = arr[i][j];
                }
        }
            max[j] = Max;
}
for(int i = 0; i < 3; i++){
    for(int j = 0; j < 3; j++){

        if(arr[i][j] == min[i] && arr[i][j] == max[j]){
            System.out.println(arr[i][j]);
            System.out.println("Row: " + (i + 1) + ", Col: " + (j + 1));
        }
    }
}  
    }
}
