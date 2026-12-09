package com.example.common.filters;

import com.example.auth.AuthRepository;
import com.example.common.libs.entities.User;
import com.example.common.libs.enums.Type;
import com.example.common.modules.JwtService;
import com.example.common.modules.RedisService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.Optional;

@RequiredArgsConstructor
public class JwtFilter implements Filter {
    private final JwtService jwtService;
    private final RedisService redisService;
    private final AuthRepository authRepository;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // To-Do url 지역 설정 고려해서 수정해야함.
        String url = httpRequest.getRequestURI();
        if(url.contains("/auth")) {
            if(url.contains("/signup") || url.contains("/signin")) {
                chain.doFilter(request, response);
                return;
            }
        }

        String authorization = httpRequest.getHeader("Authorization");

        if(authorization == null || authorization.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "사용자 정보가 올바르지 않습니다. 다시 로그인 해주세요.");
        }

        String token = parseAuthHeader(authorization.split(" "));

        // 토큰 복호화
        Claims claims = this.jwtService.verify(Type.TokenType.ACCESS.getProp(), token);

        Optional<User> user = this.authRepository.findByPayloadInfo(claims.get("name").toString(), claims.get("nickname").toString(), claims.get("loginId").toString(), claims.get("email").toString());

        if(user.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않은 사용자 입니다.");
        }

        // Redis 에서 기존 세션 정보 조회
        String existingAccessToken = this.redisService.get(Type.PrefixType.SESSION + ":" + Type.TokenType.ACCESS.getProp() + ":" + user.get().getId());

        if(existingAccessToken == null || existingAccessToken.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "세션 정보가 존재하지 않습니다. 다시 로그인 해주세요.");
        }

        if(!existingAccessToken.equals(token)){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "세션 정보가 일치하지 않습니다. 다시 로그인 해주세요.");
        }

        // request 공간에 유저 데이터 저장
        httpRequest.setAttribute("id", user.get().getId());
        httpRequest.setAttribute("name", user.get().getName());
        httpRequest.setAttribute("nickname", user.get().getNickname());
        httpRequest.setAttribute("loginId", user.get().getLoginId());
        httpRequest.setAttribute("email", user.get().getEmail());

        chain.doFilter(request, response);
    }

    private String parseAuthHeader(String[] authorization){
        String tokenType = authorization[0];
        String token = authorization[1];

        if(tokenType == null || !tokenType.equalsIgnoreCase("bearer")){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "사용자 형식이 올바르지 않습니다. 다시 로그인 해주세요.");
        }

        if(token == null){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "사용자 정보가 올바르지 않습니다. 다시 로그인 해주세요.");
        }

        return token;
    }
}
