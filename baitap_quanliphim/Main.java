package baitap_quanliphim;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        MovieManager<Movie> manager = new MovieManager<>();
        int choice;
        do {
            Menu.showMenu();
            choice = InputHelper.inputInt("Nhập lựa chọn: ");
            switch (choice) {
                case 1:
                    String id = InputHelper.inputString("Nhập ID phim: ");
                    String title = InputHelper.inputString("Nhập tiêu đề phim: ");
                    String director = InputHelper.inputString("Nhập đạo diễn: ");
                    LocalDate releaseDate = InputHelper.inputDate("Nhập ngày phát hành (dd-MM-yyyy): ");
                    double rating = InputHelper.inputDouble("Nhập rating: ");
                    Movie newMovie = new Movie(id, title, director, releaseDate, rating);
                    manager.add(newMovie);
                    break;
                case 2:
                    String deleteId = InputHelper.inputString("Nhập ID cần xóa: ");
                    manager.delete(deleteId);
                    break;
                case 3:
                    String updateId = InputHelper.inputString("Nhập ID cần sửa: ");
                    String newTitle = InputHelper.inputString("Nhập tiêu đề mới: ");
                    String newDirector = InputHelper.inputString("Nhập đạo diễn mới: ");
                    LocalDate newDate = InputHelper.inputDate("Nhập ngày phát hành mới (dd-MM-yyyy): ");
                    double newRating = InputHelper.inputDouble("Nhập rating mới: ");
                    Movie updatedMovie = new Movie( updateId, newTitle, newDirector, newDate, newRating);
                    manager.update(updateId, updatedMovie);
                    break;
                case 4:
                    System.out.println("===== DANH SÁCH PHIM =====");
                    manager.display();
                    break;
                case 5:
                    String searchTitle = InputHelper.inputString("Nhập tiêu đề phim cần tìm: ");
                    manager.searchByTitle(searchTitle);
                    break;
                case 6:
                    double minRating = InputHelper.inputDouble("Nhập rating tối thiểu: ");
                    manager.filterByRating(minRating);
                    break;
                case 7:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 7);
    }
}