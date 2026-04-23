package com.example.spring_docker.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DockerAppService {
    public void sendMessage(String message) {
        log.info(message);
    }

}
