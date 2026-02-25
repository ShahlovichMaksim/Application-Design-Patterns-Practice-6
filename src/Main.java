public class Main {
    public static void main(String[] args) {

        TravelBookingContext context = new TravelBookingContext();

        // Тест 1: Авиаперелёт, эконом, 1 пассажир
        System.out.println("Тест 1: Авиаперелёт, эконом, 1 взрослый");
        context.setStrategy(new FlightCostStrategy());
        TripDetails trip1 = new TripDetails(2500, 1, TripDetails.ServiceClass.ECONOMY);
        double cost1 = context.calculateCost(trip1);
        System.out.printf("  Итого: %.2f $%n%n", cost1);

        //Тест 2: Тот же маршрут, бизнес-класс
        System.out.println("Тест 2: Авиаперелёт, бизнес-класс, 1 взрослый");
        TripDetails trip2 = new TripDetails(2500, 1, TripDetails.ServiceClass.BUSINESS);
        double cost2 = context.calculateCost(trip2);
        System.out.printf("  Итого: %.2f $%n%n", cost2);

        //Тест 3: Поезд, семья (2 взрослых + 1 ребёнок)
        System.out.println("Тест 3: Поезд, эконом, семья");
        context.setStrategy(new TrainCostStrategy());
        TripDetails trip3 = new TripDetails(800, 3, TripDetails.ServiceClass.ECONOMY);
        trip3.addPassengerType(TripDetails.PassengerType.ADULT);
        trip3.addPassengerType(TripDetails.PassengerType.ADULT);
        trip3.addPassengerType(TripDetails.PassengerType.CHILD);
        trip3.setBaggage(true, 2);
        double cost3 = context.calculateCost(trip3);
        System.out.printf("  Итого: %.2f $%n%n", cost3);

        //Тест 4: Автобус, пенсионер, с пересадкой
        System.out.println("Тест 4: Автобус, пенсионер, с пересадкой ");
        context.setStrategy(new BusCostStrategy());
        TripDetails trip4 = new TripDetails(300, 1, TripDetails.ServiceClass.ECONOMY);
        trip4.addPassengerType(TripDetails.PassengerType.PENSIONER);
        trip4.setHasLayover(true);
        double cost4 = context.calculateCost(trip4);
        System.out.printf("  Итого: %.2f $%n%n", cost4);

        //Тест 5: Автобус бизнес-класс (предупреждение)
        System.out.println("Тест 5: Автобус + бизнес-класс (нет такой опции)");
        TripDetails trip5 = new TripDetails(300, 2, TripDetails.ServiceClass.BUSINESS);
        double cost5 = context.calculateCost(trip5);
        System.out.printf("  Итого: %.2f $%n%n", cost5);

        //Тест 6: Паром, групповая поездка 10 человек
        System.out.println("Тест 6: Паром, группа 10 человек, багаж (авто)");
        context.setStrategy(new FerryCostStrategy());
        TripDetails trip6 = new TripDetails(150, 10, TripDetails.ServiceClass.ECONOMY);
        trip6.setBaggage(true, 5); // >3 мест багажа = авто
        double cost6 = context.calculateCost(trip6);
        System.out.printf("  Итого: %.2f $%n%n", cost6);

        //Тест 7: Ошибка — стратегия не установлена
        System.out.println("Тест7: Ошибка — нет стратегии");
        TravelBookingContext emptyCtx = new TravelBookingContext();
        try {
            emptyCtx.calculateCost(new TripDetails(100, 1, TripDetails.ServiceClass.ECONOMY));
        } catch (IllegalStateException e) {
            System.out.println("   Ошибка: " + e.getMessage());
        }

        //Тест 8: Ошибка — отрицательное расстояние
        System.out.println("\n Тест 8: Ошибка — неверное расстояние");
        context.setStrategy(new FlightCostStrategy());
        try {
            context.calculateCost(new TripDetails(-50, 1, TripDetails.ServiceClass.ECONOMY));
        } catch (IllegalArgumentException e) {
            System.out.println("   Ошибка: " + e.getMessage());
        }

        //История расчётов
        context.printHistory();
    }
}