package com.saini.singh.harshdeep.lecture_21_interceptors_demo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler)
    throws Exception{

        String incomingToken= request.getHeader("x-api-key");

        if(incomingToken != null && ! incomingToken.equalsIgnoreCase("secret123") ){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.setHeader("-x-api-key","12345");
            return false;
        }

    return true;
    }
}
