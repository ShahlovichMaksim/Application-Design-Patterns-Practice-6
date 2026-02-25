/**
 * Стратегия расчёта стоимости авиаперелёта.
 * Базовая цена: 0.12 $/км, бизнес-класс +80%, топливный сбор, налоги, багаж, пересадка.
 */
public class FlightCostStrategy implements ICostCalculationStrategy {

    private static final double BASE_RATE_PER_KM = 0.12;
    private static final double FUEL_SURCHARGE    = 0.15;  // 15% топливный сбор
    private static final double TAX_RATE          = 0.10;  // 10% налог
    private static final double BAGGAGE_FEE       = 25.0;  // за каждое место багажа

    @Override
    public double calculateCost(TripDetails details) {
        if (details.getDistance() <= 0) throw new IllegalArgumentException("Расстояние должно быть > 0");

        double base = details.getDistance() * BASE_RATE_PER_KM;

        // Класс обслуживания
        if (details.getServiceClass() == TripDetails.ServiceClass.BUSINESS) {
            base *= 1.80;
        }

        // Топливный сбор и налог
        double surcharges = base * (FUEL_SURCHARGE + TAX_RATE);
        double total = base + surcharges;

        // Пересадка +15%
        if (details.hasLayover()) total *= 1.15;

        // Багаж
        if (details.hasBaggage()) total += details.getBaggageCount() * BAGGAGE_FEE;

        // Пассажиры × скидки
        total *= details.getPassengers();
        total *= details.calculateDiscountMultiplier();
        total *= details.getGroupDiscount();

        return Math.round(total * 100.0) / 100.0;
    }

    @Override
    public String getTransportName() { return "Самолёт"; }
}