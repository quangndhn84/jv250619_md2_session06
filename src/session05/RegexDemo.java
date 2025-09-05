package session05;

import java.util.Scanner;
import java.util.regex.Pattern;

public class RegexDemo {
    public static void main(String[] args) {
        /*
         *  Nhap vao ma sinh vien gom 5 ky tu:
         * - 2 ky tu dau la SV
         * - Ky tu thu 3 la C (CNTT) hoac Q (QTKD)
         * - 2 ky tu cuoi la so
         * */
        //Bieu thuc chinh quy cho ma sinh vien
        Scanner scanner = new Scanner(System.in);
        String studentIdRegex = "SV[CQ]\\d{2}]";
        String studentId;
        do {
            System.out.println("Nhap vao ma sinh vien:");
            studentId = scanner.nextLine();
            if (Pattern.matches(studentIdRegex, studentId)) {
                break;
            }
            System.err.println("Ma sinh vien khong dung dinh dang, vui long nhap lai");
        } while (true);
        System.out.println("Ma sinh vien vua nhap la: " + studentId);
    }
}
