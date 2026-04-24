import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Scanner;

public class OnlineOrder implements IDataEntity, Serializable {
    private String orderID;
    private String name;
    private FlowerType type;
    private String address;
    private String deliveryDate;
    private double price;
    private boolean paid;
    private static final long serialVersionUID = 1L;

    public OnlineOrder() {}

    public OnlineOrder(String name, FlowerType type, String address,
                       String deliveryDate, double price, boolean paid) {
        this.orderID = OrderIDGenerator.generate();
        this.name = name;
        this.type = type;
        this.address = address;
        this.deliveryDate = deliveryDate;
        this.price = price;
        this.paid = paid;
    }

    @Override
    public void writeToFile(PrintWriter writer) {
        writer.println("ORDER," + orderID + "," + name + "," + type + "," + address + "," +
                deliveryDate + "," + price + "," + paid);
    }

    @Override
    public void readFromFile(Scanner scanner) {
        String line = scanner.nextLine();
        String[] data = line.split(",");
        if (data.length != 8) {
            throw new IllegalArgumentException("Invalid data format for OnlineOrder: expected 8 fields, got " + data.length);
        }
        orderID = data[1];
        name = data[2];
        type = FlowerType.valueOf(data[3]);
        address = data[4];
        deliveryDate = data[5];
        price = Double.parseDouble(data[6]);
        paid = Boolean.parseBoolean(data[7]);
    }


    @Override
    public String toString() {
        return "OnlineOrder{" +
                "orderID='" + orderID + '\'' +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", address='" + address + '\'' +
                ", deliveryDate='" + deliveryDate + '\'' +
                ", price=" + price +
                ", paid=" + paid +
                '}';
    }
}