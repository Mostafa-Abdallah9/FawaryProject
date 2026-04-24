public class MixedHybridEngine implements Engine {
    private int speed;
    private GasolineEngine gasolineEngine;
    private ElectricEngine electricEngine;

    public MixedHybridEngine() {
        this.gasolineEngine = new GasolineEngine() ;
        this.electricEngine = new ElectricEngine();
    }
    public void increase() {
    }
    public void decrease() {
    }
    public void setSpeed(int speed) {
        this.speed = speed;

        if (speed < 50) {
        electricEngine.setSpeed(speed);
        System.out.println("ElectrisEngineSpeed is" + speed);
        } else {
            gasolineEngine.setSpeed(speed);
            System.out.println("GasolineEngineSpeed is" + speed);
        }
    }
    public int getSpeed() {
        return speed;
    }

}
