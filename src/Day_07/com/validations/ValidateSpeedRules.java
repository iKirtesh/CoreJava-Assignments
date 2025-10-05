package Day_07.com.validations;

import Day_07.com.exceptions.SpeedOutOfRangeException;

public class ValidateSpeedRules {
    public static final int MIN_SPEED;
    public static final int MAX_SPEED;
    
    static {
        MIN_SPEED = 30;
        MAX_SPEED = 80;
    }
    
    public static void validateSpeed(int speed) throws SpeedOutOfRangeException {
        if (speed < MIN_SPEED) {
            throw new SpeedOutOfRangeException("Speed is too low! Minimum speed should be " + MIN_SPEED + " km/h.");
        }
        if (speed > MAX_SPEED) {
            throw new SpeedOutOfRangeException("Speed is too high! Maximum speed should be " + MAX_SPEED + " km/h.");
        }
        System.out.println("Speed is within the allowed range (" + MIN_SPEED + " - " + MAX_SPEED + " km/h).");
    }
}
