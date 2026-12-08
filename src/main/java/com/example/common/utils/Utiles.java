package com.example.common.utils;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public final class Utiles {
    public static String constRegEx(String prop){
        if (!prop.equals("loginId") && !prop.equals("email") && !prop.equals("password")) {
            return "";
        }

        if(prop.equals("email")) {
            return "/^(?![\\w\\.@]*\\.\\.)(?![\\w\\.@]*\\.@)(?![\\w\\.]*@\\.)\\w+[\\w\\.]*@[\\w\\.]+\\.\\w{2,}$/";
        }

        return "";
    }
}
