package com.project.Diagnose.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {
    // Chuỗi bảo mật dài đủ 256 bit
    private final String jwtSecret = "DayLaMotChuoiBaoMatCucKyDaiDeLamSecretKeyChoJWT1234567890";

    //Thời gian sống của Token: 1 ngày
    private final int jwtExpirationMs = 86400000;

    private SecretKey key(){
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    // Tạo token khi user đăng nhập thành công
    public String generateJwtToken(Authentication authentication){
        String username = authentication.getName();
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(key())
                .compact();
    }

    // Giải mã Token để lấy Username
    public String extractUsername(String token){
        return Jwts.parser()
                .verifyWith(key())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    // Kiểm tra Token có hợp lệ / hết hạn không
    public boolean isTokenValid(String authToken){
        try{
            Jwts.parser()
                    .verifyWith(key())
                    .build()
                    .parse(authToken);
            return true;
        } catch (SecurityException | MalformedJwtException e) {
            System.err.println("Chữ ký JWT không hợp lệ: " + e.getMessage());
        } catch (ExpiredJwtException e) {
            System.err.println("JWT đã hết hạn: " + e.getMessage());
        } catch (UnsupportedJwtException e) {
            System.err.println("JWT không được hỗ trợ: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("JWT rỗng hoặc null: " + e.getMessage());
        }
        return false;
    }
}
