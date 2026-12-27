import java.util.*;

public class pascal_triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<List<Integer>>  ll = new ArrayList<>();
        for(int i = 0; i < n; i++){
            List<Integer> arr = new ArrayList<>();
            for(int j = 0 ; j <= i; j++){
                arr.add(1);
            }
            for(int j =1; j < i; j++){
                arr.set(j, ll.get(i-1).get(j)+ ll.get(i-1).get(j-1));
            }
            ll.add(arr);
        }
        for(List<Integer> row : ll){
        System.out.println(row);
}
        // System.out.println(ll+"\n");
    }
}
