import java.util.Scanner;

// Клас, що описує товар на складі
class Product {
    int id;
    String name;
    String model;
    int quantity;
    String manufacturer;
    double price;
    String date;

    // Конструктор для швидкого створення об'єктів
    public Product(int id, String name, String model, int quantity, String manufacturer, double price, String date) {
        this.id = id;
        this.name = name;
        this.model = model;
        this.quantity = quantity;
        this.manufacturer = manufacturer;
        this.price = price;
        this.date = date;
    }

    // Метод для виведення даних про товар у вигляді рядка таблиці
    public void printRow() {
        System.out.printf("%-5d | %-15s | %-10s | %-8d | %-15s | %-8.2f | %-10s\n",
                id, name, model, quantity, manufacturer, price, date);
    }
}

public class Lab3 {
    
    // Завдання 1: Отримати список товарiв заданої фiрми виробника
    public static void searchByManufacturer(Product[] products, String manufacturer) {
        boolean found = false;
        System.out.println("\nРезультат пошуку за фiрмою '" + manufacturer + "':");
        printHeader();
        for (Product p : products) {
            if (p.manufacturer.equalsIgnoreCase(manufacturer)) {
                p.printRow();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Товарiв цiєї фiрми не знайдено.");
        }
    }

    // Завдання 2: Отримати список фiрм виробникiв, цiни та кiлькiсть заданого товару
    public static void searchByName(Product[] products, String name) {
        boolean found = false;
        System.out.println("\nIнформацiя про товар '" + name + "':");
        System.out.printf("%-15s | %-8s | %-8s\n", "Фiрма", "Цiна", "Кiлькiсть");
        System.out.println("---------------------------------------");
        for (Product p : products) {
            if (p.name.equalsIgnoreCase(name)) {
                System.out.printf("%-15s | %-8.2f | %-8d\n", p.manufacturer, p.price, p.quantity);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Такого товару не знайдено.");
        }
    }

    // Допоміжний метод для друку шапки таблиці
    public static void printHeader() {
        System.out.printf("%-5s | %-15s | %-10s | %-8s | %-15s | %-8s | %-10s\n",
                "ID", "Назва", "Модель", "Кiльк.", "Фiрма", "Цiна", "Дата");
        System.out.println("--------------------------------------------------------------------------------------");
    }

    public static void main(String[] args) {
        System.out.println("Розробник: Ремiнний Олексiй, група Бст-F2-25-1-ПI, КАI\n");

        // Створюємо масив з 5 об'єктів (товарів) - назви англійською
        Product[] products = {
            new Product(1, "Notebook", "Gaming 3", 15, "Lenovo", 35000.50, "2023-10-12"),
            new Product(2, "Notebook", "Victus", 10, "HP", 32000.00, "2023-11-05"),
            new Product(3, "Mouse", "G102", 50, "Logitech", 1200.00, "2024-01-20"),
            new Product(4, "Keyboard", "Alloy", 20, "HyperX", 3500.00, "2023-08-15"),
            new Product(5, "Notebook", "Legion", 5, "Lenovo", 55000.00, "2024-02-10")
        };

        // Виводимо початкову таблицю на екран
        System.out.println("--- БАЗА ТОВАРIВ НА СКЛАДI ---");
        printHeader();
        for (Product p : products) {
            p.printRow();
        }

        Scanner scanner = new Scanner(System.in);
        
        // Безкінечний цикл для меню, з якого можна вийти, натиснувши 0
        while (true) {
            System.out.println("\nОберiть дiю:");
            System.out.println("1 - Знайти товари за фiрмою");
            System.out.println("2 - Знайти iнформацiю за назвою товару");
            System.out.println("0 - Вийти з програми");
            System.out.print("Ваш вибiр: ");

            try {
                // Зчитуємо рядок і намагаємося перетворити його на число.
                int choice = Integer.parseInt(scanner.nextLine()); 

                if (choice == 0) {
                    System.out.println("Вихiд...");
                    break; // Зупиняємо цикл
                } else if (choice == 1) {
                    System.out.print("Введiть назву фiрми (наприклад, Lenovo): ");
                    String manuf = scanner.nextLine();
                    searchByManufacturer(products, manuf);
                } else if (choice == 2) {
                    System.out.print("Введiть назву товару (наприклад, Mouse): ");
                    String name = scanner.nextLine();
                    searchByName(products, name);
                } else {
                    System.out.println("Немає такого варiанту, спробуйте ще раз.");
                }

            } catch (NumberFormatException e) {
                // Обробка виключення (помилки введення)
                System.out.println("Помилка введення! Будь ласка, введiть число (0, 1 або 2), а не текст.");
            }
        }
        scanner.close();
    }
}