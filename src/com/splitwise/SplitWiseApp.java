package com.splitwise;

import java.util.*;

public class SplitWiseApp {
    public static void main(String[] args) {
        // Sample Input
        List<Expense> expenses = new ArrayList<>();
        expenses.add(new Expense("A", 100, Arrays.asList("A","B","C","D")));
        expenses.add(new Expense("B", 500, Arrays.asList("C","D")));
        expenses.add(new Expense("D", 300, Arrays.asList("A","B")));

        // Track balances
        Map<String, Double> balance = new HashMap<>();

        // Process each expense
        for (Expense e : expenses) {
            balance.put(e.payer, balance.getOrDefault(e.payer, 0.0) + e.amount);

            if (e.weightage == null) { // Equal split
                double share = e.amount / e.participants.size();
                for (String p : e.participants) {
                    balance.put(p, balance.getOrDefault(p, 0.0) - share);
                }
            } else { // Uneven split
                for (Map.Entry<String, Double> entry : e.weightage.entrySet()) {
                    String person = entry.getKey();
                    double ratio = entry.getValue();
                    balance.put(person, balance.getOrDefault(person, 0.0) - e.amount * ratio);
                }
            }
        }

        // Print balances
        System.out.println("Final Balances:");
        for (Map.Entry<String, Double> entry : balance.entrySet()) {
            double val = entry.getValue();
            if (val > 0) {
                System.out.println(entry.getKey() + " gets " + val);
            } else if (val < 0) {
                System.out.println(entry.getKey() + " gives " + (-val));
            }
        }

        // Person-to-Person Settlements
        System.out.println("\nPerson to Person Settlements:");
        List<Map.Entry<String, Double>> owes = new ArrayList<>();
        List<Map.Entry<String, Double>> gets = new ArrayList<>();

        for (Map.Entry<String, Double> entry : balance.entrySet()) {
            if (entry.getValue() < 0) owes.add(entry);
            else if (entry.getValue() > 0) gets.add(entry);
        }

        int i = 0, j = 0;
        while (i < owes.size() && j < gets.size()) {
            String debtor = owes.get(i).getKey();
            String creditor = gets.get(j).getKey();
            double amount = Math.min(-owes.get(i).getValue(), gets.get(j).getValue());

            System.out.println(debtor + " needs to pay " + amount + " to " + creditor);

            owes.get(i).setValue(owes.get(i).getValue() + amount);
            gets.get(j).setValue(gets.get(j).getValue() - amount);

            if (owes.get(i).getValue() == 0) i++;
            if (gets.get(j).getValue() == 0) j++;
        }
    }
}
