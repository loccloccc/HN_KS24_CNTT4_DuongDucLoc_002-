package refactoring.payment;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@FunctionalInterface
public interface PaymentGateway {
    void process(BigDecimal amount);

    Map<String, PaymentGateway> REGISTRY = new ConcurrentHashMap<>(Map.of(
        "VNPay", amount -> System.out.println("Routing to VNPay Health portal..."),
        "Cash", amount -> System.out.println("Print receipt for counter...")
    ));

    static PaymentGateway get(String name) {
        PaymentGateway gateway = REGISTRY.get(name);
        if (gateway == null) {
            throw new RuntimeException("Payment not supported");
        }
        return gateway;
    }
}
