# Kiểm tra chức năng

Dùng **database thử riêng**, có chữ `Test` trong tên. Không chạy test trên dữ liệu thật. Các lớp test tạo dữ liệu có mã riêng rồi dọn các bản ghi đó sau khi chạy.

Chạy toàn bộ sau khi đặt `HOTEL_DB_URL` và tài khoản SQL có sẵn:

```powershell
powershell -ExecutionPolicy Bypass -File test.ps1
```

Dùng `-SkipGui` nếu máy không có desktop để dựng các cửa sổ ẩn. Test giao diện kiểm tra sự kiện menu, panel, quyền hiển thị menu và xuất ảnh vào `test-output` (không đưa dữ liệu thử này vào Git). Các ca thu/hoàn tiền là kiểm tra trạng thái/số tiền trong database, không giao dịch tiền thật. Nút In được nối với hộp thoại in của Java; chưa kiểm tra máy in vật lý.

## Kết quả kiểm tra ngày 10/12/2026

Biên dịch toàn bộ bằng JDK 21 với `--release 17`; chạy trên SQL Server với database thử tạo từ script gốc và migration bổ sung.

| Bộ kiểm tra | Điểm kiểm tra đạt |
|---|---:|
| TestDatPhong | 20 |
| TestDatDichVu | 18 |
| TestThanhToan | 29 |
| TestKhuyenMai | 35 |
| TestTaiKhoan | 13 |
| TestTimKiem | 15 |
| TestThongKeKhachHang | 8 |
| TestTaoDatPhong | 24 |
| TestGiaoDien | 51 |
| Tổng | 213 |

Các con số là các bước khẳng định tự động trong chín chương trình test, không phải số tính năng của ứng dụng. TestGiaoDien kiểm tra đúng lớp màn hình ứng với từng menu và mở chi tiết có dịch vụ từ dialog sơ đồ phòng.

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

## Hóa đơn / Trả phòng

Chạy `test.TestThanhToan` sau khi biên dịch các lớp trong `test`. Các ca gồm: nhiều phòng và nhiều dịch vụ không cộng lặp; tiền phòng theo số đêm (tối thiểu 1); xem trước tổng tiền; phụ thu các mốc 12h/15h/18h và trả muộn nhiều ngày; sai số tiền phải rollback; thanh toán hai lần bị từ chối; lưu giờ trả thực tế; doanh thu chỉ tính hóa đơn đã thanh toán theo ngày thanh toán; tháng 2 có đúng 28/29 ngày; trả phòng chuyển chờ dọn và xác nhận dọn xong chuyển sẵn sàng.

Giao diện: **Xử lý → Hóa đơn**, tìm bằng mã hóa đơn/mã phiếu/tên khách, chọn dòng → **Xem chi tiết / Thanh toán trả phòng**. Có thể mở hóa đơn từ thẻ phiếu đã nhận. Nút thanh toán hiển thị tổng tiền gồm phụ thu trước khi xác nhận; hóa đơn đã thanh toán chỉ được xem/in.

Quy tắc giữ đơn giản cho bài: ngày thuê tính theo chênh lệch ngày nhận/hẹn trả, tối thiểu một đêm; không tự giảm số đêm đã đặt khi trả sớm. Trả sau giờ hẹn mới xét phụ thu: sau 12h đến 15h là 30%, sau 15h đến 18h là 50%, sau 18h là 100%, cộng các ngày trả trễ. Thuế dùng tỷ lệ lưu trong hóa đơn. Thống kê dùng cùng phép tính với chi tiết hóa đơn, không nhân cứng 1.1.

## Khuyến mãi

Chạy `test.TestKhuyenMai`. Kiểm tra tên, kiểu giảm phần trăm hoặc số tiền, tỷ lệ không quá 100%, khoảng ngày; thêm/sửa/xóa/tìm mã; không sửa/xóa mã đã sử dụng; mã hết hạn bị chặn; thay/loại bỏ mã tính lại tổng tiền; giảm đúng phạm vi hóa đơn/phòng/dịch vụ, không vượt tiền của phạm vi đó; không đổi mã sau thanh toán. Kiểm tra cả mã 200.000 VNĐ có trong script gốc.

Giao diện: **Danh mục → Khuyến mãi**. Bấm Làm mới để thêm mã; chọn dòng để sửa hoặc xóa. Chọn rõ kiểu giảm **Phần trăm** hoặc **Số tiền**. Trong **Chi tiết hóa đơn**, chọn mã còn hiệu lực và bấm **Áp dụng / Bỏ mã**. Một hóa đơn áp dụng một mã ở luồng mới. Giảm giá được tính trước thuế, theo loại khuyến mãi.

Migration bổ sung kiểu giảm và chuyển các giá trị cũ lớn hơn 100 thành số tiền, theo mã 200k/100k trong script gốc. Schema chưa có trường điều kiện số phòng/số đêm/giá trị tối thiểu. Nội dung tên của một số mã mẫu có mô tả điều kiện nhưng không phải quy tắc được máy tự xử lý. Khi tạo mã mới, dùng tên đúng với quy tắc phần mềm đang hỗ trợ.

## Tài khoản

Chạy `test.TestTaiKhoan`: đăng nhập đúng/sai, xem thông tin không trả mật khẩu, đổi mật khẩu cần mật khẩu hiện tại, kiểm tra độ dài/nhập lại, mật khẩu cũ mất hiệu lực, tài khoản ngừng hoạt động không được đăng nhập hoặc đổi mật khẩu. Test chỉ tạo một bản ghi nhân viên trong database thử, không tạo tài khoản đăng nhập của SQL Server.

Giao diện: **Hệ thống → Tài khoản** để xem tài khoản đang đăng nhập và đổi mật khẩu. **Trợ giúp** có hướng dẫn các bước sử dụng. Khi đăng xuất phải xóa thông tin nhân viên trong phiên.

Phần tài khoản giữ cấu trúc bảng và cách lưu của bài cũ. Đây là ứng dụng học tập chạy local; chưa chuyển mật khẩu sang dạng băm.

## Tìm kiếm

Chạy `test.TestTimKiem` để kiểm tra tìm theo mã/điện thoại/CCCD, lọc nhân viên đang làm/đã nghỉ, không tải mật khẩu vào bảng kết quả, dùng tham số SQL và thao tác Enter trên panel Swing.

Giao diện **Tìm kiếm → Khách hàng** nay nằm ngay trong cửa sổ chính, không mở cửa sổ độc lập có menu lặp. **Tìm kiếm → Nhân viên** dành cho quản lý, có bộ lọc trạng thái. Bảng chỉ đọc; có thể bấm tiêu đề cột để sắp xếp.

## Thống kê khách hàng

Chạy `test.TestThongKeKhachHang`: bỏ qua hóa đơn chưa thanh toán; đếm hóa đơn, cộng chi tiêu đúng theo năm thanh toán; lọc năm khác và tất cả năm; tổng chi tiêu của khách phải bằng doanh thu cùng năm.

Giao diện **Thống kê → Khách hàng** có bảng riêng, lọc năm, tìm mã/tên khách và tổng hợp số khách/số hóa đơn/số tiền. Chỉ khách đã thanh toán xuất hiện; bảng sắp giảm dần theo tổng chi tiêu, có thể bấm cột để sắp xếp lại. Nút Thống kê/Làm mới lấy dữ liệu mới từ SQL Server.

## Tạo phiếu, giá phòng và tiền cọc

Chạy `test.TestTaoDatPhong`: phòng trống/trùng lịch, cọc 70%, báo giá thay đổi, khách mới và lỗi dịch vụ giữa chừng phải rollback toàn bộ; đặt trước chưa tạo hóa đơn, nhận ngay tạo đủ hóa đơn/dịch vụ; giữ giá phòng tại thời điểm đặt dù giá niêm yết đổi; lưu cọc, trừ cọc khỏi phần cần thu và tính tiền dư cần hoàn; hủy có cọc phải xác nhận hoàn cọc.

Giao diện **Xử lý → Đặt phòng** vẫn dùng màn hình và thao tác cũ. Khi đặt trước, xác nhận **đã nhận cọc** mới lưu. Chỉ hiện thành công sau khi lưu đủ dữ liệu. Hóa đơn thể hiện tổng tiền, cọc đã thu và phần còn phải thu/hoàn lại. Doanh thu là giá trị hóa đơn sau giảm giá và thuế, không trừ cọc lần nữa. Mọi thao tác thu/hoàn trong bài là xác nhận tiền mặt do nhân viên thực hiện, không gọi cổng thanh toán.

Với phiếu cũ không có dữ liệu cọc/giá tại lúc đặt, migration mặc định cọc 0 và giữ giá dự phòng theo loại phòng. Không tự suy đoán khoản cọc đã thu trong lịch sử. Các phiếu tạo qua luồng mới lưu giá phòng và tiền cọc rõ ràng.

## Kiểm tra sơ đồ phòng và các menu

Bấm một phòng đang đặt trước/đang sử dụng để mở đúng phiếu theo phòng và khoảng thời gian. Màn hình này dùng chung các thao tác nhận/hủy/dịch vụ/hóa đơn với màn hình tìm phiếu, tránh hai cách lưu dữ liệu khác nhau. Sau khi đóng phiếu, sơ đồ phòng tải lại trạng thái.

`TestGiaoDien` tạo cửa sổ ẩn, kiểm tra các mục menu có sự kiện, mở panel, mở các dialog mới và dựng ảnh không trống; kiểm tra nhân viên thường không thấy menu quản lý/tìm nhân viên và quản lý khuyến mãi. Cần chạy trên Windows có desktop. Đây là kiểm tra Swing tự động, không thay thế việc kiểm tra thủ công mọi nút của các màn hình cũ.
