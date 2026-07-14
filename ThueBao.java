package ThucHanhJava;
import java.util.Scanner; 
public abstract class ThueBao {
    protected String hoTen; 
    protected String diaChi; 
    protected String soDienThoai;
    Scanner sc = new Scanner (System.in); 
    public ThueBao(String hoTen, String diaChi, String soDienThoai) {
        this.hoTen = hoTen;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
    }
    public ThueBao() {

    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }
    public String getDiaChi() {
        return diaChi;
    }
    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }
    public String getSoDienThoai() {
        return soDienThoai;
    }
    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }
    public void Nhap(){
        System.out.println("Nhap ho ten: ");
        hoTen = sc.nextLine(); 
        if(hoTen.trim().isEmpty()){
            throw new IllegalArgumentException("Loi: Ho ten khong duoc de trong!"); 
        }
        System.out.println("Nhap dia chi: ");
        diaChi = sc.nextLine(); 
        System.out.println("Nhap so dien thoai");
        soDienThoai = sc.nextLine(); 
    }
    public void Xuat(){
        System.out.println("Ho ten: " + hoTen 
        + " | " + " Dia chi " + diaChi 
        + " | So dien thoai " + soDienThoai);
    }
    public abstract double tinhCuoc(); 
    public abstract String toFileString(); 
}

