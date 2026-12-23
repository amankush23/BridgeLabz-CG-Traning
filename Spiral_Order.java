// 1. Spiral Clockwise 3x3 Warehouse Shelf Walk
// Scenario
// Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
// Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
// 1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
// 2. Output: Print all 9 visited bin numbers in spiral order.
// Problem Requirement
// Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
// Sample Input


// 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output


// Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
import java.util.*;

public class Spiral_Order {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        for(int i = 0; i < 3; i++ ){
            for(int j = 0; j < 3; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        ArrayList<Integer> ll = new ArrayList<>();
        int minR = 0, minC = 0, maxR = arr.length-1 , maxC = arr[0].length-1;
        int len = arr.length * arr[0].length;
        int c = 0;
        while(c < len){
            //first row + inc col
            for(int i = minC; i <= maxC; i++){
                ll.add(arr[minR][i]);
                c++;
            }
            minR++;
            //last col + inc row
            for(int i = minR; i <= maxR; i++){
                ll.add(arr[i][maxC]);
                c++;
            }
            maxC--;
            //last row + dec col
            for(int i = maxC; i >= minC; i--){
                ll.add(arr[maxR][i]);
                c++;
            }
            maxR--;
            //first col + dec row
            for(int i = maxR; i >= minR; i--){
                ll.add(arr[i][minC]);
                c++;
            }
            minC++;;
            for(int i = 0; i < ll.size(); i++){
                System.out.print(ll.get(i)+" ");
            }
        }
        

    }
}
