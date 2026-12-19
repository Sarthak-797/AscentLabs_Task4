package task4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MessBillSplitter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Expense> expenses = new ArrayList<>();

        HashMap<String, Double> balances = new HashMap<>();

        
        System.out.print("\nEnter number of members: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] members = new String[n];

        for (int i = 0; i < n; i++) {

            System.out.print("Enter member " + (i + 1) + " name: ");
            members[i] = sc.nextLine();

            balances.put(members[i], 0.0);
        }

        
        System.out.print("\nEnter number of expenses: ");
        int expenseCount = sc.nextInt();
        sc.nextLine();

        double totalExpense = 0;

        for (int i = 0; i < expenseCount; i++) {

            System.out.println("\nExpense " + (i + 1));

            System.out.print("Who paid? ");
            String paidBy = sc.nextLine();

            if (!balances.containsKey(paidBy)) {
                System.out.println("Invalid member name!");
                i--;
                continue;
            }

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            if (amount <= 0) {
                System.out.println("Amount must be greater than zero!");
                i--;
                continue;
            }

            System.out.print("Enter description: ");
            String description = sc.nextLine();

            Expense expense = new Expense(paidBy, amount, description);

            expenses.add(expense);

            totalExpense += amount;

            
            balances.put(paidBy,balances.get(paidBy) + amount);
        }

        
        double share = totalExpense / n;

        System.out.println("\n===== MESS EXPENSE SUMMARY =====");

        System.out.println("\nRecorded Expenses:");

        for (Expense expense : expenses) {
            expense.displayExpense();
        }

        System.out.println("\nTotal Expense: Rs."
                + String.format("%.2f", totalExpense));

        System.out.println("Each Member's Share: Rs."
                + String.format("%.2f", share));

        System.out.println("\n===== INDIVIDUAL BALANCES =====");

        
        for (String member : members) {

            double balance = balances.get(member) - share;

            balances.put(member, balance);

            System.out.println(
                member + ": Rs." + String.format("%.2f", balance)
                + (balance > 0 ? " (Gets Back)" :
                balance < 0 ? " (Owes)" : " (Settled)"));
        }

        
        System.out.println("\n===== WHO OWES WHOM =====");

        ArrayList<String> debtors = new ArrayList<>();
        ArrayList<String> creditors = new ArrayList<>();

        for (String member : members) {

            double balance = balances.get(member);

            if (balance < -0.001) {
                debtors.add(member);
            }
            else if (balance > 0.001) {
                creditors.add(member);
            }
        }

        int i = 0, j = 0;

        while (i < debtors.size() && j < creditors.size()) {

            String debtor = debtors.get(i);
            String creditor = creditors.get(j);

            double debt = -balances.get(debtor);
            double credit = balances.get(creditor);

            double amount = Math.min(debt, credit);

            System.out.println(
                debtor + " owes " + creditor + " Rs."
                + String.format("%.2f", amount));

            balances.put(debtor, balances.get(debtor) + amount);
            balances.put(creditor, balances.get(creditor) - amount);

            if (Math.abs(balances.get(debtor)) < 0.001) {
                i++;
            }

            if (Math.abs(balances.get(creditor)) < 0.001) {
                j++;
            }
        }

        sc.close();
    }
}
