package refactoring;

import refactoring.model.Patient;
import refactoring.model.VisitRecord;
import refactoring.model.ServiceItem;
import refactoring.model.Invoice;
import refactoring.notification.NotificationSender;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        ClinicBillingService smsBillingService = new ClinicBillingService(NotificationSender.SMS);
        ClinicBillingService zaloBillingService = new ClinicBillingService(NotificationSender.ZALO);

        Patient activePatient = new Patient("Nguyen Van A", "0912345678", true);
        Patient inactivePatient = new Patient("Tran Thi B", "0987654321", false);

        List<ServiceItem> services = new ArrayList<>();
        services.add(new ServiceItem("Blood Test", new BigDecimal("150000.00")));
        services.add(new ServiceItem("X-Ray", new BigDecimal("250000.00")));

        VisitRecord visit = new VisitRecord(new BigDecimal("1000000.00"), services);

        System.out.println("--- Case 1: Active Patient, BHYT Insurance, VNPay Payment, SMS Notification ---");
        Invoice invoice1 = smsBillingService.calculateAndPay(activePatient, visit, "BHYT", "VNPay");
        System.out.println("Expected Fee: (1000000 + 400000) * 0.2 = 280000.0");
        System.out.println("Calculated Fee: " + invoice1.totalFee());

        System.out.println("\n--- Case 2: Active Patient, BaoViet Insurance, Cash Payment, Zalo Notification ---");
        Invoice invoice2 = zaloBillingService.calculateAndPay(activePatient, visit, "BaoViet", "Cash");
        System.out.println("Expected Fee: (1000000 + 400000) - 500000 = 900000.0");
        System.out.println("Calculated Fee: " + invoice2.totalFee());

        System.out.println("\n--- Case 3: Active Patient, LifeInsurance, VNPay Payment, Zalo Notification ---");
        Invoice invoice3 = zaloBillingService.calculateAndPay(activePatient, visit, "LifeInsurance", "VNPay");
        System.out.println("Expected Fee: (1000000 + 400000) * 0.5 = 700000.0");
        System.out.println("Calculated Fee: " + invoice3.totalFee());

        System.out.println("\n--- Case 4: Active Patient, CorporateInsurance, Cash Payment, SMS Notification ---");
        Invoice invoice4 = smsBillingService.calculateAndPay(activePatient, visit, "CorporateInsurance", "Cash");
        System.out.println("Expected Fee: (1000000 + 400000) * 0.3 = 420000.0");
        System.out.println("Calculated Fee: " + invoice4.totalFee());

        System.out.println("\n--- Case 5: Inactive Patient Exception Handling ---");
        try {
            smsBillingService.calculateAndPay(inactivePatient, visit, "BHYT", "VNPay");
        } catch (RuntimeException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }

        System.out.println("\n--- Case 6: Unsupported Payment Exception Handling ---");
        try {
            smsBillingService.calculateAndPay(activePatient, visit, "BHYT", "Momo");
        } catch (RuntimeException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }
    }
}
