import java.io.PrintWriter;
import java.io.Serializable;
import java.util.Scanner;

public class CustomFlowerSubscription extends FlowerSubscription implements Serializable {
    private String customizationType;
    private String customizationValue;
    private static final long serialVersionUID = 1L;


    public CustomFlowerSubscription(String name, FlowerType type, double price,
                                    boolean active, String customizationType, String customizationValue) {
        super(name, type, price, active);
        this.customizationType = customizationType;
        this.customizationValue = customizationValue;
    }

    public CustomFlowerSubscription() {

    }

    @Override
    public void writeToFile(PrintWriter writer) {
        writer.println("CUSTOM," + name + "," + type + "," + price + "," + active + "," +
                customizationType + "," + customizationValue);
    }

    @Override
    public void readFromFile(Scanner scanner) {
        String line = scanner.nextLine();
        String[] data = line.split(",");
        if (data.length != 7) {
            throw new IllegalArgumentException("Invalid data format for CustomFlowerSubscription: expected 7 fields, got " + data.length);
        }
        name = data[1];
        type = FlowerType.valueOf(data[2]);
        price = Double.parseDouble(data[3]);
        active = Boolean.parseBoolean(data[4]);
        customizationType = data[5];
        customizationValue = data[6];
    }

    @Override
    public String toString() {
        return "CustomFlowerSubscription{" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", price=" + price +
                ", active=" + active +
                ", customizationType='" + customizationType + '\'' +
                ", customizationValue='" + customizationValue + '\'' +
                '}';
    }


}