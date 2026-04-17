package Lab01;

public abstract class Vehicle implements Automobile {
    protected int speed;

    public Vehicle(int speed,int fuel){

        this.speed=speed;
    }

    public abstract void accelerate() ;
    public abstract void stop();
    public abstract void gas(int fuel);
}
