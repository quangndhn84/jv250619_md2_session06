package ex;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Execise02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fullName = "";
        String email = "";
        String phone = "";
        String password = "";
        do {
            System.out.println("***************QUAN LY NGUOI DUNG*****************");
            System.out.println("1. Nhap thong tin nguoi dung");
            System.out.println("2. Chuan hoa ho ten");
            System.out.println("3. Kiem tra email hop le");
            System.out.println("4. Kiem tra so dien thoai hop le");
            System.out.println("5. Kiem tra mat khau hop le");
            System.out.println("6. Thoat");
            System.out.print("Lua chon cua ban:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhap vao ho va ten nguoi dung:");
                    fullName = scanner.nextLine();
                    System.out.println("Nhap vao email nguoi dung:");
                    email = scanner.nextLine();
                    System.out.println("Nhap vao so dien thoai nguoi dung:");
                    phone = scanner.nextLine();
                    System.out.println("Nhap vao mat khau nguoi dung:");
                    password = scanner.nextLine();
                    break;
                case 2:
                    /*
                     * Chuan hoa ho va ten:
                     * - Moi tu cach nhau 1 space
                     * - Ky tu dau tien moi tu duoc viet hoa, cac ky tu sau viet thuong
                     * - Khong co khoang trang 2 dau
                     * - VD:              ngUYEn      dUy     qUAng
                     * - Sau khi chuan hoa: Nguyen Duy Quang
                     * */
                    //B1. Xoa khoang trang 2 dau (trim), moi tu cach nhau 1 khoang trang (replace all)
                    String fullNameSpace = fullName.trim().replaceAll("\\s+", " ");
                    //B2. Cat chuoi thanh mang gom cac phan tu la cac tu --> mang 3 phan tu {"ngUYEn","dUy","qUAng"}
                    String[] arrStr = fullNameSpace.split(" ");
                    //B3: Duyet tung phan tu, chuan hoa tung phan tu, noi cac phan tu da duoc chuan hoa
                    String fullNameStandard = "";
                    for (int i = 0; i < arrStr.length; i++) {
                        fullNameStandard += Character.toUpperCase(arrStr[i].charAt(0)) + arrStr[i].substring(1).toLowerCase() + " ";
                    }
                    System.out.println("Chuoi sau khi chuan hoa: " + fullNameStandard.trim());
                    break;
                case 3:
                    //Email hop le: quangnd@rikkeisoft.com
                    String emailRegex1 = "\\w{6,}@\\w{3,}\\.[a-z0-9]{2,3}";
                    String emailRegex2 = "\\w{6,}@\\w{3,}\\.[a-z0-9]{2,3}\\.[a-z0-9]{2}";
                    if (Pattern.matches(emailRegex1, email) || Pattern.matches(emailRegex2, email)) {
                        System.out.println("Email hop le");
                    } else {
                        System.err.println("Email khong hop le");
                    }
                    break;
                case 4:
                    //Phone la so dien thoai di dong viet nam: 090 | 091 | 098 - 7 ky tu so
                    String phoneRegex = "(090|091|098)[\\d]{7}";
                    if (Pattern.matches(phoneRegex, phone)) {
                        System.out.println("So dien thoai hop le");
                    } else {
                        System.err.println("So dien thoai khong hop le");
                    }
                    break;
                case 5:
                    /*
                     * Kiem tra mat khau hop le: Mat khau manh
                     * - Gom cac ky tu anphaB viet thuong, viet hoa, ky tu so, ky tu dac biet
                     * - Co toi thieu 8 ky tu
                     * */
                    String passwordStrongRegex = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()])[a-zA-Z0-9!@#$%^&*()]{8,}";
                    if (Pattern.matches(passwordStrongRegex, password)) {
                        System.out.println("Mat khau hop le");
                    } else {
                        System.err.println("Mat khau khong hop le");
                    }
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.err.println("Vui long nhap tu 1-6");
            }
        } while (true);
    }
}
