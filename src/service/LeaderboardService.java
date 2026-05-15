package service;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaderboardService {

    public static void saveScore(String username, String category, int score) {
        String sql = "INSERT INTO leaderboard (username, category, score) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, category);
            pst.setInt(3, score);
            pst.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Object[]> getLeaderboard() {
        List<Object[]> list = new ArrayList<>();

        String sql = "SELECT username, category, score, played_at FROM leaderboard ORDER BY score DESC, played_at ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getString("username"),
                        rs.getString("category"),
                        rs.getInt("score"),
                        rs.getTimestamp("played_at")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public static Object[] getUserStats(String username) {
        String sql = "SELECT COUNT(*) AS attempts, MAX(score) AS best_score, AVG(score) AS avg_score FROM leaderboard WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new Object[]{
                        rs.getInt("attempts"),
                        rs.getInt("best_score"),
                        rs.getDouble("avg_score")
                };
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new Object[]{0, 0, 0.0};
    }
}