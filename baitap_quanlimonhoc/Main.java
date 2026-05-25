package baitap_quanlimonhoc;

import java.sql.SQLOutput;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        SubjectManager<Subject> manager = new SubjectManager<>();
        int choice;
        do{
            System.out.println("\n-----------MENU-------------");
            System.out.println("1. Thêm môn học: ");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm môn học theo tên");
            System.out.println("5. Lọc môn có tín chỉ > 3");
            System.out.println("0. Thoát");
            choice = InputHelper.inputInt("Nhập lựa chọn: ");
            switch ( choice) {
                case 1:
                    try {
                        String code = InputHelper.inputString("Nhập code: ");
                        String name = InputHelper.inputString("Nhập tên môn: ");
                        int credits = InputHelper.inputInt("Nhập tín chỉ: ");
                        LocalDate startDate = InputHelper.inputDate("Nhập ngày(dd-MM-yyyy): ");
                        Subject subject = new Subject(code, name ,credits, startDate);
                        subject.setName(name);
                        subject.setCode(code);
                        subject.setCredits(credits);
                        subject.setStartDate(startDate);
                        manager.add(subject);
                    } catch(InvalidCreditsException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                case 2:
                    manager.display();
                    break;
                case 3:
                    String removeCode = InputHelper.inputString("Nhập code cần xóa: ");
                    manager.remove(removeCode);
                    break;
                case 4:
                    String searchName = InputHelper.inputString("Nhập tên cần tìm: ");
                    manager.searchByName(searchName);
                    break;
                case 5:
                    manager.filterCredits();
                    break;
                case 0 :
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn khoong hợp lệ!");
            }
        } while (choice != 0);
    }
}
