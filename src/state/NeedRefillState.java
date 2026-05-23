package state;

// Стан, коли кава-машина потребує поповнення.
public class NeedRefillState implements MachineState {

    @Override
    public void orderDrink(CoffeeMachine machine, String drinkName) {
        System.out.println("Неможливо приготувати " + drinkName +
                ". Потрібно поповнити кава-машину.");
    }

    @Override
    public void finishMaking(CoffeeMachine machine) {
        System.out.println("Кава-машина не може готувати напій, бо потрібне поповнення.");
    }

    @Override
    public void refill(CoffeeMachine machine, int portions) {
        machine.addDrinks(portions);
        System.out.println("Адміністратор поповнив кава-машину на " + portions + " порції.");

        if (machine.getDrinksCount() > 0) {
            machine.setState(new ReadyState());
        }
    }

    @Override
    public String getName() {
        return "need refill";
    }
}