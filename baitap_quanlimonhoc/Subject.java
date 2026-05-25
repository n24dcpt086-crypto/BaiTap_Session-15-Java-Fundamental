package baitap_quanlimonhoc;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Subject {
    private String code;
    private String name;
    private int credits;
    private LocalDate startDate;

    public Subject(String code, String name, int credits, LocalDate startDate)
            throws InvalidCreditsException {
        this.code = code;
        this.name = name;
        setCredits(credits);
        this.startDate = startDate;
    }

    public String getCode() {

        return code;
    }

    public void setCode(String code) {

        this.code = code;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {

        return credits;
    }

    public void setCredits(int credits) throws InvalidCreditsException {
        if(credits < 0 || credits > 10) {
            throw new InvalidCreditsException("Số tín chỉ không hợp lệ!");
        }
        this.credits = credits;
    }

    public LocalDate getStartDate() {

        return startDate;
    }

    public void setStartDate(LocalDate startDate) {

        this.startDate = startDate;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return "Subject{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", credits=" + credits +
                ", startDate=" + startDate.format(formatter) +
                '}';
    }
}
