//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CarFactory factory = new CarFactory();

        Car car = factory.createCar("hybrid");

        car.start();
        System.out.println("Car started at speed " + car.getSpeed());

        car.accelerate();
        System.out.println("Speed increased to " + car.getSpeed());

        car.accelerate();
        System.out.println("Speed increased to " + car.getSpeed());

        car.accelerate();
        System.out.println("Speed increased to " + car.getSpeed());
        car.brake();
        System.out.println("Speed decreased to " + car.getSpeed());

        car.changeEngine(new GasolineEngine());
        System.out.println("Engine changed");

        car.accelerate();
        System.out.println("Speed now " + car.getSpeed());
    }

    }
