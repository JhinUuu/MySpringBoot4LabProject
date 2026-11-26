package com.inspirecamp7.myspringboot4lab.runner;

import com.inspirecamp7.myspringboot4lab.config.MyEnvironment;
import com.inspirecamp7.myspringboot4lab.properties.MyPropProperties;

import com.inspirecamp7.myspringboot4lab.config.MyEnvironment;
import com.inspirecamp7.myspringboot4lab.properties.MyPropProperties;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class MyPropRunner implements CommandLineRunner {

    @Value("${myprop.username}")
    private String username;

    @Value("${myprop.port}")
    private int port;

    private final MyPropProperties myPropProperties;
    private final ObjectProvider<MyEnvironment> environmentProvider;

    public MyPropRunner(
            MyPropProperties myPropProperties,
            ObjectProvider<MyEnvironment> environmentProvider) {

        this.myPropProperties = myPropProperties;
        this.environmentProvider = environmentProvider;
    }

    @Override
    public void run(String... args) throws Exception {

        log.debug("========== DEBUG LOG ==========");
        log.info("========== @Value ==========");
        log.info("username : {}", username);
        log.info("port : {}", port);

        log.info("========== @ConfigurationProperties ==========");
        log.info("username : {}", myPropProperties.getUsername());
        log.info("port : {}", myPropProperties.getPort());

        MyEnvironment environment = environmentProvider.getIfAvailable();

        if (environment != null) {
            log.info("현재 실행 환경 : {}", environment);
        }
    }
}