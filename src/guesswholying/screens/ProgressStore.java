package guesswholying.screens;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

import guesswholying.model.PlayerScore;

/**
 * Saves and loads progress (unlocked levels, settings) and the leaderboard.
 * Files live in {@code ~/.guesswholying/} so the game works from any folder.
 */
public abstract class ProgressStore extends GameState {

    private static final Path DIR = Paths.get(System.getProperty("user.home"), ".guesswholying");
    private static final Path PROGRESS_FILE = DIR.resolve("progress.properties");
    private static final Path BOARD_FILE = Paths.get("leaderboard.csv").toAbsolutePath();   // the file inside the game folder

    /** When the game closes, commit and push the leaderboard if the folder is a Git clone. */
    static {
        Runtime.getRuntime().addShutdownHook(new Thread(ProgressStore::syncLeaderboard));
    }

    static void syncLeaderboard() {
        if (!Files.exists(BOARD_FILE) || !Files.exists(Paths.get(".git"))) return;
        if (git("add", "leaderboard.csv") != 0) return;
        if (git("diff", "--cached", "--quiet", "--", "leaderboard.csv") != 0
                && git("commit", "-m", "Update leaderboard", "--", "leaderboard.csv") != 0) return;
        if (git("pull", "--rebase", "--autostash", "-X", "theirs") != 0) return;
        if (git("push") == 0) System.out.println("Leaderboard synced to GitHub.");
    }

    private static int git(String... args) {
        List<String> command = new ArrayList<>();
        command.add("git");
        command.addAll(Arrays.asList(args));
        try {
            ProcessBuilder pb = new ProcessBuilder(command).inheritIO();
            pb.environment().put("GIT_TERMINAL_PROMPT", "0");
            return pb.start().waitFor();
        } catch (IOException e) {
            System.out.println("Could not run Git: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return -1;
    }
    private static final String LEVEL_PREFIX = "level.";

    /** Highest unlocked level for a detective name (new names start at level 1). */
    int levelFor(String name) { return Math.max(1, Math.min(100, playerLevels.getOrDefault(name, 1))); }

    @Override void loadProgress() {
        Properties p = new Properties();
        if (Files.exists(PROGRESS_FILE)) {
            try (Reader r = Files.newBufferedReader(PROGRESS_FILE, StandardCharsets.UTF_8)) { p.load(r); } catch (IOException ignored) { }
        }
        typewriter = Boolean.parseBoolean(p.getProperty("typewriter", "true"));
        playerName = p.getProperty("player", playerName);
        playerLevels.clear();
        for (String key : p.stringPropertyNames()) {
            if (!key.startsWith(LEVEL_PREFIX)) continue;
            try { playerLevels.put(key.substring(LEVEL_PREFIX.length()), Integer.parseInt(p.getProperty(key).trim())); } catch (NumberFormatException ignored) { }
        }
        maxUnlocked = levelFor(playerName);
        level = maxUnlocked;
    }

    @Override void saveProgress() {
        playerLevels.merge(playerName, maxUnlocked, Math::max);
        Properties p = new Properties();
        p.setProperty("typewriter", String.valueOf(typewriter));
        p.setProperty("player", playerName);
        playerLevels.forEach((name, lvl) -> p.setProperty(LEVEL_PREFIX + name, String.valueOf(lvl)));
        try {
            Files.createDirectories(DIR);
            try (Writer w = Files.newBufferedWriter(PROGRESS_FILE, StandardCharsets.UTF_8)) { p.store(w, "Guess Who's Lying - progress"); }
        } catch (IOException ignored) { }
    }

    @Override void loadLeaderboard() {
        leaderboard.clear();
        if (!Files.exists(BOARD_FILE)) return;
        try {
            for (String line : Files.readAllLines(BOARD_FILE, StandardCharsets.UTF_8)) {
                int b = line.lastIndexOf(','), a = line.lastIndexOf(',', b - 1);
                if (a < 1 || b < 0) continue;
                try { leaderboard.add(new PlayerScore(line.substring(0, a), Integer.parseInt(line.substring(a + 1, b).trim()), Integer.parseInt(line.substring(b + 1).trim()))); }
                catch (NumberFormatException ignored) { }
            }
        } catch (IOException ignored) { }
        sortLeaderboard();
    }

    /** One row per detective: keeps their best score and furthest level, then writes the file. */
    @Override void saveScore() {
        PlayerScore row = null;
        for (PlayerScore s : leaderboard) if (s.name.equals(playerName)) { row = s; break; }
        if (row == null) leaderboard.add(new PlayerScore(playerName, score, level));
        else { row.score = Math.max(row.score, score); row.level = Math.max(row.level, level); }
        sortLeaderboard();
        writeLeaderboard();
    }

    @Override void writeLeaderboard() {
        List<String> lines = new ArrayList<>();
        lines.add("Player,Score,LevelReached");
        for (PlayerScore s : leaderboard) lines.add(s.name + "," + s.score + "," + s.level);
        try { Files.createDirectories(DIR); Files.write(BOARD_FILE, lines, StandardCharsets.UTF_8); } catch (IOException ignored) { }
    }

    private void sortLeaderboard() {
        leaderboard.sort((x, y) -> y.score != x.score ? Integer.compare(y.score, x.score) : Integer.compare(y.level, x.level));
    }
}
