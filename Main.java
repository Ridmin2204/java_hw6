cat > Main.java <<'EOF'
public class Main {

    // м13
    static Car[] getCarByBrand(Car[] cars, String brand) {
        int count = 0;
        for (Car car : cars)
            if (car.brand.equalsIgnoreCase(brand)) count++;

        Car[] result = new Car[count];
        int i = 0;
        for (Car car : cars)
            if (car.brand.equalsIgnoreCase(brand)) result[i++] = car;

        return result;
    }

    // м16
    static Car[] getCarByBrandAndYearOperational(Car[] cars, String brand, int years) {
        int currentYear = 2025;
        int count = 0;
        for (Car car : cars)
            if (car.brand.equalsIgnoreCase(brand) && (currentYear - car.year) > years) count++;

        Car[] result = new Car[count];
        int i = 0;
        for (Car car : cars)
            if (car.brand.equalsIgnoreCase(brand) && (currentYear - car.year) > years)
                result[i++] = car;

        return result;
    }

    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2015, "Белый", 14500.0, "A123AA77"),
            new Car(2, "BMW", "320i", 2018, "Серый", 21000.0, "B456BB77"),
            new Car(3, "Toyota", "RAV4", 2021, "Чёрный", 28000.0, "C789CC77"),
            new Car(4, "Lada", "Vesta", 2016, "Синий", 7000.0, "E001EE77"),
            new Car(5, "Toyota", "Corolla", 2010, "Красный", 6000.0, "K007KK77")
        };

        System.out.println("=== Все машины Toyota ===");
        for (Car c : getCarByBrand(cars, "Toyota")) System.out.println(c);

        System.out.println("\n=== Toyota старше 7 лет ===");
        for (Car c : getCarByBrandAndYearOperational(cars, "Toyota", 7)) System.out.println(c);
    }
}


