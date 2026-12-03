# User Stories - TalentLink

## Vai trò: Sinh viên

### US-SV-01: Đăng ký tài khoản
**Là** sinh viên, **tôi muốn** đăng ký tài khoản với email và thông tin cá nhân, **để** tạo hồ sơ năng lực trên hệ thống.

**Tiêu chí chấp nhận:**
- Form đăng ký có các trường: họ tên, email, mật khẩu, xác nhận mật khẩu, số điện thoại
- Email phải hợp lệ và chưa được sử dụng
- Mật khẩu tối thiểu 8 ký tự, có chữ hoa, chữ thường và số
- Sau khi đăng ký thành công, hiển thị thông báo và chuyển đến trang đăng nhập
- Dữ liệu được lưu vào bảng users và profiles

### US-SV-02: Đăng nhập
**Là** sinh viên, **tôi muốn** đăng nhập bằng email và mật khẩu, **để** truy cập vào hồ sơ cá nhân và tìm kiếm việc làm.

**Tiêu chí chấp nhận:**
- Form đăng nhập có trường email và mật khẩu
- Hiển thị lỗi nếu email hoặc mật khẩu không đúng
- Sau khi đăng nhập thành công, chuyển đến trang dashboard sinh viên
- Có tùy chọn "Ghi nhớ đăng nhập"
- Có link "Quên mật khẩu?"

### US-SV-03: Xem và chỉnh sửa hồ sơ cá nhân
**Là** sinh viên, **tôi muốn** xem và chỉnh sửa hồ sơ cá nhân, **để** cập nhật thông tin năng lực và kinh nghiệm.

**Tiêu chí chấp nhận:**
- Hiển thị đầy đủ thông tin: họ tên, email, số điện thoại, ngày sinh, giới tính, địa chỉ
- Có thể upload ảnh đại diện
- Có phần giới thiệu bản thân (textarea)
- Có thể thêm/xóa/sửa kỹ năng với mức độ (Beginner/Intermediate/Advanced/Expert)
- Sau khi lưu, hiển thị thông báo thành công

### US-SV-04: Tìm kiếm việc làm
**Là** sinh viên, **tôi muốn** tìm kiếm và lọc tin tuyển dụng, **để** tìm công việc phù hợp với năng lực.

**Tiêu chí chấp nhận:**
- Có ô tìm kiếm theo từ khóa (tên vị trí, công ty)
- Có bộ lọc: địa điểm, loại hình việc làm (full-time/part-time/intern), mức lương
- Hiển thị danh sách tin tuyển dụng với thông tin: tiêu đề, công ty, địa điểm, ngày đăng
- Phân trang kết quả tìm kiếm
- Click vào tin để xem chi tiết

### US-SV-05: Ứng tuyển việc làm
**Là** sinh viên, **tôi muốn** ứng tuyển vào vị trí tuyển dụng, **để** nộp hồ sơ cho nhà tuyển dụng.

**Tiêu chí chấp nhận:**
- Trên trang chi tiết tin tuyển dụng có nút "Ứng tuyển"
- Form ứng tuyển có: thư ngỏ (cover letter), upload CV (PDF)
- Không thể ứng tuyển lại vị trí đã ứng tuyển
- Sau khi ứng tuyển, hiển thị thông báo thành công
- Trạng thái đơn: Pending/Reviewed/Interview/Rejected/Accepted

---

## Vai trò: Nhà tuyển dụng (NTD)

### US-NTD-01: Đăng ký tài khoản doanh nghiệp
**Là** nhà tuyển dụng, **tôi muốn** đăng ký tài khoản với thông tin công ty, **để** đăng tin tuyển dụng và tìm kiếm ứng viên.

**Tiêu chí chấp nhận:**
- Form đăng ký có: tên công ty, email doanh nghiệp, mật khẩu, số điện thoại, địa chỉ công ty, website
- Email phải là email doanh nghiệp (không dùng gmail/yahoo)
- Sau khi đăng ký, tài khoản ở trạng thái "Chờ duyệt"
- Admin phải duyệt tài khoản trước khi sử dụng

### US-NTD-02: Đăng tin tuyển dụng
**Là** nhà tuyển dụng, **tôi muốn** đăng tin tuyển dụng mới, **để** tìm kiếm ứng viên phù hợp.

**Tiêu chí chấp nhận:**
- Form đăng tin có: tiêu đề vị trí, mô tả công việc, yêu cầu, mức lương, địa điểm, loại hình việc làm
- Có thể upload logo công ty
- Sau khi đăng, tin ở trạng thái "Open"
- Có thể chỉnh sửa/xóa tin đã đăng
- Hiển thị số lượng ứng viên đã ứng tuyển

### US-NTD-03: Tìm kiếm ứng viên
**Là** nhà tuyển dụng, **tôi muốn** tìm kiếm và lọc hồ sơ ứng viên, **để** tìm người phù hợp với vị trí tuyển dụng.

**Tiêu chí chấp nhận:**
- Có ô tìm kiếm theo từ khóa (kỹ năng, tên ứng viên)
- Có bộ lọc: kỹ năng, kinh nghiệm, địa điểm
- Hiển thị danh sách ứng viên với: ảnh đại diện, họ tên, kỹ năng chính, ngày cập nhật hồ sơ
- Click vào để xem chi tiết hồ sơ

### US-NTD-04: Xem chi tiết ứng viên
**Là** nhà tuyển dụng, **tôi muốn** xem chi tiết hồ sơ ứng viên, **để** đánh giá năng lực và quyết định mời phỏng vấn.

**Tiêu chí chấp nhận:**
- Hiển thị đầy đủ thông tin: ảnh đại diện, họ tên, email, số điện thoại, giới thiệu bản thân
- Hiển thị danh sách kỹ năng với mức độ
- Có thể download CV (nếu ứng viên đã upload)
- Có nút "Mời phỏng vấn" và "Từ chối"

### US-NTD-05: Mời phỏng vấn
**Là** nhà tuyển dụng, **tôi muốn** mời ứng viên phỏng vấn, **để** sắp xếp buổi phỏng vấn.

**Tiêu chí chấp nhận:**
- Trên trang chi tiết ứng viên có nút "Mời phỏng vấn"
- Form mời phỏng vấn có: ngày giờ dự kiến, hình thức (online/offline), ghi chú
- Gửi email thông báo cho ứng viên
- Trạng thái đơn chuyển sang "Interview"
- Có thể hủy lời mời phỏng vấn

---

## Vai trò: Admin

### US-AD-01: Quản trị tài khoản người dùng
**Là** admin, **tôi muốn** xem và quản lý tất cả tài khoản, **để** duy trì hệ thống hoạt động bình thường.

**Tiêu chí chấp nhận:**
- Hiển thị danh sách tất cả users với: username, email, role, trạng thái, ngày tạo
- Có thể tìm kiếm theo username/email
- Có thể khóa/mở khóa tài khoản
- Có thể xóa tài khoản (soft delete)
- Có thể thay đổi role (Student/Recruiter/Admin)

### US-AD-02: Duyệt tài khoản nhà tuyển dụng
**Là** admin, **tôi muốn** duyệt tài khoản nhà tuyển dụng mới đăng ký, **để** đảm bảo chỉ doanh nghiệp hợp lệ được sử dụng hệ thống.

**Tiêu chí chấp nhận:**
- Hiển thị danh sách tài khoản chờ duyệt
- Hiển thị thông tin công ty: tên, email, địa chỉ, website
- Có nút "Duyệt" và "Từ chối"
- Sau khi duyệt, tài khoản chuyển sang trạng thái "Active"
- Gửi email thông báo kết quả duyệt

### US-AD-03: Xem thống kê hệ thống
**Là** admin, **tôi muốn** xem thống kê tổng quan hệ thống, **để** theo dõi hoạt động và đưa ra quyết định.

**Tiêu chí chấp nhận:**
- Hiển thị số liệu: tổng số sinh viên, tổng số nhà tuyển dụng, tổng số tin tuyển dụng, tổng số đơn ứng tuyển
- Biểu đồ số lượng đăng ký theo tháng
- Biểu đồ trạng thái đơn ứng tuyển (Pending/Interview/Accepted/Rejected)
- Có thể lọc theo khoảng thời gian

### US-AD-04: Quản lý danh mục kỹ năng
**Là** admin, **tôi muốn** quản lý danh sách kỹ năng, **để** chuẩn hóa dữ liệu và dễ dàng tìm kiếm.

**Tiêu chí chấp nhận:**
- Hiển thị danh sách kỹ năng hiện có
- Có thể thêm kỹ năng mới (tên, danh mục: Technical/Soft Skill/Language)
- Có thể chỉnh sửa tên kỹ năng
- Có thể xóa kỹ năng (nếu không có ai sử dụng)
- Tìm kiếm kỹ năng theo tên

### US-AD-05: Quản lý tin tuyển dụng
**Là** admin, **tôi muốn** xem và quản lý tất cả tin tuyển dụng, **để** đảm bảo nội dung phù hợp và không vi phạm quy định.

**Tiêu chí chấp nhận:**
- Hiển thị danh sách tất cả tin tuyển dụng với: tiêu đề, công ty, ngày đăng, trạng thái, số ứng viên
- Có thể tìm kiếm theo tiêu đề/công ty
- Có thể ẩn tin vi phạm
- Có thể xóa tin
- Xem chi tiết tin và thông tin công ty đăng tin