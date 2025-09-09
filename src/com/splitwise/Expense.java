package com.splitwise;

import java.util.*;

public class Expense {
    String payer;
    double amount;
    List<String> participants;
    Map<String, Double> weightage;

    // Equal split constructor
    public Expense(String payer, double amount, List<String> participants) {
        this.payer = payer;
        this.amount = amount;
        this.participants = participants;
        this.weightage = null; // no uneven split
    }

    // Uneven split constructor
    public Expense(String payer, double amount, Map<String, Double> weightage) {
        this.payer = payer;
        this.amount = amount;
        this.weightage = weightage;
        this.participants = new ArrayList<>(weightage.keySet());
    }
}
