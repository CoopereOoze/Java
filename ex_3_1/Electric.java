package ex_3_1;

public interface Electric {
    double getBatteryLevel();
    double getRangeKm();
    void charge(double hours);
}