// """6. Grid Row-Zero Cleaner (Without Chain Reaction)
// Scenario
// At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
// First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
// 1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
// 2. Print: Display all 3 updated rows.
// Problem Requirement
// Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
// Sample Input


// Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
// Sample Output


// [1, 0, 1]
// [0, 0, 0]
// [1, 0, 1]

import java.util.*;
public class grid_row_zero {
    void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        for(int i = 0; i < arr.length; i++ ){
            for(int j = 0; j < arr.length; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        boolean[] row = new boolean[n];
        boolean[] col = new boolean[n];
        // for(int i = 0; i < arr.length; i++){
        //     for(int j = 0; j < arr.length; j++){
        //         if(arr[i][j] == 0){
        //             if(i > 0) arr[i-1][j]=0;
        //             if (i < n-1) arr[i+1][j]=0;
        //             if(j > 0) arr[i][j-1]=0;
        //             if (j < n-1) arr[i][j+1]=0;
        //         }
        //     }
        // }
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                if(arr[i][j] == 0){
                    row[i] = true;
                    col[j] = true;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (row[i] || col[j]) {
                    arr[i][j] = 0;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j]+" ");
            }
        }
    }
}
