class Product {
    private int id;
    private String name;
    private String category;
    private String brand;
    private double price;
    private int stock;

    public Product(int id, String name, String category, String brand, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }


    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }
    public int getstock() {
        return stock;
    }
    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', category='" + category +
                "', brand='" + brand + "', price=" + price + "stock= " + stock +"}";
    }
}