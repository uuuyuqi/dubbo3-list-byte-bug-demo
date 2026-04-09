package com.example.consumer.service;

import com.example.api.GreetingService;
import com.example.api.HelloRequest;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DubboGreetingServiceAdapter implements GreetingGateway {

    @DubboReference(check = false)
    private GreetingService remoteGreetingService;

    @Override
    public String sayHello(String name) {
        return remoteGreetingService.sayHello(
                HelloRequest.builder()
                        .msg(name)
                        .mapPut("key", (byte) 0)
                        .mapPut("key2", (byte) 2)
                        .listAdd((byte) 1)
                        .listAdd((byte) 2)
                        .build());
    }

    @Override
    public String testByteCollection() {
        List<Byte> byteList = new ArrayList<>();
        byteList.add((byte) 1);
        byteList.add((byte) 2);
        byteList.add((byte) 127);
        byteList.add((byte) -1);

        Map<String, Byte> byteMap = new HashMap<>();
        byteMap.put("a", (byte) 10);
        byteMap.put("b", (byte) 20);

        return remoteGreetingService.processByteCollection(byteList, byteMap);
    }
}
