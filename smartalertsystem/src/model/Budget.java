package model;

public class Budget {

    private int userId;
    private double monthlyLimit;

    public Budget(int userId, double monthlyLimit) {
        this.userId = userId;
        this.monthlyLimit = monthlyLimit;
    }

    public int getUserId() {
        return userId;
    }

    public double getMonthlyLimit() {
        return monthlyLimit;
    }
}