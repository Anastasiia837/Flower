public class Main {
    public static void main(String[] args) throws Exception {
        FlowerShop shop = new FlowerShop();

        shop.add(new FlowerSubscription("Weekly Roses", FlowerType.ROSE, 20.0, true));

        shop.add(new CustomFlowerSubscription("VIP Box", FlowerType.LILY, 50.0,
                true, "Color", "White"));

        shop.add(new OnlineOrder("Anna", FlowerType.TULIP,
                "Berlin", "2025-05-01", 35.0, true));

        shop.addItemFromUser();

        System.out.println(" BEFORE SAVE ");
        for (IDataEntity item : shop.getItems()) {
            System.out.println(item.toString());
        }

        shop.saveToFile("data.txt");

        FlowerShop loadedShop = new FlowerShop();
        loadedShop.loadFromFile("data.txt");

        System.out.println("\n AFTER LOAD ");
        for (IDataEntity item : loadedShop.getItems()) {
            System.out.println(item.toString());
        }
    }
}