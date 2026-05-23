package strategy;

// Конкретна стратегія додавання.
public class StrategyAdd implements Strategy {

    @Override
    public double execute(double a, double b) {
        return a + b;
    }
}