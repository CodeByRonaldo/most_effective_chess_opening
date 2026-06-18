public class Opening {
    private final String name;
    private final String eco;
    private final int ply;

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

    public String getVolume() {
        return eco.substring(0, 1);
    }

    
}
