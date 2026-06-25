package refactoring.insurance;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@FunctionalInterface
public interface InsuranceStrategy {
    BigDecimal apply(BigDecimal fee);

    Map<String, InsuranceStrategy> REGISTRY = new ConcurrentHashMap<>(Map.of(
        "BHYT", fee -> fee.multiply(new BigDecimal("0.2")),
        "BaoViet", fee -> {
            BigDecimal discounted = fee.subtract(new BigDecimal("500000"));
            return discounted.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : discounted;
        },
        "LifeInsurance", fee -> fee.multiply(new BigDecimal("0.5")),
        "CorporateInsurance", fee -> fee.multiply(new BigDecimal("0.3"))
    ));

    static InsuranceStrategy get(String type) {
        if (type == null) {
            return fee -> fee;
        }
        return REGISTRY.getOrDefault(type, fee -> fee);
    }
}
