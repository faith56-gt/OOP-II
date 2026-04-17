package Lab01;

public class Sedan extends Vehicle implements Automobile{
    public Sedan(int speed, int fuel) {
        super(speed, fuel);
    }



    @Override
    public void accelerate() {
        System.out.println("The Sedan accelerates smoothly.");

    }

    @Override
    public void stop() {
        System.out.println("The Sedan stops at Red light");

    }

    @Override
    public void gas(int fuel) {
        System.out.println("Refueling the Sedan");

    }

    @Override
    public void checkSafetyRating() {

    }

    @Override
    public void toggleAC() {

    }
    void accelerate(int increament){
        speed+=increament;
        System.out.println("The Sedan accelerated by"+increament+"km/h.Current speed:"+ speed);
    }
}
