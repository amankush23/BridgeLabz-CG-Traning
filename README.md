Day- 1

Question 1:

I was asked to solve problem in which i have been given a salary and their taxes with different slabs. I have to find the final salary i can take back to home. 

Sample Input
Annual Taxable Income: Rs 1400000.00
Sample Output
Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00

Question 2: 

shipment question:
I have been given all 4 directions. I will take input and if direction is 'N', 'E', 'S', 'W' i have multiply them with there rates and weights.
and if there is tax like haz, priority, i have added them as well in total and Print them. 

Question 3 :

Here I have been given problem that there is a date along with its month and year mentioned as per the real calender. Here i have to find out the Next-Day Date. for example :

Sample Input
Current Date: 28-02-2024
Sample Output
Next Date: 29-02-2024

We have to see leap year, new year, last date of month etc. 
To solve this problem i have find out all of the cases and write with proper conditions. and print the next date.

Question 4:

I have been given time like 4 hour and 20 minutes. to find out the hour angle there is given like (hour %12) * 30 + minute * 0.5 and to find minute angle just multiply the minute with 6. by using these formulas i finally find out the final angle. If angle is above 180 subtract with 360 and got the answer. and print out the final answer of angle. 

-------------------------------------------------------------------------------------------------------------------------------------------------
-------------------------------------------------------------------------------------------------------------------------------------------------

Day 2 :

Problem 1 :
I have been given a problem in which credit score, income, debt % is given and based of the conditions like if CS < 600 reject the applicaton, I have to write a java code and fulfill all of the given conditions and print the status of application of user.

 Sample Input
 Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
 Sample Output
 Loan Decision: Approved (Prime 9.0%)

 Problem 2:
In this problem I have to find out the roots of the Quadratic Equation. First of all I need to find out the discriminant using formula b^2-4ac. If this discriminant > 0, we will find real roots. If this discriminant == 0, we will find repeated roots. else no real roots. I have used Shri Dharacharya formula and solved it and find real roots. And print it.

Sample Input
Coefficients: a = 1, b = -5, c = 6
Sample Output
Discriminant: 1.00 | Nature: Two Real Roots Root 1: 3.00 | Root 2: 2.00


Problem 3 : 
Problem says I have to book hotel room and to find out the total charges. I have been given room types, charges for peak_season, weekend, and breakfast. I have write code in java to solve problem with if-else conditions. I have print out total charges.

Sample Input
Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
Sample Output
Nightly Rate : Rs 5850.00 3-Night Total: Rs 17550.00


Problem 4: 
Here is a problem to check Warehouse Four-Corner Overlap Rectangle. Here we have given 2 zones. zone1 has x1, y1, x2 ,y2 and zone 2 has x3, y3, x4, y4. We need to find out the overlapping ractangle. to find out the width we use formula width = min(x2, x4) - max(x1, x3)  and to find out the height we use height = min(y2, y4) - max(y1, y3). If width > 0 and height > 0, there is overlapping and to find their overlap Area: width*height. And print out otherwise we print no overlapping. 

Sample Input
Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
Sample Output
Zones Overlap: Yes | Overlap Area: 4 sq.m
