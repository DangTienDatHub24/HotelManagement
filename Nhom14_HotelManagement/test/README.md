# Kiểm tra chức năng

Dùng **database thử riêng**, có chữ `Test` trong tên. Không chạy test trên dữ liệu thật. Các lớp test tạo dữ liệu có mã riêng rồi dọn các bản ghi đó sau khi chạy.

```powershell
powershell -ExecutionPolicy Bypass -File sql/setup.ps1 -Database HotelManagement_Test
$env:HOTEL_DB_URL = 'jdbc:sqlserver://localhost:1433;databaseName=HotelManagement_Test;encrypt=true;trustServerCertificate=true'
# HOTEL_DB_USER / HOTEL_DB_PASSWORD dùng tài khoản SQL có sẵn trên máy.
powershell -ExecutionPolicy Bypass -File build.ps1
javac -encoding UTF-8 --release 17 -cp 'bin;lib/*' -d bin test/TestDatPhong.java
java -cp 'bin;lib/*' test.TestDatPhong
```

`TestDatPhong`: phiếu chờ giữ lịch; hủy giải phóng lịch; không hủy/nhận lại phiếu đã hủy; nhận tạo hóa đơn, phòng và dịch vụ; không nhận hai lần; không hủy phiếu đã nhận; không nhận sớm hoặc phòng ngừng hoạt động; lỗi phải rollback và trả lại autoCommit.

Trên giao diện: **Tìm kiếm → Phiếu đặt phòng**. Chỉ phiếu chờ có nút Nhận phòng/Hủy phiếu được bật. Khi thao tác không thành công phải có thông báo, dữ liệu không chuyển trạng thái một phần.

## Đặt dịch vụ

Biên dịch thêm `test/TestDatDichVu.java` cùng `TestDatPhong.java`, chạy `java -cp 'bin;lib/*' test.TestDatDichVu`.

Kiểm tra thêm/cộng/xóa dịch vụ, phòng phải thuộc phiếu, số lượng 1–1000 và tổng không quá 1000, giới hạn xóa trong 2 phút; chuyển sang hóa đơn khi nhận phòng; không thay đổi phiếu đã hủy hoặc hóa đơn đã thanh toán.

Giao diện: **Xử lý → Đặt dịch vụ → chọn phiếu → Thêm dịch vụ**. Chọn phòng, dịch vụ, số lượng rồi bấm Thêm. Chọn dòng trong bảng để xóa. **Xem chi tiết** phải hiển thị đúng cả dịch vụ đặt trước và dịch vụ trong hóa đơn.
