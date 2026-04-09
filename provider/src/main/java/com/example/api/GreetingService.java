package com.example.api;

import java.util.List;
import java.util.Map;

public interface GreetingService {

    String sayHello(HelloRequest req);

    String processByteCollection(List<Byte> byteList, Map<String, Byte> byteMap);
}
