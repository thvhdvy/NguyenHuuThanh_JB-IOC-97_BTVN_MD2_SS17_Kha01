package kha01_quanlyphim;

import java.time.LocalDate;
import java.util.List;

public class MovieManagement {
    MovieDAO movieDAO = new MovieDAO();

    public void addMovie(String title, String director, int year) {
        if (title.isBlank()) {
            System.err.println("Ten phim khong duoc de trong!");
            return;
        }

        if (director.isBlank()) {
            System.err.println("Ten dao dien khong duoc de trong!");
            return;
        }

        if (year < 1900 || year > LocalDate.now().getYear()) {
            System.err.println("Nam san xuat khong hop le!");
            return;
        }

        Movie movie = new Movie(0, title, director, year);
        movieDAO.addMovie(movie);
    }

    public List<Movie> listMovies()
    {
        return this.movieDAO.listMovies();
    }

    public void updateMovie(int update_id, String title, String director, int year) {
        if (title.isBlank()) {
            System.err.println("Ten phim khong duoc de trong!");
            return;
        }
        if (director.isBlank()) {
            System.err.println("Ten dao dien khong duoc de trong!");
            return;
        }
        if (year < 1900 || year > LocalDate.now().getYear()) {
            System.err.println("Nam san xuat khong hop le!");
            return;
        }
        movieDAO.updateMovie(update_id, title, director, year);
    }
    public void deleteMovie(int delete_id) {
        movieDAO.deleteMovie(delete_id);
    }
}
