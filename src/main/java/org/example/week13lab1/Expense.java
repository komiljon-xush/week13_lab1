package org.example.week13lab1;

public class Expense {
    private String category;
    private double amount;
    private String note;

    public Expense(String category, double amount, String note) {

        this.category = category;
        this.amount = amount;
        this.note = note;
    }

    public String toFileString() {
        return category + "|" + amount + "|" + note;
    }

    @Override
    public String toString() {
        String notePart = (note == null || note.isEmpty()) ? "" : " (" + note + ")";

        return String.format("%s $%.2f%s", category, amount, notePart);
    }

    public double getAmount()  {  return amount;  }
}