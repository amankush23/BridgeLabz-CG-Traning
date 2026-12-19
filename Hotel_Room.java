// 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
// Scenario
// At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
// Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
// Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
// Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
// Problem Requirement
// Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
// Sample Input
// Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
// Sample Output
// Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00

import java.util.Scanner;

public class Hotel_Room {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String room = sc.next();
        int night = sc.nextInt();
        boolean peak_season = sc.nextBoolean();
        boolean weekend = sc.nextBoolean();
        boolean breakfast = sc.nextBoolean();
        double total = 0;
        if(room.equals("S")) total = 2500;
        if(room.equals("D")) total = 4000;
        if(room.equals("U")) total = 7000;


        if( peak_season){
            total = total + (total * 0.25);
        }
        if(weekend){
            total += 500;
        }
        if(breakfast){
            total += 350;
        }

        double ans = total * night;
        System.out.println(ans);

        // if(peak_season && weekend && breakfast && room.equals(s)){
        //     total +=( s + 500 + 350) * night;
        // }
        // else if(peak_season && !weekend && breakfast && room.equals(s)){
        //     total +=( s + 350) * night;
        // }
        
        // else if(peak_season &&  !breakfast && room.equals(s)){
        //     total +=( s + 500) * night;
        // }
        // else if(peak_season  && room.equals(s)){
        //     total += s * night;
        // }
        // else if(peak_season && !weekend && breakfast && room.equals(d)){
        //     total +=( d + 350) * night;
        // }
        
        // else if(peak_season &&  !breakfast && room.equals(d)){
        //     total +=( d + 500) * night;
        // }
        // else if(peak_season  && room.equals(d)){
        //     total += d * night;
        // }
    }
}
