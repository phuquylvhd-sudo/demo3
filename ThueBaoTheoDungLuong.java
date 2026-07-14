package ThucHanhJava;
import java.util.Scanner;
public class ThueBaoTheoDungLuong extends ThueBao{
  Scanner sc = new Scanner(System.in);
  private int soMB;
  public ThueBaoTheoDungLuong(String hoTen, String diaChi, String soDienThoai, int soMB) {
    super(hoTen, diaChi, soDienThoai);
    this.soMB = soMB; 
  }
  public ThueBaoTheoDungLuong() {

  }
  @Override
  public void Nhap() {
    super.Nhap(); 
    System.out.println("Nhap so MB su dung: ");
    soMB = sc.nextInt(); 
    if(soMB == 0){
        throw new IllegalArgumentException("Loi: So MB su dung phai khac 0!"); 
    }
  }
  @Override
  public void Xuat() {
    super.Xuat();
    System.out.println("Loai: Dung luong | Cuoc: " + tinhCuoc() + " | So MB: " + soMB);
  }
  @Override
  public double tinhCuoc() {
    return 3000 + (soMB*50);
  }
  @Override
  public String toFileString() {
    return "DUNG_LUONG," + hoTen + ", " + diaChi + ", " + soDienThoai + ", " + soMB;
  }   
}
