package com.saini.singh.harshdeep.lecture_21_interceptors_demo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler)
            throws Exception {

        System.out.println("Incoming request ---------- ");

        System.out.println("HTTP METHOD: "+ request.getMethod());

        System.out.println("Request URI: "+ request.getRequestURI());

        System.out.println("Request Parameters: "+ request.getQueryString());

        System.out.println("Client IP: "+ request.getRemoteAddr());

        System.out.println("Token Header: "+ request.getHeader("token"));

        if(handler instanceof  HandlerMethod){
            System.out.println("Controller: "+ ((HandlerMethod) handler).getBeanType().getName());
            System.out.println("Controller Method: "+((HandlerMethod) handler).getMethod());
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           ModelAndView modelAndView)
            throws Exception {
        System.out.println("Post handle called");
        // POST HANDLE IS CALLED AFTER CONTROLLER LOGIC IS COMPLETED
        // AND AFTER COMPLETION IS CALLED AFTER THE COMPLETE VIEW IS GENERATED
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                         @Nullable Exception ex)
            throws Exception {

        System.out.println("Response Status: "+ response.getStatus());
    }

}
