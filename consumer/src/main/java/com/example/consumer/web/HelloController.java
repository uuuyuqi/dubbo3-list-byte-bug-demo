package com.example.consumer.web;

import com.example.consumer.service.GreetingGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final GreetingGateway greetingGateway;

    public HelloController(GreetingGateway greetingGateway) {
        this.greetingGateway = greetingGateway;
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "world") String name) {
        return greetingGateway.sayHello(name);
    }

    @GetMapping("/testByte")
    public String testByte() {
        return greetingGateway.testByteCollection();
    }
}
