package LLD.BuilderDesignPattern;

public class Main {
    static void main() {
        Car.CarBuilder carBuilder = new Car.CarBuilder();
        Car car1 = carBuilder.setColor("hupp").build();
        System.out.println(car1);

        Car car2 = carBuilder.build();
        System.out.println(car2);
    }
}
