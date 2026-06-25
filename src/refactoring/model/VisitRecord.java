package refactoring.model;

import java.math.BigDecimal;
import java.util.List;

public record VisitRecord(BigDecimal baseFee, List<ServiceItem> extraServices) {}
