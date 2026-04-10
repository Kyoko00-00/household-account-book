package com.example;

public class BudgetEntry {
    private String date;
    private String item;
    private int amount;

    public BudgetEntry() {
    }
    public BudgetEntry(String date, String item, int amount) {
        this.date = date;
        this.item = item;
        this.amount = amount;
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; } // 追加

    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; } // 追加

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; } // 追加
}