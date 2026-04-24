import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Scanner;

public class FlowerSubscription implements IDataEntity, Serializable {
    protected String name;
    protected FlowerType type;
    protected double price;
    protected boolean active;
    private static final long serialVersionUID = 1L;

    public FlowerSubscription() {}

    public FlowerSubscription(String name, FlowerType type, double price, boolean active) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.active = active;
    }

    @Override
    public void writeToFile(PrintWriter writer) {
        writer.println("SUB," + name + "," + type + "," + price + "," + active);
    }

    @Override
    public void readFromFile(Scanner scanner) {
        String line = scanner.nextLine();
        String[] data = line.split(",");
        if (data.length != 5) {
            throw new IllegalArgumentException("Invalid data format for FlowerSubscription: expected 5 fields, got " + data.length);
        }
        name = data[1];
        type = FlowerType.valueOf(data[2]);
        price = Double.parseDouble(data[3]);
        active = Boolean.parseBoolean(data[4]);
    }

    @Override
    public String toString() {
        return "FlowerSubscription{" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", price=" + price +
                ", active=" + active +
                '}';
    }

}