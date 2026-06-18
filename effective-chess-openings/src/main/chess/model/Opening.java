import java.util.Objects;

public class Opening {
    private final String name;
    private final String eco;
    private final int ply; // The number of half-moves (plies) in the opening.

    public Opening(String name, String eco, int ply) {
        this.name = name;
        this.eco = eco;
        this.ply = ply;
    }

    public String getName() {
        return name;
    }

    public String getEco() {
        return eco;
    }

    public int getPly() {
        return ply;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // shortcut
        if (!(o instanceof Opening op)) return false;
        return Objects.equals(name, op.name) &&
                Objects.equals(eco, op.eco);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, eco);
    }

    @Override
    public String toString() {
        return String.format("%s: %s", eco, name);
    }
    // Outputs something like: "D10: Slav Defense: Exchange Variation"
}
