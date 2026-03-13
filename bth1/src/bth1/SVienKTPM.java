package bth1;
import java.util.*;
import java.io.*;
public class SVienKTPM extends SinhVien  {

	public SVienKTPM () {
		super();
	}
	public SVienKTPM (long msv, String ht, Date ns, String nganhdt, double d, String lopSH) {
		super(msv, ht, ns, nganhdt, d, lopSH);
	}
	
	public void nhapSVKTPM() {
		super.nhapSV();
	}
	
	public String nganhDT() {
		return "KTPM";
	};
}
