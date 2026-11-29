package com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

// ContentCacheResponseWrapper

//@Component
public class ResponseHeaderFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        // working with the http servlets
        HttpServletRequest httpServletRequest= (HttpServletRequest) request;
        HttpServletResponse httpServletResponse=(HttpServletResponse) response;


        // setting thee response should be done befre calling the chain.doFilter becasue
        // the httpsERVLETrESPONSE is not mutable after passing through the controller
        String requestId= UUID.randomUUID().toString();

        httpServletResponse.setHeader("x-request-id",requestId);

        chain.doFilter(request,response);

    }
}
