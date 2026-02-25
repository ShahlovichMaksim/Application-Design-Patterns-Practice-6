import java.util.ArrayList;
import java.util.List;

public class TripDetails {
    public enum ServiceClass { ECONOMY, BUSINESS }
    public enum PassengerType { ADULT, CHILD, PENSIONER }

    private double distance;
    private int passengers;
    private ServiceClass serviceClass;
    private List<PassengerType> passengerTypes;
    private boolean hasBaggage;
    private boolean hasLayover;
    private int baggageCount;

    public TripDetails(double distance, int passengers, ServiceClass serviceClass) {
        this.distance = distance;
        this.passengers = passengers;
        this.serviceClass = serviceClass;
        this.passengerTypes = new ArrayList<>();
        this.hasBaggage = false;
        this.hasLayover = false;
        this.baggageCount = 0;
        for (int i = 0; i < passengers; i++) {
            passengerTypes.add(PassengerType.ADULT);
        }
    }

    public void addPassengerType(PassengerType type) {
        passengerTypes.add(type);
    }

    public void setBaggage(boolean hasBaggage, int count) {
        this.hasBaggage = hasBaggage;
        this.baggageCount = count;
    }

    public void setHasLayover(boolean hasLayover) {
        this.hasLayover = hasLayover;
    }

    public double calculateDiscountMultiplier() {
        if (passengerTypes.isEmpty()) return 1.0;
        double total = 0;
        for (PassengerType pt : passengerTypes) {
            switch (pt) {
                case CHILD:    total += 0.5; break;
                case PENSIONER: total += 0.75; break;
                default:       total += 1.0; break;
            }
        }
        return total / passengerTypes.size();
    }

    public double getGroupDiscount() {
        if (passengers >= 10) return 0.85;
        if (passengers >= 5)  return 0.92;
        return 1.0;
    }

    public double getDistance()     { return distance; }
    public int getPassengers()      { return passengers; }
    public ServiceClass getServiceClass() { return serviceClass; }
    public boolean hasBaggage()     { return hasBaggage; }
    public int getBaggageCount()    { return baggageCount; }
    public boolean hasLayover()     { return hasLayover; }
}