package bth1;

import java.util.*;
import java.sql.*;

public class QLSinhVien {

    private ArrayList<SinhVien> ds = new ArrayList<>();

    public void them(SinhVien sv){

        for(SinhVien s : ds){
            if(s.maSV == sv.maSV){
                System.out.println("Ma sinh vien da ton tai! Khong the them.");
                return;
            }
        }

        ds.add(sv);
        JDBC db = new JDBC(); 
        db.JDBC(sv); 
        System.out.println("Them sinh vien thanh cong!");
    }

    public void xoaSV(String ten){

        try{
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM sinhvien WHERE hoTen = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, ten);

            int kq = ps.executeUpdate();

            if(kq > 0){
                System.out.println("Da xoa sinh vien!");
            }else{
                System.out.println("Khong tim thay sinh vien!");
            }

            conn.close();

        }catch(Exception e){
            System.out.println("Khong the xoa!");
        }
    }

    public void suaSV(String ten){

        Scanner sc = new Scanner(System.in);

        try{
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien WHERE hoTen = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, ten);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                SinhVien sv = new SVienCNTT(); // tạm tạo object
                System.out.println("Nhap lai thong tin:");
                sv.nhapSV();

                String update = "UPDATE sinhvien SET hoTen=?, ngaySinh=?, nganhDaoTao=?, dtb=?, lopSinhHoat=? WHERE maSV=?";

                PreparedStatement ps2 = conn.prepareStatement(update);

                ps2.setString(1, sv.hoTen);
                ps2.setDate(2, new java.sql.Date(sv.ngaySinh.getTime()));
                ps2.setString(3, sv.nganhDaoTao);
                ps2.setDouble(4, sv.dtb);
                ps2.setString(5, sv.lopSinhHoat);
                ps2.setLong(6, rs.getLong("maSV"));

                ps2.executeUpdate();

                System.out.println("Cap nhat thanh cong!");

            }else{
                System.out.println("Khong tim thay sinh vien!");
            }

            conn.close();

        }catch(Exception e){
            System.out.println("Khong the sua sinh vien!");
        }
    }

    public void hienThiTatCa(){

        try{

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                System.out.println(
                    rs.getLong("maSV") + " | " +
                    rs.getString("hoTen") + " | " +
                    rs.getDate("ngaySinh") + " | " +
                    rs.getString("nganhDaoTao") + " | " +
                    rs.getDouble("dtb") + " | " +
                    rs.getString("lopSinhHoat")
                );
            }

            conn.close();

        }catch(Exception e){
            System.out.println("Khong the hien thi danh sach!");
        }
    }

    public void lietKeTheoLop(String lop){

        try{
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien WHERE LOWER(REPLACE(lopSinhHoat,' ','')) = LOWER(REPLACE(?,' ',''))";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, lop);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while(rs.next()){
                found = true;

                System.out.println(
                    rs.getLong("maSV") + " | " +
                    rs.getString("hoTen") + " | " +
                    rs.getDate("ngaySinh") + " | " +
                    rs.getString("nganhDaoTao") + " | " +
                    rs.getDouble("dtb") + " | " +
                    rs.getString("lopSinhHoat")
                );
            }

            if(!found){
                System.out.println("Khong tim thay sinh vien trong lop nay!");
            }

            conn.close();

        }catch(Exception e){
            System.out.println("Khong the liet ke sinh vien!");
        }
    }

    public void lietKeTheoNganh(String nganh){

        try{
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien WHERE nganhDaoTao = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nganh);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                System.out.println(
                    rs.getLong("maSV") + " | " +
                    rs.getString("hoTen") + " | " +
                    rs.getDate("ngaySinh") + " | " +
                    rs.getString("nganhDaoTao") + " | " +
                    rs.getDouble("dtb") + " | " +
                    rs.getString("lopSinhHoat")
                );
            }

            conn.close();

        }catch(Exception e){
            System.out.println("Khong the liet ke!");
        }
    }

    public void sapXepTheoDTB(){

        try{
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien ORDER BY dtb DESC";
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while(rs.next()){
                System.out.println(
                    rs.getLong("maSV") + " | " +
                    rs.getString("hoTen") + " | " +
                    rs.getDate("ngaySinh") + " | " +
                    rs.getString("nganhDaoTao") + " | " +
                    rs.getDouble("dtb") + " | " +
                    rs.getString("lopSinhHoat")
                );
            }

            conn.close();

        }catch(Exception e){
            System.out.println("Khong the sap xep!");
        }
    }

    public void sinhVienSinhTheoThang(int thang){

        try{
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM sinhvien WHERE MONTH(ngaySinh) = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, thang);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                System.out.println(
                    rs.getLong("maSV") + " | " +
                    rs.getString("hoTen") + " | " +
                    rs.getDate("ngaySinh") + " | " +
                    rs.getString("nganhDaoTao") + " | " +
                    rs.getDouble("dtb") + " | " +
                    rs.getString("lopSinhHoat")
                );
            }

            conn.close();

        }catch(Exception e){
            System.out.println("Khong the liet ke sinh vien theo thang!");
        }
    }
}