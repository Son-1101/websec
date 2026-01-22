package com.tool.oauth2keycloakauthentication.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import java.util.*;
import java.util.stream.Collectors;

public class KeycloakRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>> {
    
    @Override
    @SuppressWarnings("unchecked") // <--- Thêm dòng này để tắt cảnh báo vàng
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        // Lấy phần realm_access từ Token
        Map<String, Object> realmAccess = (Map<String, Object>) jwt.getClaims().get("realm_access");

        // Nếu không có quyền nào thì trả về danh sách rỗng
        if (realmAccess == null || realmAccess.isEmpty()) {
            return Collections.emptyList();
        }

        // Lấy danh sách roles và chuyển đổi thành GrantedAuthority
        return ((List<String>) realmAccess.get("roles")).stream()
                .map(roleName -> "ROLE_" + roleName) // Thêm tiền tố ROLE_ để Spring Security hiểu
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }
}