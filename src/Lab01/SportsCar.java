package Lab01;

public class SportsCar extends Vehicle implements Automobile{
    public SportsCar(int speed, int fuel) {
        super(speed, fuel);
    }

    @Override
    public void accelerate() {
        System.out.println("The SportsCar roars from 0 to 100 real fast!");

    }

    @Override
    public void stop() {
        System.out.println("High-performance ceramic brakes applied.");

    }

    @Override
    public void gas(int fuel) {
        System.out.println("Filling with high-octane racing fuel.");

    }

    @Override
    public void checkSafetyRating() {
        System.out.println("SportsCar Safety Rating: 4 Stars .");

    }

    @Override
    public void toggleAC() {
        System.out.println("SportsCar AC turned to Max Chill .");

    }
}
