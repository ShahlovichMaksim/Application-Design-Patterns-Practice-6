/**
 * Расширение: паром .
 * Базовая цена: 0.08 $/км, бизнес-класс +60%, портовый сбор.
 */
public class FerryCostStrategy implements ICostCalculationStrategy {

    private static final double BASE_RATE_PER_KM = 0.08;
    private static final double VEHICLE       = 80.0; // перевозка авто (если багаж > 3 мест — считаем авто)

    @Override
    public double calculateCost(TripDetails details) {
        if (details.getDistance() <= 0) throw new IllegalArgumentException("Расстояние должно быть > 0");

        double base = details.getDistance() * BASE_RATE_PER_KM;

        if (details.getServiceClass() == TripDetails.ServiceClass.BUSINESS) {
            base *= 1.60;
        }

        // Багаж / авто
        if (details.hasBaggage()) {
            if (details.getBaggageCount() > 3) {
                base += VEHICLE;
            } else {
                base += details.getBaggageCount() * 12.0;
            }
        }

        base *= details.getPassengers();
        base *= details.calculateDiscountMultiplier();
        base *= details.getGroupDiscount();

        return Math.round(base * 100.0) / 100.0;
    }

    @Override
    public String getTransportName() { return "Паром"; }
}