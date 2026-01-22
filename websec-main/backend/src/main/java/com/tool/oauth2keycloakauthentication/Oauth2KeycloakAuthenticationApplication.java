package com.tool.oauth2keycloakauthentication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone; // Thêm thư viện này

@SpringBootApplication
public class Oauth2KeycloakAuthenticationApplication {

    public static void main(String[] args) {
        // QUAN TRỌNG: Dòng này sửa lỗi TimeZone Asia/Saigon
        TimeZone.setDefault(TimeZone.getTimeZone("UTC")); 
        
        SpringApplication.run(Oauth2KeycloakAuthenticationApplication.class, args);
    }

}