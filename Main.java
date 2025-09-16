import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Создаем нашу кастомную мапу для хранения цен доставки
        DeliveryServiceMap<Address, Integer> costPerAddress = new DeliveryServiceMap<>();

        // Заполняем мапу адресами и ценами доставки за 1 кг
        costPerAddress.put(new Address("Россия", "Москва"), 200);
        costPerAddress.put(new Address("Россия", "Казань"), 200);
        costPerAddress.put(new Address("Россия", "Новосибирск"), 500);
        costPerAddress.put(new Address("Германия", "Берлин"), 300);
        costPerAddress.put(new Address("Белорусия", "Минск"), 250);

        Scanner scanner = new Scanner(System.in);
        int totalCost = 0;
        Set<String> uniqueCountries = new HashSet<>();

        System.out.println("Сервис доставки товаров");
        System.out.println("Введите 'end' для завершения программы");

        while (true) {
            System.out.println("\nЗаполнение нового заказа.");
            System.out.print("Введите страну: ");
            String country = scanner.nextLine();

            if (country.equalsIgnoreCase("end")) {
                break;
            }

            System.out.print("Введите город: ");
            String city = scanner.nextLine();

            if (city.equalsIgnoreCase("end")) {
                break;
            }

            System.out.print("Введите вес (кг): ");
            String weightInput = scanner.nextLine();

            if (weightInput.equalsIgnoreCase("end")) {
                break;
            }

            try {
                int weight = Integer.parseInt(weightInput);
                if (weight <= 0) {
                    System.out.println("Вес должен быть положительным числом!");
                    continue;
                }

                Address address = new Address(country, city);
                Integer costPerKg = costPerAddress.get(address);

                if (costPerKg == null) {
                    System.out.println("Доставки по этому адресу нет");
                } else {
                    int deliveryCost = costPerKg * weight;
                    totalCost += deliveryCost;
                    uniqueCountries.add(country);

                    System.out.println("Стоимость доставки составит: " + deliveryCost + " руб.");
                    System.out.println("Общая стоимость всех доставок: " + totalCost + " руб.");
                    System.out.println("Уникальных стран доставки: " + uniqueCountries.size());
                }

            } catch (NumberFormatException e) {
                System.out.println("Некорректный формат веса! Введите целое число.");
            }
        }

        System.out.println("\nПрограмма завершена.");
        System.out.println("Итоговая стоимость всех доставок: " + totalCost + " руб.");
        System.out.println("Всего уникальных стран доставки: " + uniqueCountries.size());
        scanner.close();
    }
}
