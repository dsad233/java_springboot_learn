package com.example.auth;

import com.example.auth.dto.request.SigninDto;
import com.example.auth.dto.response.ResponseTokenDto;
import com.example.auth.interfaces.IAuthService;
import com.example.common.annotations.ReqUser;
import com.example.common.dto.RequestUser;
import com.example.common.dto.ResponseDto;
import com.example.auth.dto.request.CreateUserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService iAuthService;

    // 회원가입
    @PostMapping("signup")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ResponseDto> create(@RequestBody CreateUserDto createUserDto) {
        this.iAuthService.create(createUserDto);

        ResponseDto responseDto = new ResponseDto();
        responseDto.setStatusCode(HttpStatus.CREATED.value());
        responseDto.setMessage("success");
        return ResponseEntity.ok().body(responseDto);
    }

    // 로그인
    @PostMapping("signin")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<ResponseDto> login(@RequestBody SigninDto signinDto) {
        ResponseTokenDto login = this.iAuthService.login(signinDto);

        ResponseDto responseDto = new ResponseDto();
        responseDto.setStatusCode(HttpStatus.CREATED.value());
        responseDto.setMessage("success");
        responseDto.setData(login);
        return ResponseEntity.ok().body(responseDto);
    }

    // 로그아웃
    @PostMapping("signout")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<ResponseDto> logout(@ReqUser RequestUser requestUser) {
        this.iAuthService.loginOut(requestUser.getId());

        ResponseDto responseDto = new ResponseDto();
        responseDto.setStatusCode(HttpStatus.CREATED.value());
        responseDto.setMessage("success");
        return ResponseEntity.ok().body(responseDto);
    }
}
