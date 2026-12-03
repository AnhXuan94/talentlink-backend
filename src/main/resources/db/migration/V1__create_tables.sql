-- ============================================
-- V1: TAO TOAN BO BANG THEO ERD
-- ============================================

-- Bang users (luu thong tin dang nhap)
CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       email VARCHAR(100) NOT NULL UNIQUE,
                       full_name VARCHAR(100) NOT NULL,
                       role VARCHAR(20) NOT NULL,
                       is_active BOOLEAN DEFAULT TRUE,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Bang profiles (ho so sinh vien)
CREATE TABLE profiles (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          user_id BIGINT NOT NULL UNIQUE,
                          phone VARCHAR(20),
                          address TEXT,
                          date_of_birth DATE,
                          gender VARCHAR(10),
                          avatar_url VARCHAR(255),
                          introduction TEXT,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                          FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Bang skills (ky nang)
CREATE TABLE skills (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL UNIQUE,
                        category VARCHAR(50)
);

-- Bang profile_skills (lien ket nhieu-nhieu)
CREATE TABLE profile_skills (
                                profile_id BIGINT NOT NULL,
                                skill_id BIGINT NOT NULL,
                                level VARCHAR(20),
                                PRIMARY KEY (profile_id, skill_id),
                                FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE,
                                FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE
);

-- Bang companies (cong ty tuyen dung)
CREATE TABLE companies (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           name VARCHAR(200) NOT NULL,
                           logo_url VARCHAR(255),
                           description TEXT,
                           website VARCHAR(255),
                           address TEXT,
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Bang partners (doi tac)
CREATE TABLE partners (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          company_id BIGINT NOT NULL,
                          contact_name VARCHAR(100),
                          contact_email VARCHAR(100),
                          contact_phone VARCHAR(20),
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
);

-- Bang job_posts (tin tuyen dung)
CREATE TABLE job_posts (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           company_id BIGINT NOT NULL,
                           title VARCHAR(200) NOT NULL,
                           description TEXT,
                           requirements TEXT,
                           salary_range VARCHAR(100),
                           location VARCHAR(200),
                           job_type VARCHAR(50),
                           status VARCHAR(20) DEFAULT 'OPEN',
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                           FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
);

-- Bang applications (don ung tuyen)
CREATE TABLE applications (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              job_post_id BIGINT NOT NULL,
                              profile_id BIGINT NOT NULL,
                              cover_letter TEXT,
                              status VARCHAR(20) DEFAULT 'PENDING',
                              applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                              FOREIGN KEY (job_post_id) REFERENCES job_posts(id) ON DELETE CASCADE,
                              FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE,
                              UNIQUE KEY unique_application (job_post_id, profile_id)
);