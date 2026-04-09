package com.example.api;

import java.util.List;
import java.util.Map;

public interface GreetingService {

    String sayHello(HelloRequest req);

    /**
     * 直接用 List<Byte> 和 Map<String, Byte> 作为参数，
     * 复现 Hessian2 反序列化时 Byte→Integer 的问题
     */
    String processByteCollection(List<Byte> byteList, Map<String, Byte> byteMap);
}
