
package model;

import java.util.Date;

public class expense {

    private int userId;
    private String category;
    private double amount;
    private Date date;

    // Constructor
    public expense(int userId, String category, double amount, Date date) {
        this.userId = userId;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public Date getDate() {
        return date;
    }
}