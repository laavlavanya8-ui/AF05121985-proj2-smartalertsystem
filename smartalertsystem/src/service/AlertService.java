
package service;

import dao.ExpenseDAO;
import dao.BudgetDAO;

public class AlertService {

    ExpenseDAO expenseDAO = new ExpenseDAO();
    BudgetDAO budgetDAO = new BudgetDAO();

    public void checkAlert(int userId) {

        double totalExpense = expenseDAO.getTotalExpenses(userId);
        double budget = budgetDAO.getBudget(userId);

        System.out.println("Total Expense: " + totalExpense);
        System.out.println("Budget: " + budget);

        if (totalExpense > budget) {
            System.out.println("⚠️ ALERT: You exceeded your budget!");
        } 
        else if (totalExpense > 0.8 * budget) {
            System.out.println("⚠️ Warning: You are close to your budget!");
        } 
        else {
            System.out.println("✅ You are within budget.");
        }
    }
}