package services.rules.impl;

import java.util.List;
import java.util.Optional;

import models.Expense;
import services.rules.TripRule;
import services.rules.Violation;

public class TripTotalMaxAmountRule implements TripRule {
    private final double maxAmount;

    public TripTotalMaxAmountRule(double maxAmount) {
        this.maxAmount = maxAmount;
    }

    @Override
    public Optional<Violation> check(List<Expense> expenses) {
        double totalAmount = expenses.stream().mapToDouble(Expense::getAmount).sum();
        if (totalAmount > maxAmount) {
            return Optional.of(new Violation("TripTotalMaxAmountRule: Total trip amount exceeds the maximum allowed amount of " + maxAmount));
        }
        return Optional.empty();
    }
    
}   
