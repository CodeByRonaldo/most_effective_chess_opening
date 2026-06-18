// inside the game database that I'm using, "increment_code" field is read like 10+5, which means 10 minutes plus 5 seconds increment per move.
//  unlike lichess, which uses 600+6.
// so I have to parse the number before the "+" as minutes and convert it to seconds, and then add the increment seconds to get the total time control in seconds.

public class TimeControl {
    private final String type;
    private final int baseSeconds;
    private final int incrementSeconds;

    public enum TimeControlType {
        ULTRABULLET, BULLET, BLITZ, RAPID, CLASSICAL
    }

    private TimeControl(String type, int baseSeconds, int incrementSeconds) {
        this.type = type;
        this.baseSeconds = baseSeconds;
        this.incrementSeconds = incrementSeconds;
    }

    public static TimeControl parse(String timeControl) {
        String[] parts = timeControl.split("\\+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid time control format (10+15): " + timeControl);
        }
        int minutes = Integer.parseInt(parts[0].trim());
        int incrementSeconds = Integer.parseInt(parts[1].trim());
        int baseSeconds = minutes * 60;
        return new TimeControl(getType(baseSeconds, incrementSeconds).name(), baseSeconds, incrementSeconds);
    }

    public static TimeControlType getType(int baseSeconds, int incrementSeconds) {
        int estimatedGameDuration = baseSeconds + (incrementSeconds * 40); // this is according to lichess's definitiion of time control types. https://lichess.org/faq#time-controls
        if (estimatedGameDuration <= 29) {
            return TimeControlType.ULTRABULLET;
        } else if (estimatedGameDuration <= 179) {
            return TimeControlType.BULLET;
        } else if (estimatedGameDuration <= 479) {
            return TimeControlType.BLITZ;
        } else if (estimatedGameDuration <= 1499) {
            return TimeControlType.RAPID;
        } else {
            return TimeControlType.CLASSICAL;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TimeControl tc)) return false;
        return baseSeconds == tc.baseSeconds &&
                incrementSeconds == tc.incrementSeconds;
    }

    @Override
    public int hashCode() {
        return Objects.hash(baseSeconds, incrementSeconds);
    }

    public String toString() {
        return String.format("%s: %d+%d", type, baseSeconds / 60, incrementSeconds);
        // displays something like "Blitz: 3+2"
    }
}
