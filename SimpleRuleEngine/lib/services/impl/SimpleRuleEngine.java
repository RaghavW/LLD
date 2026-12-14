package services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import models.Expense;
import models.ExpenseType;
import services.RuleEngine;
import services.rules.ExpenseRule;
import services.rules.TripRule;
import services.rules.Violation;

public class SimpleRuleEngine implements RuleEngine {

    @Override
    public List<Violation> evaluate(
            List<Expense> expenses,
            Map<ExpenseType, List<ExpenseRule>> expensesRuleRegistry,
            List<ExpenseRule> allExpenseRulesRegistry,
            List<TripRule> tripRulesRegistry) {
        List<Violation> violations = new ArrayList<>();
        // Expense level
        for (Expense expense : expenses) {
            List<ExpenseRule> expenseRules = expensesRuleRegistry.getOrDefault(expense.getExpense_type(),
                    new ArrayList<>());
            checkExpenseAgaintRules(expense, expenseRules, violations);

            checkExpenseAgaintRules(expense, allExpenseRulesRegistry, violations);
        }

        // Trip level
        for (TripRule tripRule : tripRulesRegistry) {
            tripRule.check(expenses).ifPresent(violations::add);
        }
        
        return violations;
    }

    private void checkExpenseAgaintRules(Expense expense, List<ExpenseRule> rules, List<Violation> violations) {
        for (ExpenseRule rule : rules) {
            rule.check(expense).ifPresent(violations::add);
        }
    }
}
