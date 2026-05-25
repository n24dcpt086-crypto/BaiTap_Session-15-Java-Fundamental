package baitap_quanlimonhoc;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;

public class SubjectManager< K extends Subject> {
    private ArrayList<K> subjects = new ArrayList<>();

    public void add(K subject) {
        subjects.add(subject);
        System.out.println("Đã thêm môn học thành công!");
    }

    public void display() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        subjects.forEach(System.out::println);
    }

    public void remove(String code) {
        boolean removed = subjects.removeIf(s -> s.getCode().equalsIgnoreCase(code));
        if (removed) {
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Không tìm thấy môn học!");
        }
    }

    public void searchByName(String name) {
        Optional<K> result = subjects.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst();
        if (result.isPresent()) {
            System.out.println(result.get());
        } else {
            System.out.println("Không có môn phù hợp!");
        }
    }
    public void filterCredits() {
        List<K> result = subjects.stream().filter(s -> s.getCredits() > 3).toList();
        if (result.isEmpty()) {
            System.out.println("Không có môn học phù hợp!");
        } else {
            result.forEach(System.out::println);
        }
    }
}
