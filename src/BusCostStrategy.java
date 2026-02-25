/**
 * Стратегия расчёта стоимости автобусного билета.
 * Самый дешёвый вид транспорта: 0.02 $/км.
 */
public class BusCostStrategy implements ICostCalculationStrategy {

    private static final double BASE_RATE_PER_KM = 0.02;
    private static final double BAGGAGE       = 5.0;

    @Override
    public double calculateCost(TripDetails details) {
        if (details.getDistance() <= 0) throw new IllegalArgumentException("Расстояние должно быть > 0");

        double base = details.getDistance() * BASE_RATE_PER_KM;

        // Автобус предлагает только эконом, бизнес-класса нет — игнорируем
        if (details.getServiceClass() == TripDetails.ServiceClass.BUSINESS) {
            System.out.println("Бизнес-класс недоступен для автобуса. Применён эконом.");
        }

        // Пересадка +5%
        if (details.hasLayover()) base *= 1.05;

        // Багаж
        if (details.hasBaggage()) base += details.getBaggageCount() * BAGGAGE;

        base *= details.getPassengers();
        base *= details.calculateDiscountMultiplier();
        base *= details.getGroupDiscount();

        return Math.round(base * 100.0) / 100.0;
    }

    @Override
    public String getTransportName() { return "Автобус"; }
}