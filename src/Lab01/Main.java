package Lab01;

public class Main {
    public static void main(String[] args) {
        // Create an instance of Sedan
        Sedan mySedan = new Sedan(180,24);
        SportsCar mySportsCar =new SportsCar(360,22);




        mySedan.accelerate();
        mySedan.accelerate(20);
        mySedan.checkSafetyRating();
        mySedan.toggleAC();
        mySedan.stop();
        System.out.println("\n");

        mySportsCar.accelerate();
        mySportsCar.stop();
        mySportsCar.checkSafetyRating();
        mySportsCar.toggleAC();
        System.out.println("\n");
    }
}
