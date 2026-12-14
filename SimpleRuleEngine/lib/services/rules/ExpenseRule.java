package services.rules;

import java.util.Optional;

import models.Expense;

public interface ExpenseRule {
    Optional<Violation> check(Expense expense);
}
