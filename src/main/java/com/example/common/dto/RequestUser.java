package com.example.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RequestUser {
    private String id;
    private String name;
    private String nickname;
    private String loginId;
    private String email;
}
