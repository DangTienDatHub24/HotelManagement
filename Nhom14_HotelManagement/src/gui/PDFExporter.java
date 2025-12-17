package gui;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import DAO.*;
import entity.*;

import javax.swing.*;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PDFExporter {

    // Khai báo DAO
    private static HoaDon_DAO hoaDonDao = new HoaDon_DAO();
    private static ChiTietHoaDonDichVu_DAO cthdDVDao = new ChiTietHoaDonDichVu_DAO();

    public static void xuatHoaDonPDF(
            HoaDon hd,
            List<String> dsPhong,
            List<ChiTietHoaDonDichVu> dsDV,
            String filePath) {

        try {
            Document document = new Document(PageSize.A4, 40, 40, 40, 40);
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            BaseFont bf = BaseFont.createFont("C:/Windows/Fonts/arial.ttf",
                    BaseFont.IDENTITY_H, BaseFont.EMBEDDED);

            Font titleFont = new Font(bf, 20, Font.BOLD);
            Font headerFont = new Font(bf, 13, Font.BOLD);
            Font normalFont = new Font(bf, 12, Font.NORMAL);

            // ================== TITLE ==================
            Paragraph title = new Paragraph("HÓA ĐƠN THANH TOÁN", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            // ================== THÔNG TIN HÓA ĐƠN ==================
            PdfPTable tblInfo = new PdfPTable(2);
            tblInfo.setWidthPercentage(100);
            tblInfo.setSpacingAfter(15);
            tblInfo.setWidths(new float[]{30, 70});

            tblInfo.addCell(createCell("Mã hóa đơn:", headerFont, false));
            tblInfo.addCell(createCell(hd.getMaHoaDon(), normalFont, false));

            tblInfo.addCell(createCell("Ngày lập:", headerFont, false));
            tblInfo.addCell(createCell(hd.getNgayLap().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")), normalFont, false));

            tblInfo.addCell(createCell("Khách hàng:", headerFont, false));
            tblInfo.addCell(createCell(hd.getKhachHang().getHoTen(), normalFont, false));

            tblInfo.addCell(createCell("SĐT:", headerFont, false));
            tblInfo.addCell(createCell(hd.getKhachHang().getSoDienThoai(), normalFont, false));

            tblInfo.addCell(createCell("CCCD:", headerFont, false));
            tblInfo.addCell(createCell(hd.getKhachHang().getSoCCCD(), normalFont, false));

            tblInfo.addCell(createCell("Nhân viên lập:", headerFont, false));
            tblInfo.addCell(createCell(hd.getNhanVien().getHoTen(), normalFont, false));

            tblInfo.addCell(createCell("Trạng thái:", headerFont, false));
            tblInfo.addCell(createCell(hd.getTrangThai(), normalFont, false));

            document.add(tblInfo);

            // ================== CHI TIẾT PHÒNG (CÓ NGÀY NHẬN – NGÀY TRẢ) ==================
            Paragraph pPhong = new Paragraph("Chi tiết phòng:", headerFont);
            pPhong.setSpacingAfter(5);
            document.add(pPhong);

            PdfPTable tblPhong = new PdfPTable(5);
            tblPhong.setWidthPercentage(100);
            tblPhong.setWidths(new float[]{20, 20, 20, 20, 20});

            tblPhong.addCell(createHeader("Phòng", headerFont));
            tblPhong.addCell(createHeader("Nhận", headerFont));
            tblPhong.addCell(createHeader("Trả", headerFont));
            tblPhong.addCell(createHeader("Đơn giá", headerFont));
            tblPhong.addCell(createHeader("Thành tiền", headerFont));

            double tongPhong = 0;

            // Lấy chi tiết phòng từ bảng ChiTietHoaDonPhong
            List<ChiTietHoaDonPhong> listPhong = hoaDonDao.getChiTietPhongTheoHoaDon(hd.getMaHoaDon());

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            for (ChiTietHoaDonPhong ct : listPhong) {
                double thanhTien = ct.getSoLuong() * ct.getDonGia();
                tongPhong += thanhTien;

                tblPhong.addCell(createCell(ct.getPhong().getSoPhong(), normalFont, true));
                tblPhong.addCell(createCell(ct.getThoiGianNhan().format(dtf), normalFont, true));
                tblPhong.addCell(createCell(ct.getThoiGianTra().format(dtf), normalFont, true));
                tblPhong.addCell(createCell(formatMoney(ct.getDonGia()), normalFont, true));
                tblPhong.addCell(createCell(formatMoney(thanhTien), normalFont, true));
            }

            document.add(tblPhong);
            document.add(new Paragraph(" "));

            // ================== DỊCH VỤ ==================
            Paragraph pDV = new Paragraph("Danh sách dịch vụ sử dụng:", headerFont);
            pDV.setSpacingAfter(5);
            document.add(pDV);

            PdfPTable tblDV = new PdfPTable(4);
            tblDV.setWidthPercentage(100);
            tblDV.setWidths(new float[]{40, 15, 20, 25});

            tblDV.addCell(createHeader("Tên dịch vụ", headerFont));
            tblDV.addCell(createHeader("SL", headerFont));
            tblDV.addCell(createHeader("Đơn giá", headerFont));
            tblDV.addCell(createHeader("Thành tiền", headerFont));

            double tongDV = 0;
            for (ChiTietHoaDonDichVu ct : dsDV) {
                double thanhTien = ct.getSoLuong() * ct.getGia();
                tongDV += thanhTien;

                tblDV.addCell(createCell(ct.getDichVu().getTenDV(), normalFont, true));
                tblDV.addCell(createCell(String.valueOf(ct.getSoLuong()), normalFont, true));
                tblDV.addCell(createCell(formatMoney(ct.getGia()), normalFont, true));
                tblDV.addCell(createCell(formatMoney(thanhTien), normalFont, true));
            }
            document.add(tblDV);

            // ================== TÍNH TỔNG ==================
         // ================== TÍNH TỔNG ==================

         // ✅ 1. Lấy tiền cọc giống giao diện
         double tienCoc = new PhieuDatPhong_DAO()
                 .getTongTienCocTheoMaDatPhong(hd.getPhieuDatPhong().getMaDatPhong());

         // ✅ 2. Tính phụ thu giống giao diện
         double tienPhuThu = hoaDonDao.getTongPhuThuTheoMaHoaDon(hd.getMaHoaDon());


         // ✅ 3. VAT
         double thueVAT = hd.getThue();

         // ✅ 4. Tổng tiền giống giao diện
         double tongCuoi = tongPhong + tongDV + tienPhuThu+(tongPhong + tongDV + tienPhuThu) * thueVAT - tienCoc;

         Paragraph total = new Paragraph(
                 "Tổng tiền phòng: " + formatMoney(tongPhong) + "\n" +
                 "Tổng tiền dịch vụ: " + formatMoney(tongDV) + "\n" +
                 "Phụ thu (nếu có): " + formatMoney(tienPhuThu) + "\n" +
                 "Thuế VAT: 10%"+
                 "Tiền đặt cọc: -" + formatMoney(tienCoc) + "\n" +
                 "---------------------------------------------\n" +
                 "TỔNG THANH TOÁN: " + formatMoney(tongCuoi),
                 new Font(bf, 14, Font.BOLD)
         );

            total.setSpacingBefore(20);
            document.add(total);

            document.close();

            JOptionPane.showMessageDialog(null,
                    "Đã xuất PDF thành công!\nLưu tại: " + filePath,
                    "Thành công",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                    "Lỗi khi xuất PDF: " + e.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================== HÀM PHỤ ==================
    private static PdfPCell createCell(String text, Font font, boolean border) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setPadding(8);
        if (!border) cell.setBorder(PdfPCell.NO_BORDER);
        return cell;
    }

    private static PdfPCell createHeader(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(new BaseColor(230, 230, 230));
        cell.setPadding(8);
        return cell;
    }

    private static String formatMoney(double money) {
        return String.format("%,.0f VNĐ", money);
    }
}