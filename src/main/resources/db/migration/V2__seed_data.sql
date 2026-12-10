-- ============================================
-- V2: SEED DU LIEU MAU
-- ============================================

-- 1. ADMIN
INSERT INTO users (username, password, email, full_name, role, is_active, is_locked) VALUES
    ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'admin@talentlink.com', 'Nguyen Van Admin', 'ADMIN', TRUE, FALSE);

-- 2. COMPANIES (3 cong ty)
INSERT INTO companies (name, logo_url, description, website, address, industry, company_size) VALUES
                                                                                                  ('Cong ty TNHH Cong Nghe ABC', 'https://via.placeholder.com/150', 'Cong ty phat trien phan mem', 'https://abc-tech.com', '123 Nguyen Hue, Q1, TP.HCM', 'IT', 'Medium'),
                                                                                                  ('Cong ty CP Giai Phap So XYZ', 'https://via.placeholder.com/150', 'Chuyen doi so', 'https://xyz-solutions.com', '456 Le Loi, Ha Noi', 'Consulting', 'Large'),
                                                                                                  ('Cong ty TNHH Thuong Mai DEF', 'https://via.placeholder.com/150', 'Thuong mai dien tu', 'https://def-commerce.com', '789 Vo Van Kiet, Q5, TP.HCM', 'E-commerce', 'Small');

-- 3. SINH VIEN (15 tai khoan + profile)
INSERT INTO users (username, password, email, full_name, role, is_active, is_locked) VALUES
                                                                                         ('student01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student01@example.com', 'Nguyen Van An', 'STUDENT', TRUE, FALSE),
                                                                                         ('student02', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student02@example.com', 'Tran Thi Binh', 'STUDENT', TRUE, FALSE),
                                                                                         ('student03', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student03@example.com', 'Le Van Cuong', 'STUDENT', TRUE, FALSE),
                                                                                         ('student04', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student04@example.com', 'Pham Thi Dung', 'STUDENT', TRUE, FALSE),
                                                                                         ('student05', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student05@example.com', 'Vu Van Em', 'STUDENT', TRUE, FALSE),
                                                                                         ('student06', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student06@example.com', 'Hoang Thi Phuong', 'STUDENT', TRUE, FALSE),
                                                                                         ('student07', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student07@example.com', 'Do Van Giang', 'STUDENT', TRUE, FALSE),
                                                                                         ('student08', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student08@example.com', 'Ngo Thi Hoa', 'STUDENT', TRUE, FALSE),
                                                                                         ('student09', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student09@example.com', 'Bui Van Khoa', 'STUDENT', TRUE, FALSE),
                                                                                         ('student10', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student10@example.com', 'Dang Thi Lan', 'STUDENT', TRUE, FALSE),
                                                                                         ('student11', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student11@example.com', 'Trinh Van Minh', 'STUDENT', TRUE, FALSE),
                                                                                         ('student12', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student12@example.com', 'Luong Thi Nga', 'STUDENT', TRUE, FALSE),
                                                                                         ('student13', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student13@example.com', 'Ma Van Oanh', 'STUDENT', TRUE, FALSE),
                                                                                         ('student14', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student14@example.com', 'Ton Thi Phuong', 'STUDENT', TRUE, FALSE),
                                                                                         ('student15', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student15@example.com', 'Uong Van Quan', 'STUDENT', TRUE, FALSE);

-- Profiles cho 15 sinh vien (user_id = id cua user tu 2 den 16)
INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction, gpa, major, university, graduation_year) VALUES
                                                                                                                                 (2, '0901111111', '10 Nguyen Trai, Ha Noi', '2000-01-15', 'MALE', 'Sinh vien CNTT', 8.50, 'Cong nghe thong tin', 'Dai học Bach Khoa', 2024),
                                                                                                                                 (3, '0902222222', '20 Le Loi, TP.HCM', '2001-03-20', 'FEMALE', 'Sinh vien QTKD', 7.80, 'Quan tri kinh doanh', 'Dai học Kinh te', 2025),
                                                                                                                                 (4, '0903333333', '30 Tran Hung Dao, Da Nang', '1999-07-10', 'MALE', 'Sinh vien KTPM', 9.00, 'Ky thuat phan mem', 'Dai học Bach Khoa', 2023),
                                                                                                                                 (5, '0904444444', '40 Hoang Hoa Tham, Ha Noi', '2000-11-25', 'FEMALE', 'Sinh vien TKDH', 8.20, 'Thiet ke do hoa', 'Dai học My thuat', 2024),
                                                                                                                                 (6, '0905555555', '50 Nguyen Hue, TP.HCM', '2001-05-30', 'MALE', 'Sinh vien KHMT', 7.50, 'Khoa hoc may tinh', 'Dai học Khoa hoc Tu nhien', 2025),
                                                                                                                                 (7, '0906666666', '60 Vo Thi Sau, Ha Noi', '2000-09-15', 'FEMALE', 'Sinh vien CNTT', 8.70, 'Cong nghe thong tin', 'Dai học Bach Khoa', 2024),
                                                                                                                                 (8, '0907777777', '70 Ly Thuong Kiet, Da Nang', '1999-12-05', 'MALE', 'Sinh vien HTTT', 7.90, 'He thong thong tin', 'Dai học Kinh te', 2023),
                                                                                                                                 (9, '0908888888', '80 Ba Trieu, TP.HCM', '2001-02-14', 'FEMALE', 'Sinh vien QTKD', 8.10, 'Quan tri kinh doanh', 'Dai học Kinh te', 2025),
                                                                                                                                 (10, '0909999999', '90 Dien Bien Phu, Ha Noi', '2000-06-20', 'MALE', 'Sinh vien KTMT', 7.60, 'Ky thuat may tinh', 'Dai học Bach Khoa', 2024),
                                                                                                                                 (11, '0910000000', '100 Nguyen Chi Thanh, TP.HCM', '2001-08-10', 'FEMALE', 'Sinh vien CNPM', 8.40, 'Cong nghe phan mem', 'Dai học Khoa hoc Tu nhien', 2025),
                                                                                                                                 (12, '0911111111', '110 Tran Phu, Da Nang', '1999-10-25', 'MALE', 'Sinh vien ATTT', 8.80, 'An toan thong tin', 'Dai học Bach Khoa', 2023),
                                                                                                                                 (13, '0912222222', '120 Le Duan, Ha Noi', '2000-04-18', 'FEMALE', 'Sinh vien TMĐT', 7.70, 'Thuong mai dien tu', 'Dai học Kinh te', 2024),
                                                                                                                                 (14, '0913333333', '130 Hung Vuong, TP.HCM', '2001-07-22', 'MALE', 'Sinh vien AI', 9.20, 'Tri tue nhan tao', 'Dai học Khoa hoc Tu nhien', 2025),
                                                                                                                                 (15, '0914444444', '140 Nguyen Van Linh, Da Nang', '2000-12-08', 'FEMALE', 'Sinhvien KHDL', 8.30, 'Khoa hoc du lieu', 'Dai học Bach Khoa', 2024),
                                                                                                                                 (16, '0915555555', '150 Cach Mang Thang 8, Ha Noi', '1999-09-30', 'MALE', 'Sinh vien Mang', 7.40, 'Mang may tinh', 'Dai học Bach Khoa', 2023);

-- 4. KY NANG (30 ky nang)
INSERT INTO skills (name, category) VALUES
                                        ('Java', 'Technical'), ('Python', 'Technical'), ('JavaScript', 'Technical'),
                                        ('TypeScript', 'Technical'), ('C++', 'Technical'), ('C#', 'Technical'),
                                        ('PHP', 'Technical'), ('Ruby', 'Technical'), ('Go', 'Technical'), ('Rust', 'Technical'),
                                        ('React', 'Technical'), ('Angular', 'Technical'), ('Vue.js', 'Technical'),
                                        ('Spring Boot', 'Technical'), ('Node.js', 'Technical'), ('Django', 'Technical'),
                                        ('Laravel', 'Technical'), ('MySQL', 'Technical'), ('PostgreSQL', 'Technical'),
                                        ('MongoDB', 'Technical'), ('Redis', 'Technical'), ('Docker', 'Technical'),
                                        ('Kubernetes', 'Technical'), ('AWS', 'Technical'), ('Git', 'Technical'),
                                        ('Communication', 'Soft Skill'), ('Teamwork', 'Soft Skill'), ('Problem Solving', 'Soft Skill'),
                                        ('English', 'Language'), ('Japanese', 'Language');