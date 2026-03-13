package bth1;
import java.sql.*;

public class JDBC {
	public void JDBC(SinhVien sv){

    try{

        Connection conn = DBConnection.getConnection();

        String sql = "INSERT INTO sinhvien VALUES(?,?,?,?,?,?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setLong(1, sv.maSV);
        ps.setString(2, sv.hoTen);

        java.sql.Date sqlDate = new java.sql.Date(sv.ngaySinh.getTime());

        ps.setDate(3, sqlDate);

        ps.setString(4, sv.nganhDaoTao);
        ps.setDouble(5, sv.dtb);
        ps.setString(6, sv.lopSinhHoat);

        ps.executeUpdate();

        conn.close();

        System.out.println("Da luu vao database");

    }catch(Exception e){
    	System.out.println("Khong the luu vao database!");
    }
}
}