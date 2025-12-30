public class Main {
    public static void main(String[] args) {

        Driver d1 = new Driver("Assima Sakenova", "DL12345");
        Driver d2 = new Driver("Amina Tazhibayeva", "DL67890");

        Vehicle car = new Car("Toyota", 2020, d1, 4, "Petrol");
        Vehicle motorcycle = new Motorcycle("Yamaha", 2019, d1, false);
        Vehicle truck = new Truck("Volvo", 2018, d2, 12.5, 6);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println();
        }
    }
}
