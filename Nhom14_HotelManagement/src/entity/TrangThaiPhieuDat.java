package entity;

public class TrangThaiPhieuDat {
    private String maTrangThai;
    private String tenTrangThai;

    public TrangThaiPhieuDat() {
        this("", "");
    }

    public TrangThaiPhieuDat(String maTrangThai, String tenTrangThai) {
        this.maTrangThai = maTrangThai;
        this.tenTrangThai = tenTrangThai;
    }

    public String getMaTrangThai() {
        return maTrangThai;
    }

    public void setMaTrangThai(String maTrangThai) {
        this.maTrangThai = maTrangThai;
    }

    public String getTenTrangThai() {
        return tenTrangThai;
    }

    public void setTenTrangThai(String tenTrangThai) {
        this.tenTrangThai = tenTrangThai;
    }

    @Override
    public String toString() {
        return "TrangThaiPhieuDat [maTrangThai=" + maTrangThai + ", tenTrangThai=" + tenTrangThai + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((maTrangThai == null) ? 0 : maTrangThai.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        TrangThaiPhieuDat other = (TrangThaiPhieuDat) obj;
        if (maTrangThai == null) {
            if (other.maTrangThai != null)
                return false;
        } else if (!maTrangThai.equals(other.maTrangThai))
            return false;
        return true;
    }
}
