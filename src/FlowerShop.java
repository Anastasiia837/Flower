import java.io.*;
import java.util.*;

public class FlowerShop implements Serializable {
    private final List<IDataEntity> items = new ArrayList<>();
    private static final long serialVersionUID = 1L;

    public void add(IDataEntity item) {
        items.add(item);
    }

    public List<IDataEntity> getItems() {
        return items;
    }


    public void saveToFile(String filename) throws Exception {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(items);
        }
    }

    public void loadFromFile(String filename) throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            items.clear();
            List<IDataEntity> loadedItems = (List<IDataEntity>) ois.readObject();
            items.addAll(loadedItems);
        }
    }

    public void addItemFromUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter type (SUB/CUSTOM/ORDER):");
        String type = scanner.nextLine().toUpperCase();
        try {
            switch (type) {
                case "SUB":
                    System.out.println("Name:");
                    String name = scanner.nextLine();
                    System.out.println("Type (ROSE/TULIP/LILY):");
                    FlowerType ft = FlowerType.valueOf(scanner.nextLine().toUpperCase());
                    System.out.println("Price:");
                    double price = Double.parseDouble(scanner.nextLine());
                    System.out.println("Active (true/false):");
                    boolean active = Boolean.parseBoolean(scanner.nextLine());
                    add(new FlowerSubscription(name, ft, price, active));
                    break;
                case "CUSTOM":
                    System.out.println("Name:");
                    name = scanner.nextLine();
                    System.out.println("Type (ROSE/TULIP/LILY):");
                    ft = FlowerType.valueOf(scanner.nextLine().toUpperCase());
                    System.out.println("Price:");
                    price = Double.parseDouble(scanner.nextLine());
                    System.out.println("Active (true/false):");
                    active = Boolean.parseBoolean(scanner.nextLine());
                    System.out.println("Customization Type:");
                    String cType = scanner.nextLine();
                    System.out.println("Customization Value:");
                    String cValue = scanner.nextLine();
                    add(new CustomFlowerSubscription(name, ft, price, active, cType, cValue));
                    break;
                case "ORDER":
                    System.out.println("Name:");
                    name = scanner.nextLine();
                    System.out.println("Type (ROSE/TULIP/LILY):");
                    ft = FlowerType.valueOf(scanner.nextLine().toUpperCase());
                    System.out.println("Address:");
                    String address = scanner.nextLine();
                    System.out.println("Delivery Date:");
                    String date = scanner.nextLine();
                    System.out.println("Price:");
                    price = Double.parseDouble(scanner.nextLine());
                    System.out.println("Paid (true/false):");
                    boolean paid = Boolean.parseBoolean(scanner.nextLine());
                    add(new OnlineOrder(name, ft, address, date, price, paid));
                    break;
                default:
                    System.out.println("Invalid type");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input format: " + e.getMessage());
        }
    }
}