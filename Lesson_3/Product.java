public class Product {
    private String name;
    private String productionDate;
    private String manufacturer;
    private String originCountry;
    private  int price;
    private boolean buyerReservationStatus;
    public Product (String name, String productionDate, String manufacturer, String originCountry, int price, boolean buyerReservationStatus) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.originCountry = originCountry;
        this.price = price;
        this.buyerReservationStatus = buyerReservationStatus;
    }
    public void info (){
        System.out.println("Название продукта: " + name + ";\n" +
                "Дата производства: " + productionDate + ";\n" +
                "Производитель: " + manufacturer + ";\n" +
                "Страна происхождения: " + originCountry + ";\n" +
                "Цена: " + price + ";\n" +
                "Состояние бронирования покупателем: " + buyerReservationStatus + ";");}
    public static void product() {
    Product product = new Product("Samsung S26 Ultra", "20261015", "Самсунг", "Южная Корея", 500, true);
        product.info();
    }

    public static void productArray() {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("iPhone 16 Pro Max", "20.09.2024", "Apple Inc.", "China", 5399, false);
        productsArray[1] = new Product("Xiaomi 15 Ultra", "27.02.2025", "Xiaomi Corp.", "China", 4499, true);
        productsArray[2] = new Product("Google Pixel 9 Pro", "22.08.2024", "Google LLC", "Vietnam", 3890, false);
        productsArray[3] = new Product("Honor Magic 7 Pro", "08.11.2024", "Honor Device", "China", 3699, false);
        productsArray[4] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
        for (Product item : productsArray) {
            item.info();
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("1. ");
        product();

        System.out.println("\n2. ");
        productArray();
    }
}