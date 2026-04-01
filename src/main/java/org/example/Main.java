package org.example;
import service.InvoiceManager;
import model.Invoice;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InvoiceManager manager = new InvoiceManager();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm hóa đơn");
            System.out.println("2. Sửa hóa đơn");
            System.out.println("3. Xóa hóa đơn");
            System.out.println("4. Hiển thị");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Nhập mã hóa đơn: ");
                        String id = sc.nextLine();

                        System.out.print("Nhập số tiền: ");
                        double amount = Double.parseDouble(sc.nextLine());

                        if (amount <= 0) {
                            throw new Exception("Số tiền không hợp lệ!");
                        }

                        manager.add(new Invoice(id, amount));
                        break;

                    case 2:
                        manager.display();

                        System.out.print("Nhập vị trí cần sửa: ");
                        int u = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhập mã mới: ");
                        String newId = sc.nextLine();

                        System.out.print("Nhập số tiền mới: ");
                        double newAmount = Double.parseDouble(sc.nextLine());

                        manager.update(u, new Invoice(newId, newAmount));
                        break;

                    case 3:
                        manager.display();

                        System.out.print("Nhập vị trí cần xóa: ");
                        int d = Integer.parseInt(sc.nextLine());

                        manager.delete(d);
                        break;

                    case 4:
                        manager.display();
                        break;

                    case 0:
                        System.out.println("Thoát!");
                        return;

                    default:
                        System.out.println(" Lựa chọn không hợp lệ!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Nhập không phải số!");
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}