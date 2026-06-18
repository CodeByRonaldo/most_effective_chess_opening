import java.awt.List;

public class Game {

    public enum Winner { WHITE, BLACK, DRAW }
    public enum VictoryStatus { OUTOFTIME, RESIGN, MATE, DRAW }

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

    public int averageRating() {
        return (whiteRating + blackRating) / 2;
    }

    public EloBand getEloBand() {
        return EloBand.getBand(averageRating());
    }

    // in the future I will limit the gap in elo rating but because the data I'm using right now has some games with a huge gap in elo rating
    // which affects the usefulness of the resulting opening effectiveness stats.
    // Once it's connected to lichess's API, I will be able to filter out games with a huge gap in elo rating, and then I can remove this method.
    // 400 is my threshold for now.

    public String getGameId() {
        return gameId;
    }

    public boolean isRated() {
        return rated;
    }

    public int getTurns() {
        return turns;
    }

    public VictoryStatus getVictoryStatus() {
        return victoryStatus;
    }

    public Winner getWinner() {
        return winner;
    }

    public TimeControl getTimeControl() {
        return timeControl;
    }

    public String getWhitePlayerId() {
        return whitePlayerId;
    }

    public int getWhiteRating() {
        return whiteRating;
    }

    public String getBlackPlayerId() {
        return blackPlayerId;
    }

    public int getBlackRating() {
        return blackRating;
    }

    public List<String> getMoves() {
        return moves;
    }

    public Opening getOpening() {
        return opening;
    }
}

public static final class Builder {
    private String gameId;
    private boolean rated;
    private int turns;
    private VictoryStatus victoryStatus;
    private Winner winner;
    private TimeControl timeControl;
    private String whitePlayerId;
    private int whiteRating;
    private String blackPlayerId;
    private int blackRating;
    private List<String> moves;
    private Opening opening;

    public Builder setGameId(String gameId) {
        this.gameId = gameId;
        return this;
    }

    public Builder setRated(boolean rated) {
        this.rated = rated;
        return this;
    }

    public Builder setTurns(int turns) {
        this.turns = turns;
        return this;
    }

    public Builder setVictoryStatus(VictoryStatus victoryStatus) {
        this.victoryStatus = victoryStatus;
        return this;
    }

    public Builder setWinner(Winner winner) {
        this.winner = winner;
        return this;
    }

    public Builder setTimeControl(TimeControl timeControl) {
        this.timeControl = timeControl;
        return this;
    }

    public Builder setWhitePlayerId(String whitePlayerId) {
        this.whitePlayerId = whitePlayerId;
        return this;
    }

    public Builder setWhiteRating(int whiteRating) {
        this.whiteRating = whiteRating;
        return this;
    }

    public Builder setBlackPlayerId(String blackPlayerId) {
        this.blackPlayerId = blackPlayerId;
        return this;
    }

    public Builder setBlackRating(int blackRating) {
        this.blackRating = blackRating;
        return this;
    }

    public Builder setMoves(List<String> moves) {
        this.moves = moves;
        return this;
    }

    public Builder setOpening(Opening opening) {
        this.opening = opening;
        return this;
    }

    public Game build() {
        return new Game(this);
    }
}
