public class Main Main {
    public static void main(String[] args) {
        Bike bike1 = new Bike();
        bike1.printBikeDetails();

        Bike Bike2 = new Bike("BIKE_001", 80, true, 50.5);
        bike2.ride();
        bike2.printBikeDetails();
    }
}
