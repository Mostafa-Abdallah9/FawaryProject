public class CarFactory {
    public Car createCar(String type) {

        if (type.equalsIgnoreCase("gas")) {
            return new Car(new GasolineEngine());
        }

        if (type.equalsIgnoreCase("electric")) {
            return new Car(new ElectricEngine());
        }

        if (type.equalsIgnoreCase("hybrid")) {
            return new Car(new MixedHybridEngine());
        }

        return null;
    }
}
