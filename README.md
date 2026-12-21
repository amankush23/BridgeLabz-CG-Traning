# Java Daily Problem Solving

A collection of Java programming problems, logical challenges, and coding exercises solved through daily practice. This repository focuses on improving problem-solving skills, understanding core Java concepts, and implementing real-world scenarios using programming.

---

## 📅 Day 1

### Question 1: Salary Tax Calculator

**Problem:** Calculate the total tax payable and net take-home salary based on annual taxable income and different tax slabs.

**Approach:**
- Take annual taxable income as input.
- Calculate tax according to the applicable tax slabs.
- Calculate 4% cess on the base tax.
- Calculate total tax and subtract it from annual income to get the net take-home salary.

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

**Problem:** Calculate shipment charges based on transportation direction, shipment weight, and additional charges.

**Approach:**
- Take shipment direction (`N`, `E`, `S`, `W`) and weight as input.
- Apply the corresponding rate based on the direction.
- Calculate additional charges such as hazardous material (HAZ) and priority shipping.
- Calculate and display the final shipment cost.

---

### Question 3: Next-Day Date Calculator

**Problem:** Given a date in `DD-MM-YYYY` format, calculate the next calendar date.

**Approach:**
- Take day, month, and year as input.
- Check leap-year conditions.
- Handle different month lengths (28, 29, 30, and 31 days).
- Update the month when the last day of a month is reached.
- Update the year when the date is 31st December.
- Display the next date.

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

**Problem:** Calculate the smaller angle between the hour and minute hands of an analog clock for a given time.

**Approach:**

Hour hand angle:
```java
((hour % 12) * 30) + (minute * 0.5)
```

Minute hand angle:
```java
minute * 6
```

Final angle:
```java
Math.abs(hourAngle - minuteAngle)
```

If the calculated angle is greater than 180°, subtract it from 360° to get the smaller angle.

---

## 📅 Day 2

### Question 1: Loan Eligibility Checker

**Problem:** Determine a user's loan application status based on credit score, annual income, and debt ratio.

**Approach:**
- Take credit score, annual income, and debt ratio as input.
- Check the given eligibility conditions.
- Reject the application if the credit score is below 600.
- Evaluate the remaining conditions to determine eligibility and applicable interest rate.
- Display the final loan decision.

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

Standard equation:
```text
ax² + bx + c = 0
```

**Approach:**

Calculate the discriminant:
```text
D = b² - 4ac
```

Determine the nature of roots:
- `D > 0`: Two distinct real roots.
- `D == 0`: Two equal real roots.
- `D < 0`: Complex roots (no real roots).

Use the Sridharacharya formula:
```text
Root 1 = (-b + √D) / 2a
Root 2 = (-b - √D) / 2a
```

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

**Problem:** Calculate hotel booking charges based on room type, number of nights, peak season, weekend booking, and breakfast availability.

**Approach:**
- Take room type and number of nights as input.
- Determine the base room rate.
- Apply additional charges for peak season, weekends, and breakfast.
- Calculate the final nightly rate.
- Multiply the nightly rate by the number of nights.
- Display the total booking cost.

**Sample Input:**
```text
Room: 'D'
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

**Problem:** Given two rectangular warehouse zones, determine whether they overlap and calculate the overlapping area.

**Approach:**

Zone 1: `(x1, y1)` to `(x2, y2)`

Zone 2: `(x3, y3)` to `(x4, y4)`

Calculate overlapping width:
```java
width = Math.min(x2, x4) - Math.max(x1, x3);
```

Calculate overlapping height:
```java
height = Math.min(y2, y4) - Math.max(y1, y3);
```

Check the conditions:
- If `width > 0` and `height > 0`, the rectangles overlap.
- Calculate area using `width * height`.
- Otherwise, there is no overlapping area.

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

**Problem:** Determine the appropriate air-conditioning mode based on the season (Summer or Winter) and current room temperature.

**Approach:**
- Take season (`S` for Summer or `W` for Winter) and room temperature as input.
- For Summer:
  - Above 28°C: High Cool.
  - Between 23°C and 28°C: Eco Cool.
  - Below 23°C: Fan Only.
- For Winter:
  - Below 16°C: High Heat.
  - Between 16°C and 22°C: Eco Heat.
  - Above 22°C: Fan Only.
- Use nested conditional statements to determine and display the active mode.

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

**Problem:** Decode numeric permission flags to determine whether a user has View, Edit, and Delete access using bitwise operations.

**Approach:**
- Take a numeric permission code as input.
- Assign individual permission flags:
  - View = 1
  - Edit = 2
  - Delete = 4
- Use the bitwise AND (`&`) operator to check each permission independently.
- Display `Yes` if the corresponding permission is enabled; otherwise, display `No`.

**Bitwise Checks:**
```java
(code & view) == 1
(code & edit) == 2
(code & Delete) == 4
```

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

**Problem:** Calculate the average percentage and 10-point score from three subject marks and determine the student's academic standing based on specified eligibility conditions.

**Approach:**
- Take marks of three subjects as input.
- Calculate the average percentage:
```java
average = (s1 + s2 + s3) / 3.0;
```
- Convert the percentage into a 10-point score:
```java
score = average / 10.0;
```
- Apply academic standing conditions:
  - Score >= 8.5 and every subject mark >= 50: First Division with Distinction.
  - Any subject mark below 40: Fail.
  - Score >= 6.0: First Division.
  - Score >= 4.0: Pass.
  - Otherwise: Fail.
- Display the percentage, 10-point score, and final academic standing.

**Sample Input:**
```text
Subject 1: 92
Subject 2: 88
Subject 3: 90
```

**Sample Output:**
```text
Percentage: 90.00%
Score: 9.00/10
Standing: First Division with Distinction
```

---



## 📚 Concepts Covered

| Day | Problem-Solving Topics |
|:---:|---|
| Day 1 | Tax Calculation, Shipment Cost, Date Handling, Leap Year, Clock Angles |
| Day 2 | Loan Eligibility, Quadratic Equations, Hotel Billing, Rectangle Overlap |
| Day 3 | Nested Conditional Statements, Bitwise Operators, Permission Checking, Percentage Calculation, Academic Grading |

## 🛠️ Tech Stack

- **Language:** Java
- **IDE:** To be updated
- **Core Concepts:** Variables, Data Types, Operators, Conditional Statements, Mathematical Operations, User Input/Output.

---

## 📈 Progress Tracker

| Day | Problems Solved | Status |
|:---:|:---:|:---:|
| Day 1 | 4 | Completed |
| Day 2 | 4 | Completed |
| Day 3 | 4 | Completed |
| Day 4 | - | Upcoming |

---

*This repository will be continuously updated with new daily challenges, problem-solving approaches, and Java implementations as the learning journey progresses.*
