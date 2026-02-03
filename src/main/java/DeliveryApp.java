import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static Scanner scanner = new Scanner(System.in);

    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackables = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(100);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(60);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(80);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt();

            if (choice == 1) {
                addParcel();
            } else if (choice == 2) {
                sendParcels();
            } else if (choice == 3) {
                calculateCosts();
            } else if (choice == 4) {
                reportTracking();
            } else if (choice == 0) {
                running = false;
            } else {
                System.out.println("Неверный выбор");
            }
        }
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Трекинг");
        System.out.println("0 — Выход");
    }

    private static void addParcel() {
        System.out.println("Тип посылки:");
        System.out.println("1 — стандартная");
        System.out.println("2 — хрупкая");
        System.out.println("3 — скоропортящаяся");

        int type = readInt();
        if (type < 1 || type > 3) {
            System.out.println("Неверный тип");
            return;
        }

        System.out.print("Описание: ");
        String description = scanner.nextLine();
        if (description.isEmpty()) {
            System.out.println("Описание не может быть пустым");
            return;
        }

        System.out.print("Вес: ");
        int weight = readInt();
        if (weight <= 0) {
            System.out.println("Вес должен быть > 0");
            return;
        }

        System.out.print("Адрес доставки: ");
        String address = scanner.nextLine();
        if (address.isEmpty()) {
            System.out.println("Адрес не может быть пустым");
            return;
        }

        System.out.print("День отправки (1-31): ");
        int sendDay = readInt();
        if (sendDay < 1 || sendDay > 31) {
            System.out.println("День должен быть 1..31");
            return;
        }

        if (type == 1) {
            StandardParcel p = new StandardParcel(description, weight, address, sendDay);
            allParcels.add(p);
            standardBox.addParcel(p);
        }

        if (type == 2) {
            FragileParcel p = new FragileParcel(description, weight, address, sendDay);
            allParcels.add(p);
            fragileBox.addParcel(p);
            trackables.add(p);
        }

        if (type == 3) {
            System.out.print("Срок хранения: ");
            int ttl = readInt();
            if (ttl <= 0) {
                System.out.println("Срок хранения должен быть > 0");
                return;
            }

            PerishableParcel p = new PerishableParcel(description, weight, address, sendDay, ttl);
            allParcels.add(p);
            perishableBox.addParcel(p);
        }
    }

    private static void sendParcels() {
        for (Parcel p : allParcels) {
            p.packageItem();
            p.deliver();
        }
    }

    private static void calculateCosts() {
        int total = 0;
        for (Parcel p : allParcels) {
            total += p.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость: " + total);
    }

    private static void reportTracking() {
        if (trackables.isEmpty()) {
            System.out.println("Нет хрупких посылок");
            return;
        }

        System.out.print("Новое местоположение: ");
        String location = scanner.nextLine();

        for (Trackable t : trackables) {
            t.reportStatus(location);
        }
    }

    private static int readInt() {
        return Integer.parseInt(scanner.nextLine());
    }
}
