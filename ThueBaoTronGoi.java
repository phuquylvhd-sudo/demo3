package ThucHanhJava;
public class ThueBaoTronGoi extends ThueBao {

    public ThueBaoTronGoi(String hoTen, String diaChi, String soDienThoai) {
        super(hoTen, diaChi, soDienThoai);
    }

    public ThueBaoTronGoi() {
        
    }

    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("|Loai: Tron Goi | Cuoc : 350.000vnd");
    }
    @Override
    public double tinhCuoc() {
        
        return 350000;
    }
    @Override
    public String toFileString() {
        return "TRON_GOI," + hoTen + ", " + diaChi +", " + soDienThoai + " -1 ";
    }
}
