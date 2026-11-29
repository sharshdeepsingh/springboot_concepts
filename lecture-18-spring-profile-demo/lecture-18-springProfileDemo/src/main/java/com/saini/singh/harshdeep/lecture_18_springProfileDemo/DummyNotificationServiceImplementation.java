package com.saini.singh.harshdeep.lecture_18_springProfileDemo;


import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"dev","default","staging"})
public class DummyNotificationServiceImplementation implements NotificationService{
    @Override
    public String send() {

        // dummy notification no real notification is send
        return "Here is a dummy notification";
    }
}
