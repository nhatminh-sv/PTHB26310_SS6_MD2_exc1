package luyentap;

import java.util.Scanner;

public class StudentScoreMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] scores = null;
        int n = 0;
        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Nhập điểm sinh viên");
            System.out.println("2. Hiển thị danh sách điểm");
            System.out.println("3. Sắp xếp điểm tăng dần");
            System.out.println("4. Sắp xếp điểm giảm dần");
            System.out.println("5. Tìm kiếm điểm");
            System.out.println("6. Tính điểm trung bình");
            System.out.println("7. Tìm điểm cao nhất");
            System.out.println("8. Tìm điểm thấp nhất");
            System.out.println("9. Thoát");
            System.out.print("Nhập lựa chọn: ");

            choice = sc.nextInt();

            switch (choice) {

                // ===== NHẬP DỮ LIỆU =====
                case 1:

                    System.out.print("Nhập số lượng sinh viên: ");
                    n = sc.nextInt();

                    scores = new double[n];

                    for (int i = 0; i < n; i++) {

                        do {
                            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
                            scores[i] = sc.nextDouble();

                            if (scores[i] < 0 || scores[i] > 10) {
                                System.out.println("Điểm không hợp lệ!");
                            }

                        } while (scores[i] < 0 || scores[i] > 10);
                    }

                    System.out.println("Nhập dữ liệu thành công!");
                    break;

                // ===== HIỂN THỊ =====
                case 2:

                    if (scores == null) {
                        System.out.println("Chưa có dữ liệu!");
                        break;
                    }

                    System.out.println("\nDanh sách điểm:");

                    for (int i = 0; i < scores.length; i++) {
                        System.out.println("Sinh viên " + (i + 1) + ": " + scores[i]);
                    }

                    break;

                // ===== SẮP XẾP TĂNG DẦN =====
                case 3:

                    if (scores == null) {
                        System.out.println("Chưa có dữ liệu!");
                        break;
                    }

                    for (int i = 0; i < scores.length - 1; i++) {

                        for (int j = 0; j < scores.length - 1 - i; j++) {

                            if (scores[j] > scores[j + 1]) {

                                double temp = scores[j];
                                scores[j] = scores[j + 1];
                                scores[j + 1] = temp;
                            }
                        }
                    }

                    System.out.println("Đã sắp xếp tăng dần!");

                    break;

                // ===== SẮP XẾP GIẢM DẦN =====
                case 4:

                    if (scores == null) {
                        System.out.println("Chưa có dữ liệu!");
                        break;
                    }

                    for (int i = 0; i < scores.length - 1; i++) {

                        for (int j = 0; j < scores.length - 1 - i; j++) {

                            if (scores[j] < scores[j + 1]) {

                                double temp = scores[j];
                                scores[j] = scores[j + 1];
                                scores[j + 1] = temp;
                            }
                        }
                    }

                    System.out.println("Đã sắp xếp giảm dần!");

                    break;

                // ===== TÌM KIẾM =====
                case 5:

                    if (scores == null) {
                        System.out.println("Chưa có dữ liệu!");
                        break;
                    }

                    System.out.print("Nhập điểm cần tìm: ");
                    double x = sc.nextDouble();

                    boolean found = false;

                    for (int i = 0; i < scores.length; i++) {

                        if (scores[i] == x) {

                            System.out.println("Tìm thấy tại vị trí: " + i);

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không tìm thấy!");
                    }

                    break;

                // ===== TÍNH TRUNG BÌNH =====
                case 6:

                    if (scores == null) {
                        System.out.println("Chưa có dữ liệu!");
                        break;
                    }

                    double sum = 0;

                    for (double score : scores) {
                        sum += score;
                    }

                    double avg = sum / scores.length;

                    System.out.println("Điểm trung bình: " + avg);

                    break;

                // ===== ĐIỂM CAO NHẤT =====
                case 7:

                    if (scores == null) {
                        System.out.println("Chưa có dữ liệu!");
                        break;
                    }

                    double max = scores[0];

                    for (double score : scores) {

                        if (score > max) {
                            max = score;
                        }
                    }

                    System.out.println("Điểm cao nhất: " + max);

                    break;

                // ===== ĐIỂM THẤP NHẤT =====
                case 8:

                    if (scores == null) {
                        System.out.println("Chưa có dữ liệu!");
                        break;
                    }

                    double min = scores[0];

                    for (double score : scores) {

                        if (score < min) {
                            min = score;
                        }
                    }

                    System.out.println("Điểm thấp nhất: " + min);

                    break;

                // ===== THOÁT =====
                case 9:

                    System.out.println("Thoát chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 9);

        sc.close();
    }
}