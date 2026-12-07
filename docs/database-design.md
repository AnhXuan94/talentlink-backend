# Thiết kế CSDL - TalentLink

## Tổng quan
Hệ thống TalentLink gồm 14 bảng chính, được thiết kế theo mô hình quan hệ để quản lý người dùng, hồ sơ, tuyển dụng và tương tác.

---

## Danh sách bảng

### 1. users (Bảng người dùng)
**Mô tả**: Lưu thông tin đăng nhập và vai trò của tất cả người dùng trong hệ thống.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| username | VARCHAR(50) | NOT NULL, UNIQUE | Tên đăng nhập |
| password | VARCHAR(255) | NOT NULL | Mật khẩu (đã mã hóa BCrypt) |
| email | VARCHAR(100) | NOT NULL, UNIQUE | Email |
| full_name | VARCHAR(100) | NOT NULL | Họ và tên đầy đủ |
| role | VARCHAR(20) | NOT NULL | Vai trò: STUDENT, RECRUITER, ADMIN |
| is_active | BOOLEAN | DEFAULT TRUE | Trạng thái kích hoạt |
| is_locked | BOOLEAN | DEFAULT FALSE | Trạng thái khóa |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian tạo |
| updated_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP ON UPDATE | Thời gian cập nhật |

**Index chính**:
- PRIMARY KEY (id)
- UNIQUE INDEX (username)
- UNIQUE INDEX (email)
- INDEX (role) - để lọc theo vai trò nhanh

**Khoá ngoại**: Không có

---

### 2. profiles (Bảng hồ sơ sinh viên)
**Mô tả**: Lưu thông tin chi tiết hồ sơ của sinh viên.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| user_id | BIGINT | NOT NULL, UNIQUE, FOREIGN KEY | Liên kết với users.id |
| phone | VARCHAR(20) | | Số điện thoại |
| address | TEXT | | Địa chỉ |
| date_of_birth | DATE | | Ngày sinh |
| gender | VARCHAR(10) | | Giới tính: MALE, FEMALE, OTHER |
| avatar_url | VARCHAR(255) | | URL ảnh đại diện |
| introduction | TEXT | | Giới thiệu bản thân |
| gpa | DECIMAL(3,2) | | Điểm trung bình |
| major | VARCHAR(100) | | Chuyên ngành |
| university | VARCHAR(200) | | Trường đại học |
| graduation_year | INT | | Năm tốt nghiệp |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian tạo |
| updated_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP ON UPDATE | Thời gian cập nhật |

**Index chính**:
- PRIMARY KEY (id)
- UNIQUE INDEX (user_id)
- INDEX (major) - để tìm kiếm theo chuyên ngành
- INDEX (university) - để lọc theo trường

**Khoá ngoại**:
- FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE

---

### 3. educations (Bảng học vấn)
**Mô tả**: Lưu thông tin học vấn của sinh viên (có thể có nhiều mục).

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| profile_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với profiles.id |
| school_name | VARCHAR(200) | NOT NULL | Tên trường |
| degree | VARCHAR(100) | | Bằng cấp |
| major | VARCHAR(100) | | Chuyên ngành |
| start_date | DATE | | Ngày bắt đầu |
| end_date | DATE | | Ngày kết thúc |
| gpa | DECIMAL(3,2) | | Điểm trung bình |
| description | TEXT | | Mô tả thêm |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (profile_id) - để lấy danh sách học vấn của profile

**Khoá ngoại**:
- FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE

---

### 4. skills (Bảng kỹ năng)
**Mô tả**: Danh mục các kỹ năng có trong hệ thống.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| name | VARCHAR(100) | NOT NULL, UNIQUE | Tên kỹ năng |
| category | VARCHAR(50) | | Danh mục: Technical, Soft Skill, Language |

**Index chính**:
- PRIMARY KEY (id)
- UNIQUE INDEX (name)
- INDEX (category) - để lọc theo danh mục

**Khoá ngoại**: Không có

---

### 5. profile_skills (Bảng kỹ năng của profile)
**Mô tả**: Liên kết nhiều-nhiều giữa profiles và skills, lưu mức độ thành thạo.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| profile_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với profiles.id |
| skill_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với skills.id |
| level | INT | NOT NULL, CHECK (1-5) | Mức độ: 1-5 |

**Index chính**:
- PRIMARY KEY (profile_id, skill_id)
- INDEX (skill_id) - để tìm profiles có kỹ năng này

**Khoá ngoại**:
- FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE
- FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE

---

### 6. projects (Bảng dự án)
**Mô tả**: Lưu thông tin các dự án mà sinh viên đã tham gia.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| profile_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với profiles.id |
| name | VARCHAR(200) | NOT NULL | Tên dự án |
| description | TEXT | | Mô tả dự án |
| start_date | DATE | | Ngày bắt đầu |
| end_date | DATE | | Ngày kết thúc |
| role | VARCHAR(100) | | Vai trò trong dự án |
| technologies | VARCHAR(255) | | Công nghệ sử dụng |
| link | VARCHAR(255) | | Link dự án (GitHub, demo...) |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (profile_id) - để lấy danh sách dự án của profile

**Khoá ngoại**:
- FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE

---

### 7. certificates (Bảng chứng chỉ)
**Mô tả**: Lưu thông tin chứng chỉ của sinh viên.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| profile_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với profiles.id |
| name | VARCHAR(200) | NOT NULL | Tên chứng chỉ |
| issuer | VARCHAR(200) | | Tổ chức cấp |
| issue_date | DATE | | Ngày cấp |
| expiry_date | DATE | | Ngày hết hạn |
| certificate_url | VARCHAR(255) | | Link chứng chỉ |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (profile_id) - để lấy danh sách chứng chỉ của profile

**Khoá ngoại**:
- FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE

---

### 8. companies (Bảng công ty)
**Mô tả**: Lưu thông tin công ty tuyển dụng.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| name | VARCHAR(200) | NOT NULL | Tên công ty |
| logo_url | VARCHAR(255) | | URL logo |
| description | TEXT | | Mô tả công ty |
| website | VARCHAR(255) | | Website |
| address | TEXT | | Địa chỉ |
| industry | VARCHAR(100) | | Ngành nghề |
| company_size | VARCHAR(50) | | Quy mô: Small, Medium, Large |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian tạo |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (industry) - để lọc theo ngành
- INDEX (company_size) - để lọc theo quy mô

**Khoá ngoại**: Không có

---

### 9. job_posts (Bảng tin tuyển dụng)
**Mô tả**: Lưu thông tin tin tuyển dụng.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| company_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với companies.id |
| title | VARCHAR(200) | NOT NULL | Tiêu đề vị trí |
| description | TEXT | | Mô tả công việc |
| requirements | TEXT | | Yêu cầu |
| salary_range | VARCHAR(100) | | Mức lương |
| location | VARCHAR(200) | | Địa điểm |
| job_type | VARCHAR(50) | | Loại: Full-time, Part-time, Intern |
| status | VARCHAR(20) | DEFAULT 'OPEN' | Trạng thái: OPEN, CLOSED |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian tạo |
| updated_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP ON UPDATE | Thời gian cập nhật |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (company_id) - để lấy tin của công ty
- INDEX (status) - để lọc tin đang mở
- INDEX (job_type) - để lọc theo loại
- FULLTEXT INDEX (title, description) - để tìm kiếm full-text

**Khoá ngoại**:
- FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE

---

### 10. applications (Bảng đơn ứng tuyển)
**Mô tả**: Lưu thông tin đơn ứng tuyển của sinh viên vào vị trí.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| job_post_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với job_posts.id |
| profile_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với profiles.id |
| cover_letter | TEXT | | Thư ngỏ |
| cv_url | VARCHAR(255) | | Link CV |
| status | VARCHAR(20) | DEFAULT 'PENDING' | Trạng thái: PENDING, REVIEWED, INTERVIEW, ACCEPTED, REJECTED |
| applied_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian ứng tuyển |
| updated_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP ON UPDATE | Thời gian cập nhật |

**Index chính**:
- PRIMARY KEY (id)
- UNIQUE INDEX (job_post_id, profile_id) - không ứng tuyển 2 lần
- INDEX (status) - để lọc theo trạng thái
- INDEX (profile_id) - để lấy đơn của profile

**Khoá ngoại**:
- FOREIGN KEY (job_post_id) REFERENCES job_posts(id) ON DELETE CASCADE
- FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE

---

### 11. shortlists (Bảng danh sách rút gọn)
**Mô tả**: Nhà tuyển dụng lưu các ứng viên tiềm năng vào danh sách ngắn.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| company_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với companies.id |
| profile_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với profiles.id |
| notes | TEXT | | Ghi chú |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian thêm |

**Index chính**:
- PRIMARY KEY (id)
- UNIQUE INDEX (company_id, profile_id) - không thêm 2 lần
- INDEX (company_id) - để lấy danh sách của công ty

**Khoá ngoại**:
- FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
- FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE

---

### 12. interview_requests (Bảng yêu cầu phỏng vấn)
**Mô tả**: Lưu thông tin yêu cầu phỏng vấn từ nhà tuyển dụng.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| application_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với applications.id |
| company_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với companies.id |
| interview_date | DATETIME | NOT NULL | Ngày giờ phỏng vấn |
| location | VARCHAR(200) | | Địa điểm/Link online |
| interview_type | VARCHAR(50) | | Loại: Online, Offline |
| status | VARCHAR(20) | DEFAULT 'PENDING' | Trạng thái: PENDING, CONFIRMED, COMPLETED, CANCELLED |
| notes | TEXT | | Ghi chú |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian tạo |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (application_id) - để lấy yêu cầu của đơn
- INDEX (company_id) - để lấy yêu cầu của công ty
- INDEX (status) - để lọc theo trạng thái

**Khoá ngoại**:
- FOREIGN KEY (application_id) REFERENCES applications(id) ON DELETE CASCADE
- FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE

---

### 13. profile_reviews (Bảng lịch sử duyệt hồ sơ)
**Mô tả**: Lưu lịch sử admin duyệt hồ sơ sinh viên.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| profile_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với profiles.id |
| admin_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với users.id (admin) |
| action | VARCHAR(20) | NOT NULL | Hành động: APPROVED, REJECTED, REQUEST_CHANGES |
| comment | TEXT | | Bình luận |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian duyệt |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (profile_id) - để lấy lịch sử của profile
- INDEX (admin_id) - để lấy lịch sử duyệt của admin

**Khoá ngoại**:
- FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE
- FOREIGN KEY (admin_id) REFERENCES users(id) ON DELETE CASCADE

---

### 14. notifications (Bảng thông báo)
**Mô tả**: Lưu thông báo cho người dùng.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| user_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với users.id |
| title | VARCHAR(200) | NOT NULL | Tiêu đề thông báo |
| message | TEXT | NOT NULL | Nội dung |
| type | VARCHAR(50) | | Loại: APPLICATION, INTERVIEW, SYSTEM |
| is_read | BOOLEAN | DEFAULT FALSE | Đã đọc chưa |
| link | VARCHAR(255) | | Link liên kết |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian tạo |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (user_id) - để lấy thông báo của user
- INDEX (is_read) - để lọc thông báo chưa đọc

**Khoá ngoại**:
- FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE

---

### 15. profile_views (Bảng lượt xem hồ sơ)
**Mô tả**: Theo dõi ai đã xem hồ sơ của sinh viên.

| Cột | Kiểu dữ liệu | Ràng buộc | Mô tả |
|-----|-------------|-----------|-------|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | ID duy nhất |
| profile_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với profiles.id |
| viewer_id | BIGINT | NOT NULL, FOREIGN KEY | Liên kết với users.id (người xem) |
| viewed_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Thời gian xem |

**Index chính**:
- PRIMARY KEY (id)
- INDEX (profile_id) - để đếm lượt xem của profile
- INDEX (viewer_id) - để lấy lịch sử xem của user
- UNIQUE INDEX (profile_id, viewer_id, viewed_at) - tránh trùng lặp

**Khoá ngoại**:
- FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE
- FOREIGN KEY (viewer_id) REFERENCES users(id) ON DELETE CASCADE

---

## Sơ đồ quan hệ
