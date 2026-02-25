/**
 * Стратегия расчёта стоимости ж/д билета.
 * Базовая цена: 0.05 $/км, бизнес-класс (купе) +50%, региональный коэффициент.
 */
public class TrainCostStrategy implements ICostCalculationStrategy {

    private static final double BASE_RATE_PER_KM  = 0.05;
    private static final double BAGGAGE         = 10.0;

    @Override
    public double calculateCost(TripDetails details) {
        if (details.getDistance() <= 0) throw new IllegalArgumentException("Расстояние должно быть > 0");

        double base = details.getDistance() * BASE_RATE_PER_KM;

        if (details.getServiceClass() == TripDetails.ServiceClass.BUSINESS) {
            base *= 1.50; // купе / бизнес-вагон
        }

        // Пересадка +10%
        if (details.hasLayover()) base *= 1.10;

        // Багаж
        if (details.hasBaggage()) base += details.getBaggageCount() * BAGGAGE;

        base *= details.getPassengers();
        base *= details.calculateDiscountMultiplier();
        base *= details.getGroupDiscount();

        return Math.round(base * 100.0) / 100.0;
    }

    @Override
    public String getTransportName() { return "Поезд"; }
}