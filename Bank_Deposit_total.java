public class Bank_Deposit_total {
    void main() {
        int[] arr = {500, 0 ,700, 99999, 300};

        int total = 0;
        for(int i : arr){
            if(i == 0) 
                {
                    System.out.println("Skipped canceled slip");
                    continue;
                }
            if(i == 99999) 
                {
                System.out.println("Emergency freeze triggered!");
                break;
                }

            total += i;
        }
        System.out.println("Audited Valid Total: Rs "+ total);
    }
}
