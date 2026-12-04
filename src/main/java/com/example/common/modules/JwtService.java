package com.example.common.modules;

import com.example.common.dto.PayloadDto;
import com.example.common.libs.enums.Type;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtService {
    @Value("${spring.jwt.access.secret}")
    private String secretKey;

    @Value("${spring.jwt.access.expiration}")
    private Long accessExpire;

    @Value("${spring.jwt.refresh.secret}")
    private String refreshSecretKey;

    @Value("${spring.jwt.refresh.expiration}")
    private Long refreshExpire;

    // SecretKey 객체 생성 - HMAC-SHA 알고리즘에 적합한 키 생성
    private SecretKey getSigningKey(String tokenType) {
        if(Type.TokenType.REFRESH.getProp().equals(tokenType)) {
            byte[] keyBytes = Decoders.BASE64.decode(refreshSecretKey);
            return Keys.hmacShaKeyFor(keyBytes);
        }

        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String sign(String tokenType, PayloadDto payload) {
        Map<String, String> claims = new HashMap<>();
        claims.put("name", payload.getName());
        claims.put("nickname", payload.getNickname());
        claims.put("loginId", payload.getLoginId());
        claims.put("email", payload.getEmail());

        if(Type.TokenType.REFRESH.getProp().equals(tokenType)) {
            return Jwts.builder().claims(claims).issuedAt(new Date(System.currentTimeMillis())).expiration(new Date(System.currentTimeMillis() + refreshExpire)).signWith(getSigningKey(tokenType)).compact();
        }

        return Jwts.builder().claims(claims).issuedAt(new Date(System.currentTimeMillis())).expiration(new Date(System.currentTimeMillis() + accessExpire)).signWith(getSigningKey(tokenType)).compact();
    }

    public Claims verify(String tokenType, String token) {
        try {
            Claims payload = Jwts.parser().verifyWith(getSigningKey(tokenType)).build().parseSignedClaims(token).getPayload();

            if(payload.isEmpty()){
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "사용자 정보가 올바르지 않습니다. 다시 로그인 해주세요.");
            }

            return payload;
        } catch (ExpiredJwtException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "인증이 필요합니다.");
        } catch (SecurityException | MalformedJwtException | UnsupportedJwtException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "인증이 필요합니다.");
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "요청 처리 중 오류가 발생했습니다.");
        }
    }
}
