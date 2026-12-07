package com.example.common.resolvers;

import com.example.common.annotations.ReqUser;
import com.example.common.dto.RequestUser;
import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import org.springframework.web.server.ResponseStatusException;

public class RequestUserArgumentResolver implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter){
        boolean hasAuthAnnotation = parameter.getParameterAnnotation(ReqUser.class) != null;

        if(!hasAuthAnnotation){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "올바르지 않은 요청입니다.");
        }

        boolean isAuthUserType = parameter.getParameterType().equals(RequestUser.class);

        if(!isAuthUserType){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "올바르지 사용자 요청입니다.");
        }

        return true;
    }

    @Override
    public Object resolveArgument(@Nullable MethodParameter parameter, @Nullable ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest, @Nullable WebDataBinderFactory binderFactory){
        HttpServletRequest request = (HttpServletRequest) webRequest.getNativeRequest();

        return new RequestUser(request.getAttribute("id").toString(), request.getAttribute("name").toString(), request.getAttribute("nickname").toString(), request.getAttribute("loginId").toString(), request.getAttribute("email").toString());
    }
}
