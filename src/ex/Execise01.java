package ex;

import java.util.Scanner;

public class Execise01 {
    public static void main(String[] args) {
        //Khai bao va khoi tao bien currentIndex = 0, chi so phan tu nho nhat chua chua diem sinh vien
        int currentIndex = 0;
        Scanner scanner = new Scanner(System.in);
        //B1. Khai bao mang 1 chieu so thuc de luu tru diem sinh vien
        System.out.println("Nhap so sinh vien can quan ly:");
        int cntStudents = Integer.parseInt(scanner.nextLine());
        float[] scores = new float[cntStudents];
        //B2. In menu va thuc hien cac chuc nang theo menu
        do {
            System.out.println("*******************QUAN LY DIEM SINH VIEN**************");
            System.out.println("1. Nhap danh sach diem sinh vien");
            System.out.println("2. In danh sach diem");
            System.out.println("3. Tinh diem trung binh cua cac sinh vien");
            System.out.println("4. Tim diem cao nhat va thap nhat");
            System.out.println("5. Dem so luong sinh vien dat va truot");
            System.out.println("6. Sap xep diem tang dan");
            System.out.println("7. Tim kiem diem trong mang sinh vien");
            System.out.println("8. Thoat");
            System.out.print("Lua chon cua ban:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    /*
                     * Nhap danh sach diem sinh vien
                     * B1: Hoi nhap bao nhieu diem
                     * B2: Luu cac diem LAN LUOT vao cac phan tu cua mang
                     * */
                    System.out.println("Nhap so sinh vien can nhap diem:");
                    int cntScores = Integer.parseInt(scanner.nextLine());
                    for (int i = 0; i < cntScores; i++) {
                        System.out.printf("Nhap diem sinh vien thu %d: \n", (i + 1));
                        scores[currentIndex] = Float.parseFloat(scanner.nextLine());
                        currentIndex++;
                    }
                    break;
                case 2:
                    /*
                     * In danh sach diem
                     * Duyet tung phan tu --> in gia tri tung phan tu
                     * */
                    System.out.println("Danh sach diem sinh vien:");
                    for (int i = 0; i < currentIndex; i++) {
                        System.out.printf("%.1f\t", scores[i]);
                    }
                    System.out.printf("\n");
                    break;
                case 3:
                    /*
                     * Tinh diem trung binh cac sinh vien
                     * B1: Duyet cac phan tu va tinh tong cac phan tu
                     * B2: Tinh diem trung binh
                     * */
                    float sumScores = 0;
                    for (int i = 0; i < currentIndex; i++) {
                        sumScores += scores[i];
                    }
                    System.out.println("Diem trung binh sinh vien la: " + sumScores / currentIndex);
                    break;
                case 4:
                    /*
                     * Tim diem cao nhat va thap nhat
                     * B1: min, max co gia khi khoi tao la phan tu dau tien trong mang
                     * B2: Duyet mang tu phan tu thu 2 va so sanh min, max voi tung phan tu --> gan lai gia tri min max
                     * B3: In ra gia tri min,max
                     * */
                    float min = scores[0];
                    float max = scores[0];
                    for (int i = 0; i < currentIndex; i++) {
                        if (min > scores[i]) {
                            min = scores[i];
                        }
                        if (max < scores[i]) {
                            max = scores[i];
                        }
                    }
                    System.out.printf("Diem cao nhat: %.1f - Diem thap nhat: %.1f\n", max, min);
                    break;
                case 5:
                    /*
                     * Dem so luong sinh vien dat va truot
                     * B1: Khai bao va khoi tao bien dem so luong sinh vien dat
                     * B2: Duyet tung phan tu, tinh so sinh vien dat
                     * B3: In ra so luong sinh vien dat va truot
                     * */
                    int cntPass = 0;
                    for (int i = 0; i < currentIndex; i++) {
                        if (scores[i] >= 5) {
                            cntPass++;
                        }
                    }
                    System.out.printf("So luong sinh vien dat: %d - So luong sinh vien truot: %d\n", cntPass, currentIndex - cntPass);
                    break;
                case 6:
                    /*
                     * Sap xep diem tang dan - Su dung thuat toan hoan doi (exchange sort)
                     * Y tuong: So sanh phan tu chua duoc sap xep voi cac phan tu phia sau, lon hon --> doi cho
                     * */
                    for (int i = 0; i < currentIndex - 1; i++) {
                        for (int j = i + 1; j < currentIndex; j++) {
                            if (scores[i] > scores[j]) {
                                //Doi cho - Su dung bien trung gian
                                float temp = scores[i];
                                scores[i] = scores[j];
                                scores[j] = temp;
                            }
                        }
                    }
                    System.out.println("Da sap xep xong mang tang dan");
                    break;
                case 7:
                    System.out.println("Nhap vao diem can tim:");
                    float searchScore = Float.parseFloat(scanner.nextLine());
                    /*
                     * Neu mang chua duoc sap xep tang dan --> Tim kiem tuyen tinh
                     * Neu mang da duoc sap xep --> Tim kiem nhi phan
                     * */
                    int left = 0;
                    int right = currentIndex - 1;
                    int middle = 0;
                    boolean isExist = false;
                    while (left <= right) {
                        //Tim chi so trung vi cua mang
                        middle = (left + right) / 2;
                        if (scores[middle] < searchScore) {
                            //Gia tri tim kiem nam ben trai
                            right = middle - 1;
                        } else if (scores[middle] > searchScore) {
                            //Gia tri tim kiem nam ben phai
                            left = middle + 1;
                        } else {
                            //Tim thay phan tu co gia tri bang gia tri tim kiem
                            isExist = true;
                            break;
                        }
                    }
                    if (isExist) {
                        System.out.printf("Tim thay phan tu co chi so %d bang gia tri %.1f\n", middle, searchScore);
                    } else {
                        System.out.println("Khong tim thay phan tu nao thoa man");
                    }
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.err.println("Vui long nhap tu 1-8");
            }
        } while (true);

    }
}
