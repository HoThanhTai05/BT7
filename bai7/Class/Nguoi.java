package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	protected String hoTen140;
	protected Date ngaySinh140;
	protected String queQuan140;

	// phuong thuc
	// ham khoi tao khong doi so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen, Date ngaySinh, String queQuan) {
		this.hoTen140 = hoTen;
		this.ngaySinh140 = ngaySinh;
		this.queQuan140 = queQuan;
	}

	// ham nhap vao thong tin
	public void nhapThongTin(Scanner sc140) {
		System.out.print("\tNhap ho ten: ");
		hoTen140 = sc140.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		String strDate140 = sc140.nextLine();
		ngaySinh140 = strToDate140(strDate140);

		System.out.print("\tNhap que quan: ");
		queQuan140 = sc140.nextLine();
	}

	private Date strToDate140(String strDate) {
		Date date140 = null;

		SimpleDateFormat sdf140 = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date140 = sdf140.parse(strDate);
		} catch (ParseException e140) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date140;
	}

	// ham hien thi
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen140);
		System.out.println("\tNgay sinh: " + ngaySinh140);
		System.out.println("\tQue quan: " + queQuan140);
	}

	// ham lay ra que quan
	public String getQueQuan() {
		return queQuan140;
	}

	// ham lay ra thong tin ve ngay sinh
	public Date getNgaySinh() {
		return ngaySinh140;
	}
}