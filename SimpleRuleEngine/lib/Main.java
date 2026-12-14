import java.util.ArrayList;
import java.util.List;

import models.Expense;
import models.ExpenseType;
import registry.RuleRegistry;
import services.impl.SimpleRuleEngine;
import services.rules.Violation;

/**
 * Main
 */
public class Main {

    public static void main(String[] args) {
        // Call from here
        List<Expense> expenses = new ArrayList<>();
        expenses.add(new Expense("1", "123", 50.0, ExpenseType.RESTAURANT));
        expenses.add(new Expense("2", "123", 50.0, ExpenseType.RESTAURANT));
        expenses.add(new Expense("3", "123", 50.0, ExpenseType.RESTAURANT));  
        
        List<Violation> violations = new SimpleRuleEngine().evaluate(
            expenses,
            RuleRegistry.getExpenseRuleRegistry(),
            RuleRegistry.getAllExpenseRuleRegistry(),
            RuleRegistry.getTripRuleRegistry()
        );
        if (violations.isEmpty()) {
            System.out.println("No violations found.");
        } else {
            System.out.println("Violations found:");
        }
        for (Violation violation : violations) {
            System.out.println(violation.getMessage());
        }
    }
}