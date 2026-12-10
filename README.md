# Hotel Management — Nhóm 14

Ứng dụng quản lý khách sạn bằng **Java Swing, JDBC và SQL Server**, theo cấu trúc `gui`, `DAO`, `entity`. Dự án Eclipse dùng Java 17 trở lên, không cần Maven.

Đây là **đồ án nhóm**, được sao chép từ [tranhieu24/Nhom14_HotelManagement](https://github.com/tranhieu24/Nhom14_HotelManagement). Bản sao giữ nguyên lịch sử commit và tác giả; nhánh `main` chứa bản đã hoàn thiện. Mốc `main` của repo nguồn được giữ ở `archive/source-main`, các nhánh đóng góp khác cũng được giữ lại.

## Chức năng

| Nhóm | Chức năng |
|---|---|
| Tài khoản | Đăng nhập, kiểm tra trạng thái nhân viên, xem tài khoản, đổi mật khẩu, đăng xuất |
| Danh mục | Quản lý phòng, khách hàng, nhân viên, dịch vụ và khuyến mãi |
| Đặt phòng | Chọn khoảng thời gian/phòng, kiểm tra trùng lịch, lưu phiếu và chi tiết cùng transaction; lưu giá phòng tại lúc đặt |
| Nhận / hủy | Nhận đặt trước tạo hóa đơn và chuyển dịch vụ; hủy phiếu chờ, xác nhận hoàn cọc và giải phóng lịch |
| Dịch vụ | Đặt theo từng phòng, cộng số lượng, xóa trong thời gian cho phép, chặn sửa sau thanh toán |
| Hóa đơn | Xem/tìm hóa đơn, tính số đêm/dịch vụ/phụ thu/thuế, áp dụng mã phần trăm hoặc số tiền, xem tiền cọc và phần cần thu/hoàn, xác nhận thanh toán và in |
| Trả phòng | Đổi phiếu đã thanh toán, chuyển phòng chờ dọn và xác nhận dọn xong |
| Tìm kiếm | Phiếu đặt phòng, khách hàng và nhân viên; lọc nhân viên đang làm/đã nghỉ |
| Thống kê | Doanh thu ngày/tháng/năm; chi tiêu, số hóa đơn và lần thanh toán gần nhất của khách hàng |

Đây là đồ án nhóm được tiếp tục hoàn thiện; giữ Java Swing/JDBC và cách chia lớp của bài cũ.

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

`sql/bo_sung_chuc_nang.sql` bổ sung phòng cho chi tiết dịch vụ đặt trước, trạng thái phiếu đã thanh toán, thời điểm thanh toán/trả phòng, giá phòng lúc đặt, tiền cọc/hoàn cọc và kiểu giảm giá. Dịch vụ cũ chỉ ghi theo phiếu được gán vào phòng có mã nhỏ nhất của phiếu, vì dữ liệu cũ không cho biết chính xác phòng nào đã dùng. Script báo lỗi nếu không xác định được phòng, thay vì xóa bản ghi. Các giá trị khuyến mãi cũ lớn hơn 100 được xác định là số tiền cố định, theo dữ liệu gốc.

## Kiểm tra

- Biên dịch: `powershell -ExecutionPolicy Bypass -File build.ps1`.
- Có thể tạo database riêng để chạy thử: `powershell -ExecutionPolicy Bypass -File sql/setup.ps1 -Database HotelManagement_Test` rồi đổi `HOTEL_DB_URL` sang database đó.
- Các thay đổi chức năng được commit riêng trên nhánh `feature/hoan-thien-chuc-nang`.
- Chạy `powershell -ExecutionPolicy Bypass -File test.ps1` khi đã cấu hình database thử. Có thể dùng `-SkipGui` nếu không có desktop. Chi tiết các ca và thao tác trên màn hình: [test/README.md](Nhom14_HotelManagement/test/README.md).

## Hình ảnh giao diện

Ảnh được dựng từ ứng dụng Swing với dữ liệu mẫu/database thử.

![Chi tiết hóa đơn](docs/images/chi-tiet-hoa-don.png)
![Quản lý khuyến mãi](docs/images/khuyen-mai.png)
![Đặt dịch vụ](docs/images/dat-dich-vu.png)

## Phạm vi của bài

- Thu/hoàn tiền là xác nhận tiền mặt của nhân viên, không kết nối cổng thanh toán.
- Kiểu giảm, phạm vi và thời hạn khuyến mãi được xử lý; điều kiện chỉ ghi bằng chữ trong tên mã mẫu (số phòng/số đêm/giá trị tối thiểu) chưa phải điều kiện tự động.
- Giữ cách lưu mật khẩu của bản học tập cũ; chưa triển khai băm mật khẩu. Không dùng dữ liệu tài khoản thật khi chạy demo.
