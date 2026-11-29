package com.saini.singh.harshdeep.lecture_21_interceptors_demo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthorizationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception{


        String incomingToken= request.getHeader("x-user-role");

        if(incomingToken != null && ! incomingToken.equalsIgnoreCase("ADMIN") ){
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setContentType("application/json");
            response.setHeader("-x-api-key","12345");
            response.getWriter().write("" +
                    "{\n" +
                    "    \"message\":\"You are not Authorized to perform this action\"\n" +
                    "}");
            return false;
        }

        return true;

    }
}
