package registry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import models.ExpenseType;
import services.rules.ExpenseRule;
import services.rules.TripRule;
import services.rules.impl.DisallowRule;
import services.rules.impl.MaxAmountRule;
import services.rules.impl.TripTotalMaxAmountRule;

public class RuleRegistry {
    public static Map<ExpenseType, List<ExpenseRule>> getExpenseRuleRegistry(){
        Map<ExpenseType, List<ExpenseRule>> registry = new HashMap<>();
        registry.put(ExpenseType.AIRFARE, List.of(new DisallowRule(), new MaxAmountRule(500)));
        registry.put(ExpenseType.RESTAURANT, List.of(new MaxAmountRule(100)));
        registry.put(ExpenseType.SHOPPING, List.of(new DisallowRule(), new MaxAmountRule(200)));
        return registry;
    }

    public static List<ExpenseRule> getAllExpenseRuleRegistry(){
        return List.of(new MaxAmountRule(200));
    }

    public static List<TripRule> getTripRuleRegistry(){
        return List.of(new TripTotalMaxAmountRule(500));
    }
}
