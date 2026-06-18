import java.awt.List;

public class Game {

    public enum Winner { WHITE, BLACK, DRAW }
    public enum VictoryStatus { CHECKMATE, RESIGNATION, TIMEOUT, STALEMATE, OTHER }

    private final String gameId;
    private final boolean rated;
    private final int turns;
    private final VictoryStatus victoryStatus;
    private final Winner winner;
    private final TimeControl timeControl;
    private final String whitePlayerId;
    private final int whiteRating;
    private final String blackPlayerId;
    private final int blackRating;
    private final List<String> moves; // SAN tockens
    private final Opening opening;

    private Game(String gameId, boolean rated, int turns, VictoryStatus victoryStatus, Winner winner,
                 TimeControl timeControl, String whitePlayerId, int whiteRating,
                 String blackPlayerId, int blackRating, List<String> moves, Opening opening) {
        this.gameId = gameId;
        this.rated = rated;
        this.turns = turns;
        this.victoryStatus = victoryStatus;
        this.winner = winner;
        this.timeControl = timeControl;
        this.whitePlayerId = whitePlayerId;
        this.whiteRating = whiteRating;
        this.blackPlayerId = blackPlayerId;
        this.blackRating = blackRating;
        this.moves = List.copyOf(moves);
        this.opening = opening;
    }



}
