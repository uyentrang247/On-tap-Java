package bth1;
import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;
abstract public class SinhVien  {
	protected long maSV;
	protected String hoTen;
	protected Date ngaySinh;
	protected String nganhDaoTao;
	protected double dtb;
	protected String lopSinhHoat;

	public SinhVien () {
		maSV = 0;
		hoTen = "";
		ngaySinh = null;
		nganhDaoTao = "";
		dtb = 0;
		lopSinhHoat = "";
	}
	public SinhVien (long msv, String ht, Date ns, String nganhdt, double d, String lopSH) {
		this.maSV = msv;
		this.hoTen = ht;
		this.ngaySinh = ns;
		this.nganhDaoTao = nganhdt;
		this.dtb = d;
		this.lopSinhHoat = lopSH;
	}
	
	public void nhapSV() {
		Scanner sc = new Scanner (System.in);
		while(true){
			System.out.print("Nhap ma sinh vien (10 so): ");
		    maSV = sc.nextLong();

		    if(nganhDT().equals("CNTT") && (maSV < 4551050000L || maSV > 4551059999L)){
		        System.out.println("Ma SV CNTT phai dang 455105xxxx");
		    }
		    else if(nganhDT().equals("KTPM") && (maSV < 4551090000L || maSV > 4551099999L)){
		        System.out.println("Ma SV KTPM phai dang 455109xxxx");
		    }
		    else{
		        break;
		    }
		}
		sc.nextLine();
		
		System.out.print("Nhap ho ten: ");
        hoTen = chuanHoaTen(sc.nextLine());
        
        while(true){
			try{
				System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				ngaySinh = sdf.parse(sc.nextLine());

				int tuoi = tinhTuoi(ngaySinh);

				if(tuoi < 15 || tuoi > 110){
					System.out.println("Tuoi khong hop le!");
				}else{
					break;
				}

			}catch(Exception e){
				System.out.println("Ngay sinh khong hop le!");
			}
		}
        
        while(true){
            System.out.print("Nhap nganh dao tao (CNTT, KTPM): ");
            String nganh = sc.next().toUpperCase();

            if(nganh.equals("CNTT") || nganh.equals("KTPM")){
                this.nganhDaoTao = nganh;
                break;
            }else{
                System.out.println("Nganh khong hop le! Vui long nhap lai.");
            }
        }
		
        while(true){
            System.out.print("Nhap diem trung binh (0-10): ");

            if(sc.hasNextDouble()){
                dtb = sc.nextDouble();

                if(dtb >= 0 && dtb <= 10){
                    break;
                }else{
                    System.out.println("Vui long nhap lai diem trung binh tu 0-10!");
                }

            }else{
                System.out.println("Vui long nhap lai diem trung binh tu 0-10!");
                sc.next(); 
            }
        }
        sc.nextLine();

		System.out.println("Nhap lop sinh hoat: ");
		this.lopSinhHoat = sc.nextLine();
	}
	
	public String chuanHoaTen(String s){
	    s = s.trim();                
	    String[] a = s.split(" ");    
	    String kq = "";

	    for(String x : a){
	        if(x.length() > 0){
	            String chuDau = x.substring(0,1).toUpperCase(); 
	            String conLai = x.substring(1).toLowerCase();   
	            kq += chuDau + conLai + " ";
	        }
	    }
	    return kq.trim();
	}
	
	public int tinhTuoi(Date ns){
	    Calendar c = Calendar.getInstance();
	    c.setTime(ns);
	    int namSinh = c.get(Calendar.YEAR);
	    int namHienTai = Calendar.getInstance().get(Calendar.YEAR);
	    return namHienTai - namSinh;
	}
	
	public Date getNgaySinh(){
        return ngaySinh;
    }

    public double getDTB(){
        return dtb;
    }

    public String toString(){
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        return maSV + " | " + hoTen + " | " + sdf.format(ngaySinh) + " | " +
                nganhDaoTao + " | " + dtb + " | " + lopSinhHoat;
    }

    abstract public String nganhDT();
}
