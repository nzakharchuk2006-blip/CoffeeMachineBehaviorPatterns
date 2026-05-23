package state;

// Інтерфейс для всіх станів кава-машини.
public interface MachineState {

    void orderDrink(CoffeeMachine machine, String drinkName);

    void finishMaking(CoffeeMachine machine);

    void refill(CoffeeMachine machine, int portions);

    String getName();
}