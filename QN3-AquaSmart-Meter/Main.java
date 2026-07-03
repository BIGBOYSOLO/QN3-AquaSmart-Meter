public class Main {

    public static void main(String[] args) {

        SmartMeter meter = new SmartMeter("M001",1000);

        meter.recordConsumption(10);

        System.out.println("Balance = "
                + meter.getCreditBalance());

        System.out.println("Valve Open = "
                + meter.isValveOpen());

        meter.loadToken(500);

        System.out.println();

        System.out.println("Balance = "
                + meter.getCreditBalance());

        System.out.println("Valve Open = "
                + meter.isValveOpen());

    }

}