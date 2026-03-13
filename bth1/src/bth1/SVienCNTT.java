package bth1;
import java.util.*;
import java.io.*;
public class SVienCNTT extends SinhVien  {

	public SVienCNTT () {
		super();
	}
	public SVienCNTT (long msv, String ht, Date ns, String nganhdt, double d, String lopSH) {
		super(msv, ht, ns, nganhdt, d, lopSH);
	}
	
	public void nhapSVCNTT() {
		super.nhapSV();
	}
	
	public String nganhDT() {
		return "CNTT";
	};
}
