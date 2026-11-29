package com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.configurations;


import com.saini.singh.harshdeep.lecture_20_filters_demo_part_2.filters.DummyFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<DummyFilter> getDummyFilterBean(){
        FilterRegistrationBean<DummyFilter> registrationBean= new FilterRegistrationBean<>();

        registrationBean.setFilter(new DummyFilter());

//        registrationBean.setOrder(1);

        registrationBean.addUrlPatterns("/api/* ,/admin/*");

        return registrationBean;
    }
}
