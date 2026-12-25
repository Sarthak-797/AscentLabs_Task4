
# Task 4 – Mess Bill Splitter

## Overview
Mess Bill Splitter is a Java-based application designed to manage shared expenses among a group of members. It records individual contributions, calculates the total expenses, divides the amount equally among all members, and determines how much each person needs to pay or receive.

## Features
- Registers members participating in shared expenses.
- Records expenses along with the name of the person who paid.
- Calculates the total shared expenditure.
- Divides expenses equally among all members.
- Displays individual balances based on payments made.
- Calculates the amounts members need to pay or receive.

## Technologies Used
- Java
- ArrayList
- HashMap
- Scanner Class

## Concepts Implemented
- **Object-Oriented Programming:** Uses a separate Expense class to represent individual expenses.
- **ArrayList:** Stores the details of recorded expenses.
- **HashMap:** Maintains the total amount paid by each member.
- **Loops and Conditional Statements:** Processes expense details and calculates balances.
- **User Input Handling:** Accepts member names and expense information through the console.

## Project Structure
```text
Task4/
├── Expense.java
├── MessBillSplitter.java
└── README.md
```

## How to Run

Compile the Java files:
```bash
# 1. Clone the repository
git clone https://github.com/Sarthak-797/AscentLabs_Task4

# 2. Navigate to the repository
cd AscentLabs_Task4

# 3. Compile all Java files and create the package folder
javac -d . *.java

# 4. Run the application
java task4.MessBillSplitter
```
## Sample Output

```text
Enter number of members: 3
Enter member 1 name: ram
Enter member 2 name: rahul
Enter member 3 name: aman

Enter number of expenses: 3

Expense 1
Who paid? ram
Enter amount: 200
Enter description: auto

Expense 2
Who paid? rahul
Enter amount: 300
Enter description: ice-cream

Expense 3
Who paid? aman
Enter amount: 150
Enter description: game center

===== MESS EXPENSE SUMMARY =====

Recorded Expenses:
ram paid Rs.200.00 for auto
rahul paid Rs.300.00 for ice-cream
aman paid Rs.150.00 for game center

Total Expense: Rs.650.00
Each Member's Share: Rs.216.67

===== INDIVIDUAL BALANCES =====
ram: Rs.-16.67 (Owes)
rahul: Rs.83.33 (Gets Back)
aman: Rs.-66.67 (Owes)

===== WHO OWES WHOM =====
ram owes rahul Rs.16.67
aman owes rahul Rs.66.67
```
## Learning Outcome
Gained practical experience in managing collections, handling user input, working with multiple Java classes, and performing calculations to distribute shared expenses.
