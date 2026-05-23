package state;

// Стан, коли кава-машина готує напій.
public class MakingCoffeeState implements MachineState {

    @Override
    public void orderDrink(CoffeeMachine machine, String drinkName) {
        System.out.println("Кава-машина вже готує напій. Нове замовлення неможливе.");
    }

    @Override
    public void finishMaking(CoffeeMachine machine) {
        System.out.println("Кава готується: " + machine.getCurrentDrink());

        machine.decreaseDrinkCount();

        System.out.println("Напій " + machine.getCurrentDrink() + " готовий.");

        machine.setCurrentDrink("-");

        if (machine.getDrinksCount() <= 0) {
            machine.setState(new NeedRefillState());
        } else {
            machine.setState(new ReadyState());
        }
    }

    @Override
    public void refill(CoffeeMachine machine, int portions) {
        System.out.println("Неможливо поповнити машину під час приготування напою.");
    }

    @Override
    public String getName() {
        return "making coffee";
    }
}