public enum EloBand {
    // Each band line is defined by the constructor below, which takes a label, a minimum Elo, and a maximum Elo.
    // The label is used for display purposes, while the min and max Elo values define the range of the band.

    // U = Under, B = Between
    U500("<500", 0, 499),
    B500_1000("500-999", 500, 999),
    B1000_1500("1000-1499", 1000, 1499),
    B1500_2000("1500-1999", 1500, 1999),
    B2000_2500("2000-2499", 2000, 2499),
    B2500_3000("2500-2999", 2500, 2999),
    B3000_3500("3000-3499", 3000, 3499),
    B3500_4000("3500-3999", 3500, 3999);
    // 2900 is the highest Elo achieved by a human player, which is Magnus Carlsen's peak rating of 2882.
    // maxElo for the last band is set to the highest a chess bot can achieve, which is estimated to be around 3650-4000.
    // I conclude to set it at 4000.

    private final String label;
    private final int minElo;
    private final int maxElo;

    EloBand(String label, int minElo, int maxElo) {
        this.label = label;
        this.minElo = minElo;
        this.maxElo = maxElo;
    }
}


