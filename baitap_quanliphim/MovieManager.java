package baitap_quanliphim;

import java.util.ArrayList;

public class MovieManager<T extends Movie> {

    private ArrayList<T> movies = new ArrayList<>();
    public void add(T movie) {
        movies.add(movie);
        System.out.println("Phim đã được thêm thành công!");
    }
    public void display() {
        if (movies.isEmpty()) {
            System.out.println("Danh sách phim trống!");
            return;
        }
        System.out.println("Danh sách phim:");
        for (T movie : movies) {
            System.out.println(movie);
        }
    }
    public T findById(String id) {
        for (T movie : movies) {
            if (movie.getId().equalsIgnoreCase(id)) {
                return movie;
            }
        }
        return null;
    }
    public void delete(String id) {
        T movie = findById(id);
        if (movie == null) {
            System.out.println("Không tìm thấy id muốn xóa!");
            return;
        }
        movies.remove(movie);
        System.out.println("Phim đã được xóa thành công!");
    }
    public void update(String id, T newMovie) {
        T movie = findById(id);
        if (movie == null) {
            System.out.println("Không tìm thấy phim với id = " + id);
            return;
        }
        movie.setTitle(newMovie.getTitle());
        movie.setDirector(newMovie.getDirector());
        movie.setReleaseDate(newMovie.getReleaseDate());
        movie.setRating(newMovie.getRating());
        System.out.println("Đã cập nhật thành công!");
    }
    public void searchByTitle(String title) {
        boolean found = false;
        for (T movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                System.out.println("Phim tìm thấy: " + movie);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy phim!");
        }
    }
    public void filterByRating(double minRating) {
        boolean found = false;
        for (T movie : movies) {
            if (movie.getRating() >= minRating) {
                System.out.println(movie);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có phim phù hợp!");
        }
    }
}