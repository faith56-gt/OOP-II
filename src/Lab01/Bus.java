package Lab01;

public abstract class Bus extends Vehicle{
    public Bus(int speed,int fuel){
        super(speed, fuel);
    }
    @Override
    public void accelerate() {
        System.out.println("The bus slowly gains momentum.");

    }

    @Override
    public void stop() {
        System.out.println("The bus uses air brakes to halt.");

    }

    @Override
    public void gas(int fuel) {
        System.out.println("Filling the bus with diesel.");

    }

}
