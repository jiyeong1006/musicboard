package com.example.musicboard.global.config;

import com.example.musicboard.user.CustomUserDetails;
import tools.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws java.io.IOException {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);

        Map<String, String> result = Map.of(
                "message", "로그인 성공",
                "username", userDetails.getUsername()
        );

        response.getWriter().write(objectMapper.writeValueAsString(result));
    }
}