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
