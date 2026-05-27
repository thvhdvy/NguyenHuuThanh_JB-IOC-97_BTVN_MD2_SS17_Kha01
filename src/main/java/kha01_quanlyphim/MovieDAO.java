package kha01_quanlyphim;

import config.ConnectionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    public void addMovie(Movie movie) {

        try (
                Connection conn = ConnectionDB.openConnection();

                CallableStatement cstmt = conn.prepareCall("CALL add_movie(?, ?, ?)");
        ) {

            cstmt.setString(1, movie.getTitle());
            cstmt.setString(2, movie.getDirector());
            cstmt.setInt(3, movie.getYear());

            cstmt.execute();

            System.out.println("Them thanh cong");

        } catch (SQLException e) {
            System.err.println("Them phim that bai: " + e.getMessage());
        }
    }

    public List<Movie> listMovies() {
        List<Movie> movies = new ArrayList<>();
        try
        (
            Connection conn = ConnectionDB.openConnection();
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM list_movies()");
            ResultSet rs = stmt.executeQuery();
        )
        {
            while (rs.next()) {
                Movie movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setDirector(rs.getString("director"));
                movie.setYear(rs.getInt("year"));
                movies.add(movie);
            }

        }
        catch (SQLException ex) {
            System.err.println("Loi: " + ex.getMessage());
            ex.printStackTrace();
        }
        return movies;
    }

    public void updateMovie(int update_id, String title, String director, int year) {
        try(
            Connection conn = ConnectionDB.openConnection();
            CallableStatement cstmt = conn.prepareCall("CALL update_movie(?, ?, ?, ?)");
        )
        {
            cstmt.setInt(1, update_id);
            cstmt.setString(2, title);
            cstmt.setString(3, director);
            cstmt.setInt(4, year);
            cstmt.executeUpdate();
            System.out.println("Cap nhat thanh cong");
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("Cap nhat that bai: " + ex.getMessage());
        }
    }

    public void deleteMovie(int id) {
        try(
            Connection conn = ConnectionDB.openConnection();
            CallableStatement cstmt = conn.prepareCall("CALL delete_movie(?)");
        )
        {
            cstmt.setInt(1, id);
            cstmt.executeUpdate();
            System.out.println("Xoa thanh cong!");
        }
        catch (SQLException ex) {
            System.err.println("Loi: " + ex.getMessage());
            ex.printStackTrace();
            System.out.println("Xoa that bai");
        }
    }
}
