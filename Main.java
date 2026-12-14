public class Main {
    public static void main(String[] args) {
        Delivery delivery = new Delivery();

        Parcel p1 = new Parcel("TR-001", "Москва", 1500, 30000, false);
        Parcel p2 = new Parcel("TR-002", "Санкт-Петербург", 800, 25000, true);
        Parcel p3 = new Parcel("TR-003", "Москва", 3200, 50000, false);
        Parcel p4 = new Parcel("TR-004", "Казань", 500, 15000, false);
        Parcel p5 = new Parcel("TR-005", "Москва", 2100, 40000, false);

        delivery.add(p1);
        delivery.add(p2);
        delivery.add(p3);
        delivery.add(p4);
        delivery.add(p5);

        System.out.println("все посылки:");
        for (Parcel p : delivery.getAll()) {
            System.out.println(p);
        }

        System.out.println("\nпоиск TR-003:");
        System.out.println(delivery.findByTrackNumber("TR-003").orElse(null));

        System.out.println("\nудаление TR-002: " + delivery.remove("TR-002"));
        System.out.println("Удаление TR-999: " + delivery.remove("TR-999"));

        System.out.println("\nнедоставленные в Москву (от тяжёлых к лёгким):");
        System.out.println(delivery.undeliveredTo("Москва"));

        System.out.println("\nгруппировка по городам:");
        delivery.groupByCity().forEach((city, list) ->
                System.out.println(city + " -> " + list));

        try {
            new Parcel("", "Москва", 1000, 10000, false);
        } catch (IllegalArgumentException e) {
            System.out.println("\nошибка данных:"  + e.getMessage());
        }

        try {
            delivery.add(new Parcel("TR-001", "Москва", 1000, 10000, false));
        } catch (IllegalArgumentException e) {
            System.out.println("ошибка добавления: " + e.getMessage());
        }
    }
}