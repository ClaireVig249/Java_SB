package com.nextu.fileshare.config;

import com.nextu.fileshare.utils.EmailSender;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;

@Configurable
public class configApp {

    @Bean
    public EmailSender emailSender() {
        return new EmailSender();
    }
}
