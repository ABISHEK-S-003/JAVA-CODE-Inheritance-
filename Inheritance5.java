class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warranty;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warranty, String brand) {
        super(id, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    double finalPrice() {
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram, storage, battery;
    double discount;

    Smartphone(int id, String name, double price, int warranty,
               String brand, int ram, int storage, int battery,
               double discount) {
        super(id, name, price, warranty, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.discount = discount;
    }

    double finalPrice() {
        return super.finalPrice() - discount;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Final Price: " + finalPrice());
    }
}

class ShoppingDemo {
    public static void main(String[] args) {
        Smartphone s = new Smartphone(
            101, "Smartphone", 30000, 12,
            "Samsung", 8, 128, 5000, 2000);

        s.display();

        // Product provides the original price.
        // ElectronicProduct adds 18% GST.
        // Smartphone subtracts the exchange discount.
    }
}