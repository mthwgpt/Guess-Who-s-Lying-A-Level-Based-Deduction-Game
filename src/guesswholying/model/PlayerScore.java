package guesswholying.model;

/** One leaderboard row. */
public class PlayerScore {
    public final String name;
    public int score, level;
    public PlayerScore(String name, int score, int level) { this.name = name; this.score = score; this.level = level; }
}
