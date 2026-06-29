package Homework.Homework_15.Task2;

class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
        Car car = new Car();

        System.out.println(vehicle.description());
        vehicle.oldMethod();
        System.out.println();

        System.out.println(car.description());
        car.newMethod();
        System.out.println();

        Calculation multiplication = (val1, val2) -> val1 * val2;
        System.out.println("multiplication.calculate(5, 10):");
        System.out.println(multiplication.calculate(5, 10));
        System.out.println();

        Calculation divination = (val1, val2) -> val1 / val2;
        System.out.println("divination.calculate(10, 2):");
        System.out.println(divination.calculate(10, 2));
        System.out.println();
    }
}
