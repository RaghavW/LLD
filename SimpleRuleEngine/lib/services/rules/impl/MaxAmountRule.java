package services.rules.impl;

import java.util.Optional;

import models.Expense;
import services.rules.ExpenseRule;
import services.rules.Violation;

public class MaxAmountRule implements ExpenseRule {
    private final double maxAmount;

    public MaxAmountRule(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    public Optional<Violation> check(Expense expense) {
        if (expense.getAmount() > maxAmount) {
            return Optional.of(new Violation("MaxAmountRule: Expense amount " + expense.getAmount() + " exceeds the maximum allowed amount of " + maxAmount));
        }
        return Optional.empty();
    }



}
