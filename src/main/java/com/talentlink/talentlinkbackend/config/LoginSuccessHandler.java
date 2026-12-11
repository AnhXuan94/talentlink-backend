package com.talentlink.talentlinkbackend.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        String targetUrl = "/dashboard"; // mặc định

        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String role = authority.getAuthority(); // vd: ROLE_ADMIN
            switch (role) {
                case "ROLE_ADMIN":
                    targetUrl = "/admin/users";
                    break;
                case "ROLE_RECRUITER":
                case "ROLE_PARTNER":
                    targetUrl = "/partner/dashboard";
                    break;
                case "ROLE_STUDENT":
                    targetUrl = "/me/profile";
                    break;
            }
        }

        response.sendRedirect(request.getContextPath() + targetUrl);
    }
}