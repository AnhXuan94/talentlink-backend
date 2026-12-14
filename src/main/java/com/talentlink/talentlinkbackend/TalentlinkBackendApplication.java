package com.talentlink.talentlinkbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TalentlinkBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(TalentlinkBackendApplication.class, args);
	}

}

/*http://localhost:8080
https://github.com/AnhXuan94/talentlink-backend
Username: student01 (hoặc admin / testadmin)
Password: 123456
http://localhost:8080/login
tk:admin
mk:123456*/

/*admin@talentlink.com
student01
mk chung: 123456*/

/*http://localhost:8080/test/404
http://localhost:8080/test/403
http://localhost:8080/test/400
http://localhost:8080/test/500
Test flash message thành công: http://localhost:8080/test/success
Test flash message lỗi: http://localhost:8080/test/error
Test 404 tự nhiên: Truy cập URL không tồn tại như http://localhost:8080/abcxyz
 */
//http://localhost:8080/register

/*git checkout main
git pull origin main
git checkout -b feature/t4e79ad-avatar
git branch*/

/*tạo xong code: VD
git push -u origin feature/t4e79ad-avatar
git commit -m "T4E79AD: Anh dai dien - upload JPG/PNG 2MB, preview JS, xoa anh cu, avatar mac dinh theo chu cai dau ten"
git push -u origin feature/t4e79ad-avatar
 */

//http://localhost:8080/me/profile   AVATAR

/* test OTP đổi pasword
http://localhost:8080/forgot-password
student01@example.com */

/*Đăng nhập: student01 / 123456
✅ Test : Vào trang Học vấn*/

/*Đăng nhập và vào trang cá nhân
Mở trình duyệt: http://localhost:8080/login
Đăng nhập: student01 / 123456*/

//http://localhost:8080/login → đăng nhập recruiter01 / 123456 → vào menu "Thông tin công ty"