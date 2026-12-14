package services;

import java.util.List;
import java.util.Map;

import models.Expense;
import models.ExpenseType;
import services.rules.ExpenseRule;
import services.rules.TripRule;
import services.rules.Violation;

public interface RuleEngine {
    
    List<Violation> evaluate(
        List<Expense> expenses,
        Map<ExpenseType, List<ExpenseRule>> expensesRuleRegistry,
        List<ExpenseRule> allExpenseRulesRegistry,
        List<TripRule> tripRulesRegistry
    );
}
