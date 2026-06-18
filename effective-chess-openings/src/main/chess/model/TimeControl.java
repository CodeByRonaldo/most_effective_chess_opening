// inside the game database that I'm using, "increment_code" field is read like 10+5, which means 10 minutes plus 5 seconds increment per move.
//  unlike lichess, which uses 600+6.
// so I have to parse the number before the "+" as minutes and convert it to seconds, and then add the increment seconds to get the total time control in seconds.

public class TimeControl {
    private final String label;
    private final int minSeconds;
    private final int maxSeconds;

    

    private TimeControl(String label, int minSeconds, int maxSeconds) {
        this.label = label;
        this.minSeconds = minSeconds;
        this.maxSeconds = maxSeconds;
    }

    public static TimeControl parse(String timeControl) {
        String[] parts = timeControl.split("\\+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid time control format (10+15): " + timeControl);
        }
        int minutes = Integer.parseInt(parts[0].trim());
        int incrementSeconds = Integer.parseInt(parts[1].trim());
        int totalSeconds = minutes * 60 + incrementSeconds;
        return new TimeControl(timeControl, totalSeconds, totalSeconds);
    }

    public String getLabel() {
        return label;
    }

    public int getMinSeconds() {
        return minSeconds;
    }

    public int getMaxSeconds() {
        return maxSeconds;
    }
}
