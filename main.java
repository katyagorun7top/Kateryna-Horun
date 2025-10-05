package main;

import phone.Phone; // імпортуємо клас Phone з пакету phone

public class main {
    public static void main(String[] args) {
        // Масив абонентів
        Phone[] phones = {
                new Phone(1, "Іванов", "Іван", "Іванович", 10001, 120, 0),
                new Phone(2, "Петренко", "Петро", "Петрович", 10002, 80, 50),
                new Phone(3, "Сидоренко", "Олег", "Ігорович", 10003, 200, 0),
                new Phone(4, "Коваленко", "Марія", "Іванівна", 10004, 60, 15),
                new Phone(5, "Гончар", "Анна", "Олександрівна", 10005, 30, 0)
        };

        System.out.println("a) Абоненти з міськими розмовами > 100 хв:");
        printLocalCallsMoreThan(phones, 100);

        System.out.println("\nb) Абоненти, які користувались міжміським зв'язком:");
        printWithLongDistanceCalls(phones);

        System.out.println("\nc) Абоненти з номером рахунку в діапазоні 10002–10004:");
        printAccountNumberInRange(phones, 10002, 10004);
    }

    // a) абоненти з міськими розмовами > заданого часу
    public static void printLocalCallsMoreThan(Phone[] phones, int minutes) {
        for (Phone p : phones) {
            if (p.getLocalCallTime() > minutes) {
                System.out.println(p);
            }
        }
    }

    // b) абоненти, які користувались міжміським зв'язком
    public static void printWithLongDistanceCalls(Phone[] phones) {
        for (Phone p : phones) {
            if (p.getLongDistanceTime() > 0) {
                System.out.println(p);
            }
        }
    }

    // c) абоненти з номером рахунку у діапазоні
    public static void printAccountNumberInRange(Phone[] phones, long min, long max) {
        for (Phone p : phones) {
            if (p.getAccountNumber() >= min && p.getAccountNumber() <= max) {
                System.out.println(p);
            }
        }
    }
}