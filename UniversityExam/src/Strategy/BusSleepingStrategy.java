package Strategy;

public class BusSleepingStrategy implements TravelStrategy {

    @Override
    public void arrive() {
        System.out.println("Пристига след спане в автобуса.");
    }
}