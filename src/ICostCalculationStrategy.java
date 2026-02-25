public interface ICostCalculationStrategy {
    double calculateCost(TripDetails details);
    String getTransportName();
}