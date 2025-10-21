cat > Car.java <<'EOF'
public class Car {
    int id;
    String brand, model, color, regNumber;
    int year;
    double price;

    public Car(int id, String brand, String model, int year, String color, double price, String regNumber) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.price = price;
        this.regNumber = regNumber;
    }

    @Override
    public String toString() {
        return brand + " " + model + " (" + year + "), " + color + ", " + price + "₽, " + regNumber;
    }
}
EOF

