package refactoring.model;

import java.math.BigDecimal;

public record Invoice(Patient patient, BigDecimal totalFee, String status) {}
