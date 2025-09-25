public class Main {
    public static void main(String[] args) {

        int initialBalance = 250;
        int refillAmount = 1400;
        int bonus = 0;


        if (refillAmount > 1000) {
            bonus = refillAmount / 100;
        }

        int finalBalance = initialBalance + refillAmount + bonus;


        System.out.println("Начальный счёт: " + initialBalance + " руб.");
        System.out.println("Сумма пополнения: " + refillAmount + " руб.");
        System.out.println("Бонусные рубли: " + bonus);
        System.out.println("Итоговый счёт: " + finalBalance + " руб.");
    }
}