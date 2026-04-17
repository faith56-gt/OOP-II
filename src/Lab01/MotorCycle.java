package Lab01;

abstract class MotorCycle extends Vehicle {
    public MotorCycle(int speed,int fuel){
        super(speed, fuel);
    }

    @Override
    public void accelerate() {
        System.out.println("The motorcycle twists the throttle and speeds up .");

    }

    @Override
    public void stop() {
        System.out.println("The motorcycle applies disc brakes .");

    }

    @Override
    public void gas(int fuel) {
        System.out.println("Refueling the motorcycle with premium gas .");

    }

}
