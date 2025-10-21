public class Main {

    // метод: найти все машины нужной марки
    static Car[] getCarByBrand(Car[] cars, String brand) {
        int count = 0;
        for (Car c : cars) if (c.brand.equalsIgnoreCase(brand)) count++;
        Car[] result = new Car[count];
        int i = 0;
        for (Car c : cars) if (c.brand.equalsIgnoreCase(brand)) result[i++] = c;
        return result;
    }

    // метод: найти все машины указанной марки, которые эксплуатируются больше N лет
    static Car[] getCarByBrandAndYearOperational(Car[] cars, String brand, int years) {
        int currentYear = 2025;
        int count = 0;
        for (Car c : cars)
            if (c.brand.equalsIgnoreCase(brand) && (currentYear - c.year) > years) count++;
        Car[] result = new Car[count];
        int i = 0;
        for (Car c : cars)
            if (c.brand.equalsIgnoreCase(brand) && (currentYear - c.year) > years) result[i++] = c;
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

        System.out.println("=== Все машины марки Toyota ===");
        for (Car c : getCarByBrand(cars, "Toyota")) {
            System.out.println(c);
        }

        System.out.println("\n=== Toyota старше 7 лет (> 7 лет) ===");
        for (Car c : getCarByBrandAndYearOperational(cars, "Toyota", 7)) {
            System.out.println(c);
        }
    }
}
