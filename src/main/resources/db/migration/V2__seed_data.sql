-- ============================================
-- V2: SEED DU LIEU MAU
-- ============================================

-- ============================================
-- 1. ADMIN (1 tai khoan)
-- ============================================
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'admin@talentlink.com', 'Nguyen Van Admin', 'ADMIN', TRUE);

-- ============================================
-- 2. DOI TAC (3 doi tac kem cong ty)
-- ============================================

-- Doi tac 1 + Cong ty 1
INSERT INTO companies (name, logo_url, description, website, address) VALUES
    ('Cong ty TNHH Cong Nghe ABC', 'https://via.placeholder.com/150', 'Cong ty chuyen ve phat trien phan mem', 'https://abc-tech.com', '123 Nguyen Hue, Quan 1, TP.HCM');

INSERT INTO partners (company_id, contact_name, contact_email, contact_phone) VALUES
    (LAST_INSERT_ID(), 'Tran Van A', 'contact@abc-tech.com', '0901234567');

-- Doi tac 2 + Cong ty 2
INSERT INTO companies (name, logo_url, description, website, address) VALUES
    ('Cong ty CP Giai Phap So XYZ', 'https://via.placeholder.com/150', 'Chuyen cung cap giai phap chuyen doi so', 'https://xyz-solutions.com', '456 Le Loi, Quan Hoan Kiem, Ha Noi');

INSERT INTO partners (company_id, contact_name, contact_email, contact_phone) VALUES
    (LAST_INSERT_ID(), 'Le Thi B', 'info@xyz-solutions.com', '0912345678');

-- Doi tac 3 + Cong ty 3
INSERT INTO companies (name, logo_url, description, website, address) VALUES
    ('Cong ty TNHH Thuong Mai DEF', 'https://via.placeholder.com/150', 'Chuyen ve thuong mai dien tu', 'https://def-commerce.com', '789 Vo Van Kiet, Quan 5, TP.HCM');

INSERT INTO partners (company_id, contact_name, contact_email, contact_phone) VALUES
    (LAST_INSERT_ID(), 'Pham Van C', 'support@def-commerce.com', '0923456789');

-- ============================================
-- 3. SINH VIEN (15 ho so)
-- ============================================

-- Sinh vien 1
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student01', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student01@example.com', 'Nguyen Van An', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0901111111', '10 Nguyen Trai, Ha Noi', '2000-01-15', 'MALE', 'Sinh vien CNTT dam me lap trinh');

-- Sinh vien 2
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student02', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student02@example.com', 'Tran Thi Binh', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0902222222', '20 Le Loi, TP.HCM', '2001-03-20', 'FEMALE', 'Sinh vien QTKD thich marketing');

-- Sinh vien 3
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student03', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student03@example.com', 'Le Van Cuong', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0903333333', '30 Tran Hung Dao, Da Nang', '1999-07-10', 'MALE', 'Sinh vien Ky thuat phan mem');

-- Sinh vien 4
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student04', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student04@example.com', 'Pham Thi Dung', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0904444444', '40 Hoang Hoa Tham, Ha Noi', '2000-11-25', 'FEMALE', 'Sinh vien Thiet ke do hoa');

-- Sinh vien 5
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student05', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student05@example.com', 'Vu Van Em', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0905555555', '50 Nguyen Hue, TP.HCM', '2001-05-30', 'MALE', 'Sinh vien Khoa hoc may tinh');

-- Sinh vien 6
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student06', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student06@example.com', 'Hoang Thi Phuong', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0906666666', '60 Vo Thi Sau, Ha Noi', '2000-09-15', 'FEMALE', 'Sinh vien Cong nghe thong tin');

-- Sinh vien 7
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student07', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student07@example.com', 'Do Van Giang', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0907777777', '70 Ly Thuong Kiet, Da Nang', '1999-12-05', 'MALE', 'Sinh vien He thong thong tin');

-- Sinh vien 8
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student08', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student08@example.com', 'Ngo Thi Hoa', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0908888888', '80 Ba Trieu, TP.HCM', '2001-02-14', 'FEMALE', 'Sinh vien Quan tri kinh doanh');

-- Sinh vien 9
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student09', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student09@example.com', 'Bui Van Khoa', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0909999999', '90 Dien Bien Phu, Ha Noi', '2000-06-20', 'MALE', 'Sinh vien Ky thuat may tinh');

-- Sinh vien 10
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student10', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student10@example.com', 'Dang Thi Lan', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0910000000', '100 Nguyen Chi Thanh, TP.HCM', '2001-08-10', 'FEMALE', 'Sinh vien Cong nghe phan mem');

-- Sinh vien 11
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student11', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student11@example.com', 'Trinh Van Minh', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0911111111', '110 Tran Phu, Da Nang', '1999-10-25', 'MALE', 'Sinh vien An toan thong tin');

-- Sinh vien 12
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student12', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student12@example.com', 'Luong Thi Nga', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0912222222', '120 Le Duan, Ha Noi', '2000-04-18', 'FEMALE', 'Sinh vien Thuong mai dien tu');

-- Sinh vien 13
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student13', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student13@example.com', 'Ma Van Oanh', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0913333333', '130 Hung Vuong, TP.HCM', '2001-07-22', 'MALE', 'Sinh vien Tri tue nhan tao');

-- Sinh vien 14
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student14', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student14@example.com', 'Ton Thi Phuong', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0914444444', '140 Nguyen Van Linh, Da Nang', '2000-12-08', 'FEMALE', 'Sinh vien Khoa hoc du lieu');

-- Sinh vien 15
INSERT INTO users (username, password, email, full_name, role, is_active) VALUES
    ('student15', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student15@example.com', 'Uong Van Quan', 'STUDENT', TRUE);

INSERT INTO profiles (user_id, phone, address, date_of_birth, gender, introduction) VALUES
    (LAST_INSERT_ID(), '0915555555', '150 Cach Mang Thang 8, Ha Noi', '1999-09-30', 'MALE', 'Sinh vien Mang may tinh');

-- ============================================
-- 4. KY NANG (30 ky nang)
-- ============================================

INSERT INTO skills (name, category) VALUES
                                        ('Java', 'Technical'),
                                        ('Python', 'Technical'),
                                        ('JavaScript', 'Technical'),
                                        ('TypeScript', 'Technical'),
                                        ('C++', 'Technical'),
                                        ('C#', 'Technical'),
                                        ('PHP', 'Technical'),
                                        ('Ruby', 'Technical'),
                                        ('Go', 'Technical'),
                                        ('Rust', 'Technical'),
                                        ('React', 'Technical'),
                                        ('Angular', 'Technical'),
                                        ('Vue.js', 'Technical'),
                                        ('Spring Boot', 'Technical'),
                                        ('Node.js', 'Technical'),
                                        ('Django', 'Technical'),
                                        ('Laravel', 'Technical'),
                                        ('MySQL', 'Technical'),
                                        ('PostgreSQL', 'Technical'),
                                        ('MongoDB', 'Technical'),
                                        ('Redis', 'Technical'),
                                        ('Docker', 'Technical'),
                                        ('Kubernetes', 'Technical'),
                                        ('AWS', 'Technical'),
                                        ('Git', 'Technical'),
                                        ('Communication', 'Soft Skill'),
                                        ('Teamwork', 'Soft Skill'),
                                        ('Problem Solving', 'Soft Skill'),
                                        ('English', 'Language'),
                                        ('Japanese', 'Language');