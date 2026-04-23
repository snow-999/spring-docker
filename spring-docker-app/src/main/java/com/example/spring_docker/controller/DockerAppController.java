package com.example.spring_docker.controller;

import com.example.spring_docker.service.DockerAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("web/api/v1")
public class DockerAppController {

    @Autowired
    DockerAppService dockerAppService;

    @GetMapping("send")
    public void sendMessage() {
        dockerAppService.sendMessage("Hello World from Spring Docker !");
    }
}
