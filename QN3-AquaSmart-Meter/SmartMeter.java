public class SmartMeter {

    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double creditBalance) {

        this.meterId = meterId;
        this.creditBalance = creditBalance;
        valveOpen = true;

    }

    public double loadToken(double amount) {

        creditBalance += amount;

        valveOpen = true;

        return creditBalance;

    }

    public boolean recordConsumption(double litres) {

        double cost = litres * 50;

        if (!valveOpen)

            return false;

        if (creditBalance >= cost) {

            creditBalance -= cost;

            if (creditBalance <= 0) {

                creditBalance = 0;

                valveOpen = false;

            }

            return true;

        }

        creditBalance = 0;

        valveOpen = false;

        return false;

    }

    public double getCreditBalance() {

        return creditBalance;

    }

    public boolean isValveOpen() {

        return valveOpen;

    }

}