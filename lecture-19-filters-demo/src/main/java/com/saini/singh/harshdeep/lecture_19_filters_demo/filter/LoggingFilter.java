package com.saini.singh.harshdeep.lecture_19_filters_demo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(2)
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {

        long startTime= System.currentTimeMillis();

//        System.out.println("Request Entered in logging filter");
//
//        filterChain.doFilter(servletRequest,servletResponse);
//
//        System.out.println("Request Exiting logging filter");

        HttpServletRequest httpRequest= (HttpServletRequest) servletRequest;
        HttpServletResponse httpResponse= (HttpServletResponse)  servletResponse;

        String requestId= UUID.randomUUID().toString();

        httpResponse.setHeader("X-Request-ID",requestId);

        // REQUEST LOG
        System.out.println("Incoming Request: "
                + httpRequest.getMethod()
        + " Response: "+ httpRequest.getRequestURI());

        try{
            filterChain.doFilter(servletRequest,servletResponse);

        }
        finally {
            long duration=System.currentTimeMillis()-startTime;

            //RESPONSE LOG
            System.out.println("Outgoing Response: "+ httpResponse.getStatus());

            System.out.println("API Response Time : "+ duration);
        }
//        System.out.println(httpRequest);


    }
}
