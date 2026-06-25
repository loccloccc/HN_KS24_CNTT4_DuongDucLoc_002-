package refactoring;

import refactoring.model.Invoice;
import refactoring.model.Patient;
import refactoring.model.ServiceItem;
import refactoring.model.VisitRecord;
import refactoring.insurance.InsuranceStrategy;
import refactoring.payment.PaymentGateway;
import refactoring.notification.NotificationSender;

import java.math.BigDecimal;

public class ClinicBillingService {
    private final NotificationSender notificationSender;

    public ClinicBillingService(NotificationSender notificationSender) {
        this.notificationSender = notificationSender;
    }

    public Invoice calculateAndPay(Patient patient, VisitRecord visit, String insuranceType, String paymentGatewayName) {
        if (!patient.isActive()) {
            throw new RuntimeException("Patient record locked");
        }

        BigDecimal totalFee = calculateTotalFee(visit);

        totalFee = InsuranceStrategy.get(insuranceType).apply(totalFee);

        PaymentGateway.get(paymentGatewayName).process(totalFee);

        notificationSender.send(patient, "billing info");

        return new Invoice(patient, totalFee, "PAID");
    }

    private BigDecimal calculateTotalFee(VisitRecord visit) {
        return visit.extraServices().stream()
                .map(ServiceItem::fee)
                .reduce(visit.baseFee(), BigDecimal::add);
    }
}
