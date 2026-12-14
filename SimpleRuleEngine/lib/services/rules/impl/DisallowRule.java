package services.rules.impl;

import java.util.Optional;

import models.Expense;
import services.rules.ExpenseRule;
import services.rules.Violation;

public class DisallowRule implements ExpenseRule {


    @Override
    public Optional<Violation> check(Expense expense) {
        return Optional.of(new Violation("DisallowRule: Expense type " + expense.getExpense_type() + " is not allowed."));
    }
    
}
