package com.care.people.service.impl;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
    public class DemoBean implements InitializingBean, DisposableBean {

        public DemoBean() {
            System.out.println("1️ Bean Instantiated");
        }

        @PostConstruct
        public void init() {
            System.out.println("2️ @PostConstruct called");
        }

        @Override
        public void afterPropertiesSet() {
            System.out.println("3️ afterPropertiesSet() called");
        }

        @PreDestroy
        public void preDestroy() {
            System.out.println("4️ @PreDestroy called");
        }

        @Override
        public void destroy() {
            System.out.println("5️ destroy() called");
        }
    }


