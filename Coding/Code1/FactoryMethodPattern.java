//4. Factory Method Pattern

//Use Case: A vehicle factory that creates different types of vehicles (Car, Truck) based on the input.

interface Vehicle
{
    void drive();
}

class Car implements Vehicle 
{
    public void drive() 
    {
        System.out.println("Driving a car.");
    }
}

class Truck implements Vehicle 
{
    public void drive() {
        System.out.println("Driving a truck.");
    }
}

abstract class VehicleFactory {
    public abstract Vehicle createVehicle();
}

class CarFactory extends VehicleFactory 
{
    public Vehicle createVehicle() 
    {
        return new Car();
    }
}

class TruckFactory extends VehicleFactory 
{
    public Vehicle createVehicle() 
    {
        return new Truck();
    }
}

public class FactoryMethodPattern
{
    public static void main(String[] args) 
    {
        VehicleFactory carFactory = new CarFactory();
        Vehicle car = carFactory.createVehicle();
        car.drive(); 

        VehicleFactory truckFactory = new TruckFactory();
        Vehicle truck = truckFactory.createVehicle();
        truck.drive(); 
    }
}