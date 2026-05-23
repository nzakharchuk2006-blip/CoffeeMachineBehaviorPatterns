package state;

// Тестовий клас для демонстрації зміни станів кава-машини.
public class Main {

    public static void main(String[] args) {

        CoffeeMachine machine = new CoffeeMachine(2);

        System.out.println(machine);

        machine.orderDrink("Espresso");
        System.out.println(machine);

        machine.orderDrink("Cappuccino");
        System.out.println(machine);

        machine.orderDrink("Latte");

        machine.refill(3);
        System.out.println(machine);
    }
}