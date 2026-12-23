# Java Daily Problem Solving

A collection of Java programming problems and daily coding exercises focused on improving logical thinking, problem-solving skills, and core Java concepts through real-world scenarios.

---

## 📅 Day 1

### Question 1: Salary Tax Calculator

**Problem:** Calculate income tax using different tax slabs and determine the net take-home salary.

**Approach:**
- Take annual taxable income and calculate tax according to applicable tax slabs.
- Add 4% cess to the base tax and subtract total tax from income.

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

---

### Question 2: Shipment Cost Calculator

**Problem:** Calculate shipment charges based on transportation direction, weight, and additional services.

**Approach:**
- Take shipment direction and weight as input and calculate charges using the corresponding rates.
- Add hazardous material and priority shipping charges to determine the final cost.

**Sample Input:**
```text
Direction: N
Weight: 10
```

**Sample Output:**
```text
To be updated
```

---

### Question 3: Next-Day Date Calculator

**Problem:** Calculate the next calendar date from a given date in DD-MM-YYYY format.

**Approach:**
- Check leap-year conditions and determine the number of days in the current month.
- Increment the date and update the month or year when necessary.

**Sample Input:**
```text
Current Date: 28-02-2024
```

**Sample Output:**
```text
Next Date: 29-02-2024
```

---

### Question 4: Clock Angle Calculator

**Problem:** Calculate the smaller angle between the hour and minute hands of an analog clock.

**Approach:**
- Calculate the hour-hand and minute-hand angles using the given time.
- Find their absolute difference and convert angles greater than 180° into the smaller angle.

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

### Question 1: Loan Eligibility Checker

**Problem:** Determine loan approval and applicable interest rates using credit score, annual income, and debt ratio.

**Approach:**
- Take credit score, annual income, and debt ratio as input and check eligibility conditions.
- Determine loan approval status and applicable interest rate based on the conditions.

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

---

### Question 2: Quadratic Equation Solver

**Problem:** Calculate the roots of a quadratic equation and determine their nature.

**Approach:**
- Calculate the discriminant using D = b² - 4ac to determine the nature of the roots.
- Apply the quadratic formula to calculate real roots or identify complex roots.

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

---

### Question 3: Hotel Room Booking & Cost Calculator

**Problem:** Calculate hotel booking costs based on room type, number of nights, peak season, weekends, and breakfast.

**Approach:**
- Determine the base room rate and apply additional charges based on booking conditions.
- Calculate the final nightly rate and multiply it by the number of nights.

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

---

### Question 4: Warehouse Rectangle Overlap Calculator

**Problem:** Determine whether two rectangular warehouse zones overlap and calculate their overlapping area.

**Approach:**
- Calculate overlapping width and height using Math.min() and Math.max().
- If both dimensions are positive, multiply them to calculate the overlapping area.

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

### Question 1: Smart Thermostat Seasonal Energy Mode Selector

**Problem:** Select the appropriate cooling or heating mode based on season and room temperature.

**Approach:**
- Take season (S/W) and room temperature as input and check the corresponding temperature ranges.
- Use nested conditional statements to determine the active thermostat mode.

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

---

### Question 2: Combined Access Rights Checker

**Problem:** Check View, Edit, and Delete permissions using numeric permission flags and bitwise operations.

**Approach:**
- Assign permission flags: View = 1, Edit = 2, and Delete = 4.
- Use the bitwise AND (&) operator to independently check each permission.

**Sample Input:**
```text
Permission Code: 5
```

**Sample Output:**
```text
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

---

### Question 3: University Ending Score & Honors Standing Converter

**Problem:** Calculate percentage, convert it into a 10-point score, and determine academic standing based on subject marks.

**Approach:**
- Calculate the average of three subject marks and divide it by 10 to get the score.
- Apply subject-wise eligibility and grading conditions to determine the final academic standing.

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

---

### Question 4: Exact Change Coin & Note Minimum Breakdown

**Problem:** Calculate the minimum number of Indian currency notes and coins required to return exact change.

**Approach:**
- Calculate the change by subtracting the ticket fare from the amount paid.
- Use greedy division and remainder operations to distribute notes and coins from highest to lowest denomination.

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

## 📅 Day 4

### Question 1: Exact Change Coin & Note Minimum Breakdown

**Problem:** Calculate the minimum number of Indian currency notes and coins required to return exact change.

**Approach:**
- Calculate the change by subtracting the ticket fare from the amount paid.
- Use greedy division and remainder operations to distribute notes and coins from highest to lowest denomination.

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

### Question 2: Train Arrival 24-Hour Time Addition With Day Wrap

**Problem:** Calculate the exact train arrival time by adding travel duration to the departure time and determine the number of days crossed.

**Approach:**
- Convert the departure time into total minutes and add the travel duration.
- Calculate day rollover using division by 1440 and convert the remaining minutes back into hours and minutes.

**Sample Input:**
```text
Departure: 22:45
Travel Duration: 195 minutes
```

**Sample Output:**
```text
Arrival Time: 02:00 (+1 day)
```

---

### Question 3: Parcel Delivery Priority Lane Score Assigner

**Problem:** Calculate a parcel's priority score based on its delivery conditions and assign an urgency tier.

**Approach:**
- Add priority points for fragile, perishable, express, and long-distance delivery conditions.
- Assign Tier-1 Urgent, Tier-2 Fast, or Tier-3 Standard based on the final score.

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

## 📚 Concepts Covered

| Day | Problem-Solving Topics |
|:---:|---|
| Day 1 | Tax Calculation, Shipment Cost, Date Handling, Leap Year, Clock Angles |
| Day 2 | Loan Eligibility, Quadratic Equations, Hotel Billing, Rectangle Overlap |
| Day 3 | Conditional Statements, Bitwise Operators, Permission Checking, Academic Grading |
| Day 4 | Greedy Approach, Currency Denominations, Time Conversion, Arithmetic Operations, Conditional Scoring |

---

## 📈 Progress Tracker

| Day | Problems Solved | Status |
|:---:|:---:|:---:|
| Day 1 | 4 | Completed |
| Day 2 | 4 | Completed |
| Day 3 | 4 | Completed |
| Day 4 | 3 | Completed |
| Day 5 | - | Upcoming |

---

## 🛠️ Tech Stack

- **Language:** Java
- **IDE:** To be updated
- **Concepts:** Variables, Data Types, Operators, Conditional Statements, Bitwise Operations, Mathematical Calculations, User Input/Output.



*Daily practice, consistent learning, and continuous improvement with Java.*