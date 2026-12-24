// Файл: Park.java
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Park {
    private String name;
    private String address;
    private List<Attraction> attractions = new ArrayList<>();

    public Park(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addAttraction(String title, LocalTime openTime, LocalTime closeTime, BigDecimal price) {
        attractions.add(new Attraction(title, openTime, closeTime, price));
    }

    public void printParkInfo() {
        System.out.println("Парк: " + name + " (" + address + ")");
        for (Attraction a : attractions) {
            System.out.println(" - " + a);
        }
    }

    public class Attraction {
        private String title;
        private LocalTime openTime;
        private LocalTime closeTime;
        private BigDecimal price;

        public Attraction(String title, LocalTime openTime, LocalTime closeTime, BigDecimal price) {
            this.title = title;
            this.openTime = openTime;
            this.closeTime = closeTime;
            this.price = price;
        }

        @Override
        public String toString() {
            return String.format("%s | %s - %s | %s BYN", title, openTime, closeTime, price);
        }
    }

    public static void main(String[] args) {
        Park centralPark = new Park("Центральный детский парк", "Минск, ул. Фрунзе, 2");
        centralPark.addAttraction("Колесо обозрения", LocalTime.of(10, 0), LocalTime.of(21, 0), new BigDecimal("8.50"));
        centralPark.printParkInfo();
    }
}
