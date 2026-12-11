package com.talentlink.talentlinkbackend.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
public class LoginFailureHandler implements AuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception) throws IOException, ServletException {

        String message;

        if (exception instanceof LockedException) {
            message = "Tài khoản của bạn đã bị KHÓA. Vui lòng liên hệ quản trị viên.";
        } else if (exception instanceof DisabledException) {
            message = "Tài khoản của bạn đã bị VÔ HIỆU HÓA. Vui lòng liên hệ quản trị viên.";
        } else {
            // BadCredentialsException và các lỗi khác
            message = "Email hoặc mật khẩu không đúng!";
        }

        // Chuyển hướng về trang login kèm thông báo lỗi
        String encoded = URLEncoder.encode(message, StandardCharsets.UTF_8);
        response.sendRedirect(request.getContextPath() + "/login?error=true&message=" + encoded);
    }
}