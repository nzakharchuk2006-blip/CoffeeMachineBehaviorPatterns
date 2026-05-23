package state;

// Стан, коли кава-машина готова приймати замовлення.
public class ReadyState implements MachineState {

    @Override
    public void orderDrink(CoffeeMachine machine, String drinkName) {
        if (machine.getDrinksCount() <= 0) {
            machine.setState(new NeedRefillState());
            System.out.println("Неможливо приготувати " + drinkName +
                    ". Потрібно поповнити кава-машину.");
            return;
        }

        machine.setCurrentDrink(drinkName);
        System.out.println("Замовлення прийнято: " + drinkName);
        machine.setState(new MakingCoffeeState());
        machine.finishMaking();
    }

    @Override
    public void finishMaking(CoffeeMachine machine) {
        System.out.println("Кава-машина готова до нового замовлення.");
    }

    @Override
    public void refill(CoffeeMachine machine, int portions) {
        machine.addDrinks(portions);
        System.out.println("Кава-машину поповнено на " + portions + " порції.");
    }

    @Override
    public String getName() {
        return "ready";
    }
}