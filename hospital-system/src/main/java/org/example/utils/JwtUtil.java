package org.example.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtUtil {

    // ✅ 方案一（推荐）：使用官方工具生成安全密钥（永不报错）
    // 这个密钥长度绝对 >= 256 bits，完美符合 HS256 标准
    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // 或者使用方案二（固定字符串，必须够长）：
    // private static final String SECRET = "this-is-a-very-secure-and-long-secret-key-for-hospital-system!!!";

    // Token 有效期：24小时
    private static final long EXPIRATION = 1000 * 60 * 60 * 24;

    /**
     * 生成 JWT Token
     */
    public static String generateToken(String userId) {
        return Jwts.builder()
                .setSubject(userId)
                .claim("userId", userId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(SECRET_KEY) // ✅ 使用安全的密钥
                .compact();
    }

    /**
     * 解析 JWT Token
     */
    public static Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}