package Class;

import java.util.Scanner;

public class HocSinh extends Nguoi {
	// thuoc tinh
	private String lop140;
	private String khoHoc140;
	private String kyHoc140;

	// phuong thuc
	// ham khoi tao khong doi so
	public HocSinh() {

	}

	// ham khoi tao co doi so
	public HocSinh(String hoTen, String lop, String khoaHoc, String kyHoc) {
		this.hoTen140 = hoTen;
		this.lop140 = lop;
		this.khoHoc140 = khoaHoc;
		this.kyHoc140 = kyHoc;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc140) {
		super.nhapThongTin(sc140);

		System.out.print("\tNhap lop: ");
		lop140 = sc140.nextLine();

		System.out.print("\tNhap khoa hoc: ");
		khoHoc140 = sc140.nextLine();

		System.out.print("\tNhap ky hoc: ");
		kyHoc140 = sc140.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tLop: " + lop140);
		System.out.println("\tKhoa hoc: " + khoHoc140);
		System.out.println("\tKy hoc: " + kyHoc140);
	}

	// ham lay ra thong tin ve lop
	public String getLop() {
		return lop140;
	}
}