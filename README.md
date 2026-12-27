# Java Daily Problem Solving

A collection of daily Java programming problems focused on improving logical thinking, problem-solving skills, and core Java concepts through practical scenarios.

---

## 📅 Day 1

### 1. Salary Tax Calculator

**Problem:** Calculate income tax and net take-home salary using tax slabs.

**Approach:**
- Calculate tax based on applicable income slabs.
- Add 4% cess and subtract total tax from income.

**Sample Input:**
```text
Annual Taxable Income: Rs 1400000.00
```

**Sample Output:**
```text
Base Tax       : Rs 100000.00
Cess (4%)      : Rs 4000.00
Total Tax      : Rs 104000.00
Net Take-Home  : Rs 1296000.00
```

### 2. Shipment Cost Calculator

**Problem:** Calculate shipment charges based on direction, weight, and additional services.

**Approach:**
- Calculate transportation charges using direction and weight.
- Add priority and hazardous material charges.

**Sample Input:**
```text
Direction: N
Weight: 10
```

**Sample Output:** To be updated.

### 3. Next-Day Date Calculator

**Problem:** Calculate the next date from a given date.

**Approach:**
- Check leap year and days in the current month.
- Increment the date and handle month/year changes.

**Sample Input:**
```text
Current Date: 28-02-2024
```

**Sample Output:**
```text
Next Date: 29-02-2024
```

### 4. Clock Angle Calculator

**Problem:** Find the smaller angle between clock hands.

**Approach:**
- Calculate hour-hand and minute-hand angles.
- Find their difference and adjust it to 180°.

**Sample Input:**
```text
Hour: 3
Minute: 30
```

**Sample Output:**
```text
Angle: 75.00°
```

---

## 📅 Day 2

### 1. Loan Eligibility Checker

**Problem:** Determine loan approval and interest rate using financial conditions.

**Approach:**
- Check credit score, income, and debt ratio.
- Determine eligibility and applicable interest rate.

**Sample Input:**
```text
Credit Score: 780
Annual Income: Rs 900000
Debt Ratio: 32%
```

**Sample Output:**
```text
Loan Decision: Approved (Prime 9.0%)
```

### 2. Quadratic Equation Solver

**Problem:** Calculate quadratic equation roots and their nature.

**Approach:**
- Calculate the discriminant (b² - 4ac).
- Apply the quadratic formula based on the discriminant.

**Sample Input:**
```text
a = 1
b = -5
c = 6
```

**Sample Output:**
```text
Discriminant: 1.00
Nature: Two Real Roots
Root 1: 3.00
Root 2: 2.00
```

### 3. Hotel Room Booking & Cost Calculator

**Problem:** Calculate hotel charges based on room type and booking conditions.

**Approach:**
- Determine room rate and apply additional charges.
- Calculate the total cost for all nights.

**Sample Input:**
```text
Room: D
Nights: 3
Peak Season: Yes
Weekend: Yes
Breakfast: Yes
```

**Sample Output:**
```text
Nightly Rate : Rs 5850.00
3-Night Total: Rs 17550.00
```

### 4. Warehouse Rectangle Overlap Calculator

**Problem:** Check rectangle overlap and calculate the overlapping area.

**Approach:**
- Calculate overlapping width and height using Math.min() and Math.max().
- Multiply both dimensions if they are positive.

**Sample Input:**
```text
Zone 1: (0,0) to (5,5)
Zone 2: (3,3) to (8,8)
```

**Sample Output:**
```text
Zones Overlap: Yes
Overlap Area: 4 sq.m.
```

---

## 📅 Day 3

### 1. Smart Thermostat Seasonal Energy Mode Selector

**Problem:** Select heating or cooling mode based on season and temperature.

**Approach:**
- Take season and room temperature as input.
- Use conditional statements to determine the mode.

**Sample Input:**
```text
Season: S
Room Temperature: 26
```

**Sample Output:**
```text
Season: Summer
Mode: Eco Cool
```

### 2. Combined Access Rights Checker

**Problem:** Check View, Edit, and Delete permissions using bitwise operators.

**Approach:**
- Assign permission flags: View = 1, Edit = 2, Delete = 4.
- Use bitwise AND (&) to check permissions.

**Sample Input:**
```text
Permission Code: 5
```

**Sample Output:**
```text
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

### 3. University Ending Score & Honors Standing Converter

**Problem:** Calculate academic percentage, score, and final standing.

**Approach:**
- Calculate average marks and convert them into a 10-point score.
- Apply grading and subject eligibility conditions.

**Sample Input:**
```text
Marks: 92, 88, 90
```

**Sample Output:**
```text
Percentage: 90.00%
Score: 9.00/10
Standing: First Division with Distinction
```

### 4. Exact Change Coin & Note Minimum Breakdown

**Problem:** Calculate the minimum currency notes and coins required for exact change.

**Approach:**
- Calculate the change amount.
- Use division and remainder with descending denominations.

**Sample Input:**
```text
Paid: Rs 2000
Ticket Fare: Rs 637
```

**Sample Output:**
```text
Change Owed: Rs 1363
500 x 2
200 x 1
100 x 1
50 x 1
20 x 0
10 x 1
5 x 0
2 x 1
1 x 1
```

---

## 📅 Day 4

### 1. Exact Change Coin & Note Minimum Breakdown

**Problem:** Calculate the minimum currency notes and coins required for exact change.

**Approach:**
- Calculate the change amount.
- Use greedy division and remainder operations.

**Sample Input:**
```text
Paid: Rs 2000
Ticket Fare: Rs 637
```

**Sample Output:**
```text
Change Owed: Rs 1363
500 x 2
200 x 1
100 x 1
50 x 1
20 x 0
10 x 1
5 x 0
2 x 1
1 x 1
```

### 2. Train Arrival 24-Hour Time Addition With Day Wrap

**Problem:** Calculate arrival time after adding travel duration to departure time.

**Approach:**
- Convert departure time into minutes and add travel duration.
- Calculate day rollover and convert minutes back into hours.

**Sample Input:**
```text
Departure: 22:45
Travel Duration: 195 minutes
```

**Sample Output:**
```text
Arrival Time: 02:00 (+1 day)
```

### 3. Parcel Delivery Priority Lane Score Assigner

**Problem:** Calculate parcel priority scores and assign urgency tiers.

**Approach:**
- Add points based on delivery conditions.
- Assign an urgency tier using the final score.

**Sample Input:**
```text
Fragile: Yes
Perishable: No
Express: Yes
Distance: 250 km
```

**Sample Output:**
```text
Priority Score: 90
Tier: Tier-1 Urgent
```

---

## 📅 Day 5

### 1. Spiral Clockwise 3x3 Warehouse Shelf Walk

**Problem:** Traverse a 3×3 matrix in clockwise inward spiral order.

**Approach:**
- Use four boundaries to traverse the top, right, bottom, and left sides.
- Shrink boundaries after each traversal and avoid duplicate visits.

**Sample Input:**
```text
1 2 3
4 5 6
7 8 9
```

**Sample Output:**
```text
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

### 2. Grid 90-Degree Clockwise Floor Plan Rotator

**Problem:** Rotate a 3×3 floor-plan matrix exactly 90 degrees clockwise so that its orientation changes.

**Approach:**
- Take a 3×3 matrix as input and create another matrix to store rotated elements.
- Use `rotated[j][2-i] = arr[i][j]` to rotate the matrix clockwise and print the result.

**Sample Input:**
```text
1 2 3
4 5 6
7 8 9
```

**Sample Output:**
```text
Rotated 90 Clockwise:
7 4 1
8 5 2
9 6 3
```

### 3. Terrain Map Saddle-Point Lookout Spotter

**Problem:** Find a saddle point in a 3×3 elevation grid. A saddle point is the minimum element in its row and simultaneously the maximum element in its column.

**Approach:**
- Find the minimum element of each row and maximum element of each column.
- Compare matrix elements with both arrays to identify the saddle point and print its 1-based position.

**Sample Input:**
```text
3 7 8
9 11 13
15 16 17
```

**Sample Output:**
```text
Saddle Point: 15
Row: 3, Col: 1
```

### 5. Daily Profit Best Unbroken Streak Total

**Problem:** Find the maximum sum of profit/loss across any contiguous sequence of consecutive days.

**Approach:**
- Use Kadane's Algorithm to decide whether to extend the current streak or start a new one.
- Track the maximum sum found so far and print the best unbroken streak total.

**Sample Input:**
```text
8
-2 1 -3 4 -1 2 1 -5
```

**Sample Output:**
```text
Best Unbroken Streak Total: 6
```

### 6. Grid Row-Zero Cleaner (Without Chain Reaction)

**Problem:** Zero out every row and column containing an original zero in a 3×3 grid without causing cascading changes.

**Approach:**
- Use separate boolean arrays to record which rows and columns contain original zeros.
- Traverse the matrix again and set elements to zero wherever the corresponding row or column is marked.

**Sample Input:**
```text
1 1 1
1 0 1
1 1 1
```

**Sample Output:**
```text
1 0 1
0 0 0
1 0 1
```

### 7. Stock Price Single Buy-Then-Sell Best Profit

**Problem:** Find the maximum profit from buying a stock on one day and selling it on a later day.

**Approach:**
- Track the minimum stock price seen so far while traversing daily prices.
- Calculate potential profit for each day and update the maximum profit.

**Sample Input:**
```text
6
70 15 50 30 65 40
```

**Sample Output:**
```text
Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)
```

### 8. Number Line Longest Consecutive Run Spotter

**Problem:** Find the length of the longest consecutive whole-number sequence in an unsorted list.

**Approach:**
- Use a HashSet to store unique numbers and ignore duplicates.
- Identify sequence starting points and count consecutive numbers to find the longest run.

**Sample Input:**
```text
6
100 4 200 1 3 2
```

**Sample Output:**
```text
Longest Consecutive Run Length: 4
```

## 📅 Day 6

### 1. Pascal's Triangle Generator

**Problem:** Generate Pascal's Triangle for the given number of rows. Each row starts and ends with 1, while every middle element is the sum of the two elements directly above it.

**Approach:**
- Use a 2D ArrayList to store all rows.
- Initialize every element of a new row with 1.
- Calculate middle elements using the sum of the two elements from the previous row.
- Print each row on a new line.

**Sample Input:**
```text
5
```

**Sample Output:**
```text
[1]
[1, 1]
[1, 2, 1]
[1, 3, 3, 1]
[1, 4, 6, 4, 1]

### 3. Bank Deposit Batch Multi-Rule Filter With Early Abort

**Problem:** Process bank deposits by skipping canceled slips (0) and immediately stopping the audit when an emergency freeze code (99999) is encountered. Calculate the total valid deposits processed before the freeze.

**Approach:**
- Use an array to store deposit amounts.
- Use an enhanced for loop to process each deposit.
- Use `continue` to skip canceled slips (0).
- Use `break` to stop processing when 99999 appears.
- Add valid deposits to the total and print the audited amount.

**Sample Input:**
```text
Deposits (Rs): [500, 0, 700, 99999, 300]
```

**Sample Output:**
```text
Counted Slip: Rs 500
Skipped canceled slip
Counted Slip: Rs 700
Emergency freeze triggered!
Audited Valid Total: Rs 1200
```

```

### 2. Number Factorization Prime Building Blocks Printer

**Problem:** Break a positive integer into its prime factors in ascending order, including repeated factors.

**Approach:**
- Start checking divisors from 2.
- Use a while loop to repeatedly divide the number by the same divisor while it is divisible.
- Check divisors up to the square root of the remaining number.
- If the remaining number is greater than 1, add it as the final prime factor.

**Sample Input:**
```text
360
```

**Sample Output:**
```text
Prime Factors of 360: [2, 2, 2, 3, 3, 5]
```

## 📚 Concepts Covered

| Day | Topics |
|---|---|
| Day 1 | Tax, Shipment Cost, Dates, Clock Angles |
| Day 2 | Loan Eligibility, Equations, Billing, Rectangles |
| Day 3 | Conditionals, Bitwise Operators, Grading, Greedy |
| Day 4 | Currency, Time Conversion, Priority Scoring |
| Day 5 | 2D Arrays, Matrix Traversal, Spiral Traversal, Matrix Rotation, Saddle Point |
| Day 6 | Pascal's Triangle, Nested Loops, ArrayList, 2D Lists, Prime Factorization, Loops |

## 📈 Progress Tracker

| Day | Problems Solved | Status |
|:---:|:---:|---|
| Day 1 | 4 | Completed |
| Day 2 | 4 | Completed |
| Day 3 | 4 | Completed |
| Day 4 | 3 | Completed |
| Day 5 | 7 | Completed |
| Day 6 | 3 | Completed |

## 🛠️ Tech Stack

- **Language:** Java
- **IDE:** To be updated
- **Concepts:** Core Java, OOP, Loops, Arrays, Operators, Conditional Statements, 2D Arrays, Matrix Operations, Problem Solving.

---

*Daily practice. Consistent learning. Continuous improvement.*
