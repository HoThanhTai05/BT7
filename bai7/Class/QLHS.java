package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QLHS {
	// thuoc tinh
	private ArrayList<HocSinh> dshs140;

	// phuong thuc
	// ham khoi tao
	public QLHS() {
		dshs140 = new ArrayList<HocSinh>(10);
	}

	// ham them hoc sinh
	public void themHS(HocSinh hs140) {
		dshs140.add(hs140);
	}

	// ham nhap danh sach
	public void nhapDanhSachHS(Scanner sc140) {
		HocSinh hs140;

		System.out.print("Nhap vao so luong hoc sinh: ");
		int n140 = sc140.nextInt();
		sc140.nextLine(); // consume the newline

		System.out.println("Nhap thong tin cho hoc sinh trong danh sach:");
		for (int i140 = 0; i140 < n140; i140++) {
			System.out.println("\tHoc sinh thu " + (i140 + 1) + " la:");

			hs140 = new HocSinh();
			hs140.nhapThongTin(sc140);

			themHS(hs140);
		}
	}

	// ham hien thi
	public void hienThiDanhSach() {
		int n140 = dshs140.size();
		for (int i140 = 0; i140 < n140; i140++) {
			System.out.println("\tHoc sinh thu " + (i140 + 1) + " la:");
			dshs140.get(i140).hienThiThongTin();
		}
	}

	// ham tim kiem thong tin
	public void timKiemThongTin(int nam140, String que140) {
		for (HocSinh hs140 : dshs140) {
			if ((hs140.getNgaySinh().getYear() + 1900 == nam140) && (que140.equals(hs140.getQueQuan()))) {
				hs140.hienThiThongTin();
			}
		}
	}

	public void timKiemThongTin(String lop140) {
		for (HocSinh hs140 : dshs140) {
			if (lop140.equals(hs140.getLop())) {
				hs140.hienThiThongTin();
			}
		}
	}
}