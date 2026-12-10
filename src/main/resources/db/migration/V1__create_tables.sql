-- ============================================
-- V1: TAO TOAN BO BANG THEO ERD
-- ============================================

-- 1. Bang users
CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(50) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       email VARCHAR(100) NOT NULL UNIQUE,
                       full_name VARCHAR(100) NOT NULL,
                       role VARCHAR(20) NOT NULL,
                       is_active BOOLEAN DEFAULT TRUE,
                       is_locked BOOLEAN DEFAULT FALSE,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 2. Bang profiles
CREATE TABLE profiles (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          user_id BIGINT NOT NULL UNIQUE,
                          phone VARCHAR(20),
                          address TEXT,
                          date_of_birth DATE,
                          gender VARCHAR(10),
                          avatar_url VARCHAR(255),
                          introduction TEXT,
                          gpa DECIMAL(3,2),
                          major VARCHAR(100),
                          university VARCHAR(200),
                          graduation_year INT,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                          FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 3. Bang skills
CREATE TABLE skills (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL UNIQUE,
                        category VARCHAR(50)
);

-- 4. Bang profile_skills
CREATE TABLE profile_skills (
                                profile_id BIGINT NOT NULL,
                                skill_id BIGINT NOT NULL,
                                level INT NOT NULL,
                                PRIMARY KEY (profile_id, skill_id),
                                FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE,
                                FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE
);

-- 5. Bang educations
CREATE TABLE educations (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            profile_id BIGINT NOT NULL,
                            school_name VARCHAR(200) NOT NULL,
                            degree VARCHAR(100),
                            major VARCHAR(100),
                            start_date DATE,
                            end_date DATE,
                            gpa DECIMAL(3,2),
                            description TEXT,
                            FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE
);

-- 6. Bang projects
CREATE TABLE projects (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          profile_id BIGINT NOT NULL,
                          name VARCHAR(200) NOT NULL,
                          description TEXT,
                          start_date DATE,
                          end_date DATE,
                          role VARCHAR(100),
                          technologies VARCHAR(255),
                          link VARCHAR(255),
                          FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE
);

-- 7. Bang certificates
CREATE TABLE certificates (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              profile_id BIGINT NOT NULL,
                              name VARCHAR(200) NOT NULL,
                              issuer VARCHAR(200),
                              issue_date DATE,
                              expiry_date DATE,
                              certificate_url VARCHAR(255),
                              FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE
);

-- 8. Bang companies
CREATE TABLE companies (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           name VARCHAR(200) NOT NULL,
                           logo_url VARCHAR(255),
                           description TEXT,
                           website VARCHAR(255),
                           address TEXT,
                           industry VARCHAR(100),
                           company_size VARCHAR(50),
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 9. Bang job_posts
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

-- 10. Bang applications
CREATE TABLE applications (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              job_post_id BIGINT NOT NULL,
                              profile_id BIGINT NOT NULL,
                              cover_letter TEXT,
                              cv_url VARCHAR(255),
                              status VARCHAR(20) DEFAULT 'PENDING',
                              applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                              FOREIGN KEY (job_post_id) REFERENCES job_posts(id) ON DELETE CASCADE,
                              FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE,
                              UNIQUE KEY unique_application (job_post_id, profile_id)
);

-- 11. Bang shortlists
CREATE TABLE shortlists (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            company_id BIGINT NOT NULL,
                            profile_id BIGINT NOT NULL,
                            notes TEXT,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
                            FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE,
                            UNIQUE KEY unique_shortlist (company_id, profile_id)
);

-- 12. Bang interview_requests
CREATE TABLE interview_requests (
                                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                    application_id BIGINT NOT NULL,
                                    company_id BIGINT NOT NULL,
                                    interview_date DATETIME NOT NULL,
                                    location VARCHAR(200),
                                    interview_type VARCHAR(50),
                                    status VARCHAR(20) DEFAULT 'PENDING',
                                    notes TEXT,
                                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                    FOREIGN KEY (application_id) REFERENCES applications(id) ON DELETE CASCADE,
                                    FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
);

-- 13. Bang profile_reviews
CREATE TABLE profile_reviews (
                                 id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                 profile_id BIGINT NOT NULL,
                                 admin_id BIGINT NOT NULL,
                                 action VARCHAR(20) NOT NULL,
                                 comment TEXT,
                                 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                 FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE,
                                 FOREIGN KEY (admin_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 14. Bang notifications
CREATE TABLE notifications (
                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               user_id BIGINT NOT NULL,
                               title VARCHAR(200) NOT NULL,
                               message TEXT NOT NULL,
                               type VARCHAR(50),
                               is_read BOOLEAN DEFAULT FALSE,
                               link VARCHAR(255),
                               created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                               FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- 15. Bang profile_views
CREATE TABLE profile_views (
                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               profile_id BIGINT NOT NULL,
                               viewer_id BIGINT NOT NULL,
                               viewed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                               FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE,
                               FOREIGN KEY (viewer_id) REFERENCES users(id) ON DELETE CASCADE
);