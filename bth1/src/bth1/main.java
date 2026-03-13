package bth1;

import java.util.*;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        QLSinhVien ql = new QLSinhVien();

        while(true){

            System.out.println("\n1. Them sinh vien");
            System.out.println("2. Xoa sinh vien");
            System.out.println("3. Sua sinh vien");
            System.out.println("4. Danh sach tat ca");
            System.out.println("5. Sinh vien cung lop");
            System.out.println("6. Sinh vien theo nganh");
            System.out.println("7. Sap xep theo DTB");
            System.out.println("8. Sinh vien sinh theo thang");
            System.out.println("0. Thoat");

            int chon;

            while(true){
                System.out.print("Vui long nhap lua chon cua ban: ");

                if(sc.hasNextInt()){
                    chon = sc.nextInt();
                    sc.nextLine();

                    if(chon >= 0 && chon <= 8){
                        break;
                    }else{
                        System.out.println("Lua chon khong hop le! Vui long nhap lai.");
                    }

                }else{
                    System.out.println("Lua chon khong hop le! Vui long nhap lai.");
                    sc.nextLine();
                }
            }

            if(chon == 1){

                int loai;

                while(true){
                    System.out.print("1.CNTT  2.KTPM: ");

                    if(sc.hasNextInt()){
                        loai = sc.nextInt();

                        if(loai == 1 || loai == 2){
                            sc.nextLine();
                            break;
                        }else{
                            System.out.println("Lua chon khong hop le! Vui long nhap lai.");
                        }

                    }else{
                        System.out.println("Lua chon khong hop le! Vui long nhap lai.");
                        sc.nextLine();
                    }
                }

                SinhVien sv;

                if(loai == 1){
                    sv = new SVienCNTT();
                }else{
                    sv = new SVienKTPM();
                }

                sv.nhapSV();
                ql.them(sv);
            }

            else if(chon == 2){
                System.out.print("Nhap ten can xoa: ");
                ql.xoaSV(sc.nextLine());
            }

            else if(chon == 3){
                System.out.print("Nhap ten can sua: ");
                ql.suaSV(sc.nextLine());
            }

            else if(chon == 4){
                ql.hienThiTatCa();
            }

            else if(chon == 5){
                System.out.print("Nhap lop: ");
                ql.lietKeTheoLop(sc.nextLine());
            }

            else if(chon == 6){
                System.out.print("Nhap nganh: ");
                ql.lietKeTheoNganh(sc.nextLine());
            }

            else if(chon == 7){
                ql.sapXepTheoDTB();
            }

            else if(chon == 8){
                System.out.print("Nhap thang: ");
                int thang = sc.nextInt();
                sc.nextLine();
                ql.sinhVienSinhTheoThang(thang);
            }

            else if(chon == 0){
                System.out.println("Thoat chuong trinh!");
                break;
            }
        }
    }
}