public class Car {
    private Engine engine;
    private int speed = 0;
    public Car(Engine engine) {
        this.engine = engine;
    }
    public void start() {
        speed = 0;
        engine.setSpeed(speed);
    }
    public void stop() {
        speed = 0;
        engine.setSpeed(speed);
        System.out.println("Car stopped");
    }
    public void accelerate() {
        if (speed < 200) {
            speed += 20;
        }
        engine.setSpeed(speed);
        System.out.println("Accelerated Speed: " + speed);

    }
    public void brake() {
        if (speed >= 20) {
            speed -= 20;
        } else {
            speed = 0;
        }
        engine.setSpeed(speed);
        System.out.println("Braked Speed: " + speed);

    }
    public void changeEngine(Engine newEngine) {
        this.engine = newEngine;
        this.engine.setSpeed(speed);
    }
    public int getSpeed() {
        return speed;
    }
}
