class Vehicle {
    public String startEngine() {
        return "Vehicle engine started";
    }
}
class Car extends Vehicle {
    @Override
    public String startEngine() {
        return "Car engine roars";
    }
}









































class Motorcycle extends Vehicle {
    @Override
    public String startEngine() {
        return "Motorcycle engine revs";
    }
}
public class Main {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Motorcycle();
        System.out.println(v1.startEngine());
        System.out.println(v2.startEngine());
        Vehicle[] vehicles = {new Car(), new Motorcycle()};
        System.out.println("\nUsing Parent Class Reference Array:");
        for (Vehicle v : vehicles) {
            System.out.println(v.startEngine());
        }
    }
}