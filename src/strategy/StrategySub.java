package strategy;

// Конкретна стратегія віднімання.
public class StrategySub implements Strategy {

    @Override
    public double execute(double a, double b) {
        return a - b;
    }
}