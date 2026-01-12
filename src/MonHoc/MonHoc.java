package MonHoc;

public class MonHoc {
    private String maMH, tenMH, maLop, thoiGian, thuTiet, maGV, tenGV, phongHoc;

    public MonHoc() {}

    public MonHoc(String maMH, String tenMH, String maLop, String thoiGian, String thuTiet, String maGV, String tenGV, String phongHoc) {
        this.maMH = maMH; this.tenMH = tenMH; this.maLop = maLop;
        this.thoiGian = thoiGian; this.thuTiet = thuTiet;
        this.maGV = maGV; this.tenGV = tenGV; this.phongHoc = phongHoc;
    }

    // Getter và Setter cho 8 trường
    public String getMaMH() { return maMH; }
    public void setMaMH(String maMH) { this.maMH = maMH; }
    public String getTenMH() { return tenMH; }
    public void setTenMH(String tenMH) { this.tenMH = tenMH; }
    public String getMaLop() { return maLop; }
    public void setMaLop(String maLop) { this.maLop = maLop; }
    public String getThoiGian() { return thoiGian; }
    public void setThoiGian(String thoiGian) { this.thoiGian = thoiGian; }
    public String getThuTiet() { return thuTiet; }
    public void setThuTiet(String thuTiet) { this.thuTiet = thuTiet; }
    public String getMaGV() { return maGV; }
    public void setMaGV(String maGV) { this.maGV = maGV; }
    public String getTenGV() { return tenGV; }
    public void setTenGV(String tenGV) { this.tenGV = tenGV; }
    public String getPhongHoc() { return phongHoc; }
    public void setPhongHoc(String phongHoc) { this.phongHoc = phongHoc; }
}