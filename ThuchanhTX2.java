package ThucHanhJava;
import java.io.*; 
import java.util.*;
public class ThuchanhTX2 {
    private static List<ThueBao> dsThueBao = new ArrayList<>(); 
    private static final String FILE_NAME = "ThueBao.txt"; 
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) { 
        docFile(); 
        try {
            while(true){
            System.out.println("=====QUAN LY THUE BAO MEDIA.NET=====");
            System.out.println("1.Nhap thue bao moi");
            System.out.println("2.Xuat danh sach");
            System.out.println("3.Tim thue bao co cuoc lon nhat");
            System.out.println("Luu file va Thoat");
            System.out.println("Chon: ");
            int chon = sc.nextInt(); 
            switch(chon) {
                case 1 : NhapMoi();                     
                break;
                case 2 : XuatDS(); 
                break;
                case 3 : timMaxCuoc(); 
                break; 
                case 4 : luuFile(); System.out.println("Thoat chuong trinh!");System.exit(0); 
                break;  
                default: 
                    System.out.println("Hay chon tu 1-4!");
            }
        }
        } catch (Exception e) {
            System.out.println("Có lỗi xảy ra: " + e.getMessage());
        }
    }
    public static void NhapMoi(){
        System.out.println("Chon loai(1.Tron goi/2.Dung Luong):");
        int loai = sc.nextInt(); 
        ThueBao tb = (loai == 1 ) ? new ThueBaoTronGoi() : new ThueBaoTheoDungLuong(); 
        tb.Nhap(); 
        dsThueBao.add(tb); 
    }
    public static void XuatDS(){
        System.out.println("====DANH SACH THUE BAO====");
        for(ThueBao tb : dsThueBao){
            tb.Xuat(); 
        }
    }
    public static void timMaxCuoc(){
        if(dsThueBao.isEmpty()){
            return; 
        }
        ThueBao max = dsThueBao.get(0); 
        for(ThueBao tb : dsThueBao){
            if(tb.tinhCuoc() > max.tinhCuoc()){
                max = tb; 
            }
        }
        System.out.println("Thue bao co cuoc lon nhat: ");
        max.Xuat();
    }
    public static void luuFile(){
        try(PrintWriter pw = new PrintWriter(new FileOutputStream(FILE_NAME))){
            for(ThueBao tb : dsThueBao){
                pw.println(tb.toFileString()); 
            }
            System.out.println("Da lu du lieu!");
        } catch(IOException e){
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }
    public static void docFile(){
        File file= new File(FILE_NAME); 
        if(!file.exists()){
            return; 
        }
        try(Scanner fileScanner = new Scanner(file)){
            while(fileScanner.hasNextLine()){
                String line = fileScanner.nextLine(); 
                String[] p = line.split(","); // tach chuoi theo dau phay
                String loai = p[0]; 
                String ten = p[1]; 
                String dc = p[2]; 
                String sdt = p[3]; 
                int mb = Integer.parseInt(p[4]); 
                if(loai.equals("TRON_GOI")){
                    dsThueBao.add(new ThueBaoTronGoi(ten, dc,sdt)); 
                }
                else {
                    dsThueBao.add(new ThueBaoTheoDungLuong(ten,dc,sdt,mb)); 
                }
            }
            System.out.println("Da tai du lieu cu thanh cong");
        } catch(Exception e){
            System.out.println("Loi doc file hoac file trong.");
        }
    } 
}
