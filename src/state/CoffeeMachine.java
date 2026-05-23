package state;

// Контекст, поведінка якого залежить від поточного стану.
public class CoffeeMachine {

    private int drinksCount;
    private String currentDrink;
    private MachineState state;

    public CoffeeMachine(int drinksCount) {
        this.drinksCount = drinksCount;
        this.currentDrink = "-";

        if (drinksCount > 0) {
            this.state = new ReadyState();
        } else {
            this.state = new NeedRefillState();
        }
    }

    public int getDrinksCount() {
        return drinksCount;
    }

    public void setDrinksCount(int drinksCount) {
        this.drinksCount = drinksCount;
    }

    public String getCurrentDrink() {
        return currentDrink;
    }

    public void setCurrentDrink(String currentDrink) {
        this.currentDrink = currentDrink;
    }

    public MachineState getState() {
        return state;
    }

    public void setState(MachineState state) {
        this.state = state;
    }

    public void decreaseDrinkCount() {
        this.drinksCount--;
    }

    public void addDrinks(int portions) {
        this.drinksCount += portions;
    }

    public void orderDrink(String drinkName) {
        state.orderDrink(this, drinkName);
    }

    public void finishMaking() {
        state.finishMaking(this);
    }

    public void refill(int portions) {
        state.refill(this, portions);
    }

    @Override
    public String toString() {
        return "CoffeeMachine{" +
                "drinksCount=" + drinksCount +
                ", currentDrink='" + currentDrink + '\'' +
                ", state=" + state.getName() +
                '}';
    }
}