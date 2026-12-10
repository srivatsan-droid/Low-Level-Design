package OOPS.Exercises;

import java.util.*;

class TemperatureSensor {
    // Add private storage for accepted readings.
    // getReadings must return a copy, not this internal collection.
    private final List<Integer> readings = new ArrayList<>();
    public TemperatureSensor() {
    }

    public boolean addReading(int value) {
        if(value < -50 || value > 150) {
            return false;
        }
        readings.add(value);
        return true;
    }

    public int getReadingCount() {
        return readings.size();
    }

    public double getAverage() {
        if(readings.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for(int reading : readings) {
            sum += reading;
        }
        return sum /readings.size();
    }

    public int[] getReadings() {
        int copy[] = new int[readings.size()];
        for(int i = 0;i < readings.size();i++) {
            copy[i] = readings.get(i);
        }
        return copy;
    }
}

public class TemperatureMain {
    public static void main(String[] args) {
        TemperatureSensor main = new TemperatureSensor();
        boolean ans = main.addReading(122);
        int ans1 = main.getReadingCount();
        double res = main.getAverage();
        int[] new1 = main.getReadings();
        System.out.println(ans);
        System.out.println(ans1);
        System.out.println(res);
        System.out.println(Arrays.toString(new1));
    }
}
