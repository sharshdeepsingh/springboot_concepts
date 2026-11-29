package com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.filters;

import jakarta.servlet.*;
import org.springframework.stereotype.Component;

import java.io.IOException;

//@Component
public class DummyFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        System.out.println("Dummy Filter alled");
        chain.doFilter(request,response);
    }
}
