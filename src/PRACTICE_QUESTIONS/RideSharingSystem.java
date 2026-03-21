package PRACTICE_QUESTIONS;
class RideBase {
    double baseFare;
    double distance;

    RideBase(double b, double d) {
        baseFare = b;
        distance = d;
    }

    double calculateFare() {
        return baseFare;
    }
}

class Mini extends RideBase {
    Mini(double b, double d) {
        super(b, d);
    }

    double calculateFare() {
        double charge = baseFare + (distance * 10);
        return charge;
    }
}

class Sedan extends RideBase {
    Sedan(double b, double d) {
        super(b, d);
    }

    double calculateFare() {
        double charge = baseFare + (distance * 12);
        return charge;
    }
}

class SUV extends RideBase {
    SUV(double b, double d) {
        super(b, d);
    }

    double calculateFare() {
        double charge = baseFare + (distance * 15);
        return charge;
    }
}
public class RideSharingSystem {
        public static void main(String[] args) {
            double b = 100;
            double d = 10;

            SUV s = new SUV(b, d);
            double fare = s.calculateFare();
            System.out.println("Final Fare: " + fare);

            Mini m = new Mini(b, d);
            System.out.println("Mini: " + m.calculateFare());

            Sedan sd = new Sedan(b, d);
            System.out.println("Sedan: " + sd.calculateFare());
        }
    }

