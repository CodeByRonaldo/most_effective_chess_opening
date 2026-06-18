// inside the game database that I'm using, "increment_code" field is read like 10+5, which means 10 minutes plus 5 seconds increment per move.
//  unlike lichess, which uses 600+6.
// so I have to parse the number before the "+" as minutes and convert it to seconds, and then add the increment seconds to get the total time control in seconds.

public class TimeControl {
    private final String label;
    private final int minSeconds;
    private final int maxSeconds;

    public TimeControl(String label, int minSeconds, int maxSeconds) {
        this.label = label;
        this.minSeconds = minSeconds;
        this.maxSeconds = maxSeconds;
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
