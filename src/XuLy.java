import java.util.Scanner;

public class XuLy {

	public XuLy() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		// Nhập điểm 3 môn
		System.out.print("Nhập điểm môn thứ nhất: ");
		float d1 = Float.parseFloat(scan.nextLine());
		System.out.print("Nhập điểm môn thứ hai: ");
		float d2 = Float.parseFloat(scan.nextLine());
		System.out.print("Nhập điểm môn thứ ba: ");
		float d3 = Float.parseFloat(scan.nextLine());

		// Kiểm tra môn 0 điểm
		if (d1 == 0 || d2 == 0 || d3 == 0) {
			System.out.println("Bạn đã rớt vì có môn 0 điểm.");
			return;
		}
		// Nhập khu vực
		System.out.println("Nhập khu vực của thí sinh:\nA. Khu Vực A\nB. Khu Vực B\nC. Khu Vực C\nX. Không có khu vực");
		char kv = scan.next().charAt(0);
		// Nhập đối tượng
		System.out.println(
				"Nhập đối tượng của thí sinh:\n1. Đối tượng 1\n2. Đối tượng 2\n3. Đối tượng 3\n4. Đối tượng 4 ");
		int dt = scan.nextInt();
		// Nhập điểm chuẩn
		System.out.print("Nhập điểm chuẩn: ");
		float diemChuan = scan.nextFloat();
		// Điểm ưu tiên khu vực
		float diemKV = 0;
		switch (kv) {
		case 'A':
			diemKV = 2;
			break;
		case 'B':
			diemKV = 1;
			break;
		case 'C':
			diemKV = 0.5f;
			break;
		default:
			diemKV = 0;
		}
		// Điểm ưu tiên đối tượng
		float diemDT = 0;
		switch (dt) {
		case 1:
			diemDT = 2.5f;
			break;
		case 2:
			diemDT = 1.5f;
			break;
		case 3:
			diemDT = 1;
			break;
		default:
			diemDT = 0;
		}
		// Tổng điểm
		float tong = d1 + d2 + d3 + diemKV + diemDT;

		if (tong >= diemChuan) {
			System.out.println("Bạn đã đậu với số điểm: " + tong);
		} else {
			System.out.println("Bạn đã rớt với số điểm: " + tong);
		}
	}

}
