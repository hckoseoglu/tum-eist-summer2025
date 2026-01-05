package de.tum.in.ase.eist;

public class Application {
    public static void main(String[] args) {
        // TODO: Uncomment to test your implementation
        // If your implementation is correct, there will be no error

        
        // In the first test case, the distance is 5.6 km and the delivery is delivered by bike.
        Delivery delivery1 = new Delivery(5.6, new CalculateBike());
        System.out.println(delivery1.calculatePrice());

        // In the second test case, the distance is 11.73 km and the delivery is delivered by car.
        Delivery delivery2=new Delivery(11.73,new CalculateCar());
        System.out.println(delivery2.calculatePrice());
        
    }
}
