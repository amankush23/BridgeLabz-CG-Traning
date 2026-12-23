// 2. Grid 90-Degree Clockwise Floor Plan Rotator
// Scenario
// Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
// Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
// Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
// Print: Display all 3 rotated rows.
// Problem Requirement
// Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
// Sample Input


// Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output


// Rotated 90 Clockwise:
// [7, 4, 1]
// [8, 5, 2]
// [9, 6, 3]

import java.util.*;

public class Floor_Plan_Rotator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        int[][] rotated = new int[3][3];
        for(int i = 0; i < 3; i++ ){
            for(int j = 0; j < 3; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                rotated[j][2 - i] = arr[i][j];
            }
        }

        for (int i = 0; i < 3; i++) {
            for(int j = 0;  j < 3; j ++){
                System.out.print(rotated[i][j]+" ");
            }
        }


    }
}
