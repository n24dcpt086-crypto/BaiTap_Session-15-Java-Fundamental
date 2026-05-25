package baitap_quanliphim;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.time.format.DateTimeParseException;

public class InputHelper {
    private static Scanner sc = new Scanner(System.in);

    public static int inputInt(String message) {
        while (true) {
            try {
                System.out.println(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
    }
    public static String inputString(String message) {
        System.out.println(message);
        return sc.nextLine();
    }
    public static double inputDouble(String message) {
        while(true) {
            try{
                System.out.println(message);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số !");
            }
        }
    }
    public static LocalDate inputDate(String message) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        while (true) {
            try{
                System.out.println(message);
                return LocalDate.parse(sc.nextLine(), formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Sai định dạng dd-MM-yyyy!");
            }
        }
    }
}
