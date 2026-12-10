# Nhom14_HotelManagement

Ứng dụng quản lý khách sạn bằng **Java Swing, JDBC và SQL Server**, theo cấu trúc `gui`, `DAO`, `entity`. Dự án Eclipse dùng Java 17 trở lên, không cần Maven.

## Chạy trên Windows

1. Cài JDK 17+ và SQL Server; bật TCP/IP nếu kết nối qua cổng 1433.
2. Mở PowerShell tại thư mục `Nhom14_HotelManagement` bên trong repository.
3. Tạo database và dữ liệu mẫu bằng Windows Authentication:

   ```powershell
   powershell -ExecutionPolicy Bypass -File sql/setup.ps1
   ```

   Script dùng dữ liệu của `sql/script.sql`, bỏ đường dẫn ổ đĩa cố định của máy cũ. Nếu database đã có bảng, script giữ dữ liệu và chỉ chạy `sql/bo_sung_chuc_nang.sql`. Với database cũ khác cấu trúc, cần đối chiếu trước khi chạy.

4. Cấu hình kết nối theo tài khoản SQL Server của máy:

   ```powershell
   $env:HOTEL_DB_URL = 'jdbc:sqlserver://localhost:1433;databaseName=QuanLyKhachSan;encrypt=true;trustServerCertificate=true'
   $env:HOTEL_DB_USER = 'ten_tai_khoan_sql'
   $env:HOTEL_DB_PASSWORD = 'mat_khau_cua_ban'
   powershell -ExecutionPolicy Bypass -File build.ps1 -Run
   ```

Nếu dùng Eclipse, import **Existing Projects into Workspace**, thêm hai JAR trong `lib`, đặt UTF-8 và chạy `gui.login`. Có thể cấu hình bằng VM arguments `-Dhotel.db.url=...`, `-Dhotel.db.user=...`, `-Dhotel.db.password=...` hoặc các biến môi trường trên. Cấu hình mặc định giữ tương thích máy chạy bản cũ.

## Cập nhật cấu trúc dữ liệu

`sql/bo_sung_chuc_nang.sql` bổ sung phòng cho chi tiết dịch vụ đặt trước và trạng thái phiếu đã thanh toán. Dịch vụ cũ chỉ ghi theo phiếu được gán vào phòng có mã nhỏ nhất của phiếu, vì dữ liệu cũ không cho biết chính xác phòng nào đã dùng. Script báo lỗi nếu không xác định được phòng, thay vì xóa bản ghi.

## Kiểm tra

- Biên dịch: `powershell -ExecutionPolicy Bypass -File build.ps1`.
- Có thể tạo database riêng để chạy thử: `powershell -ExecutionPolicy Bypass -File sql/setup.ps1 -Database HotelManagement_Test` rồi đổi `HOTEL_DB_URL` sang database đó.
- Các thay đổi chức năng được commit riêng trên nhánh `feature/hoan-thien-chuc-nang`.
