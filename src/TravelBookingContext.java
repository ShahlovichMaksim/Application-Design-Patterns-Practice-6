import java.util.ArrayList;
import java.util.List;

public class TravelBookingContext {

    private ICostCalculationStrategy strategy;
    private List<String> history = new ArrayList<>();

    public TravelBookingContext() {}

    public TravelBookingContext(ICostCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    /** Смена стратегии*/
    public void setStrategy(ICostCalculationStrategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("Стратегия не может быть null");
        this.strategy = strategy;
        System.out.println("Выбран транспорт: " + strategy.getTransportName());
    }

    /** Расчёт стоимости */
    public double calculateCost(TripDetails details) {
        if (strategy == null) throw new IllegalStateException("Стратегия не установлена. Выберите тип транспорта.");
        double cost = strategy.calculateCost(details);
        String record = String.format("%s | %.0f км | %d пасс. | %s | %.2f $",
                strategy.getTransportName(),
                details.getDistance(),
                details.getPassengers(),
                details.getServiceClass(),
                cost);
        history.add(record);
        return cost;
    }

    public void printHistory() {
        if (history.isEmpty()) { System.out.println("  История расчётов пуста."); return; }
        System.out.println("\nИстория расчётов");
        for (int i = 0; i < history.size(); i++) {
            System.out.printf("  %d. %s%n", i + 1, history.get(i));
        }
    }

    public ICostCalculationStrategy getStrategy() { return strategy; }
}