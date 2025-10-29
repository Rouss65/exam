import java.util.ArrayList;

class Cosmetic {
    String name;
    String brand;
    double price;
    String category;

    Cosmetic(String name, String brand, double price, String category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }
    void apply() {
        System.out.println("Using cosmetic product");
    }
    void discount() {
        if (price > 1000) {
            price = price * 0.9;
        }
    }
    @Override
    public String toString() {
        return brand + " " + name + " (" + category + ") " + price + " сом";
    }
}

class Cream extends Cosmetic {
    Cream(String name, String brand, double price, String category) {
        super(name, brand, price, category);
    }

    @Override
    void apply() {
        System.out.println("Putting cream on face");
    }
}

class Lipstick extends Cosmetic {
    Lipstick(String name, String brand, double price, String category) {
        super(name, brand, price, category);
    }

    @Override
    void apply() {
        System.out.println("Applying lipstick");
    }
}

class Perfume extends Cosmetic {
    Perfume(String name, String brand, double price, String category) {
        super(name, brand, price, category);
    }

    @Override
    void apply() {
        System.out.println("Spray perfume");
    }
}

class BeautyShop {
    ArrayList<Cosmetic> items = new ArrayList<>();
    void add(Cosmetic cosmetic) {
        cosmetic.discount();
        items.add(cosmetic);
    }
    void showAll() {
        System.out.println("All cosmetics:");
        for (Cosmetic cosmetic : items) {
            System.out.println(cosmetic);
        }
    }
    void filterBrand(String brand) {
        System.out.println("Brand: " + brand);
        for (Cosmetic cosmetic : items) {
            if (cosmetic.brand.equalsIgnoreCase(brand)) {
                System.out.println(cosmetic);
            }
        }
    }
    void filterCategory(String category) {
        System.out.println("Category: " + category);
        for (Cosmetic cosmetic : items) {
            if (cosmetic.category.equalsIgnoreCase(category)) {
                System.out.println(cosmetic);
            }
        }
    }
}

public class Mainn {
    public static void main(String[] args) {
        BeautyShop shop = new BeautyShop();

        shop.add(new Cream("Hydra", "Loreal", 1500, "Cream"));
        shop.add(new Lipstick("RedVelvet", "Maybelline", 850, "Lipstick"));
        shop.add(new Perfume("No5", "Chanel", 2000, "Perfume"));
        shop.showAll();
        System.out.println();
        shop.filterBrand("Chanel");
        System.out.println();
        shop.filterCategory("Lipstick");
    }
}
