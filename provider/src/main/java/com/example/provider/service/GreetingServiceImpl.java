package com.example.provider.service;

import com.example.api.GreetingService;
import com.example.api.HelloRequest;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.List;
import java.util.Map;

@DubboService
public class GreetingServiceImpl implements GreetingService {

    @Override
    public String sayHello(HelloRequest request) {
        System.out.println("Received request: " + request);
        return "Hello " + request.toString() + ", from provider";
    }

    @Override
    public String processByteCollection(List<Byte> byteList, Map<String, Byte> byteMap) {
        StringBuilder sb = new StringBuilder();

        sb.append("=== List<Byte> 参数 ===\n");
        for (int i = 0; i < byteList.size(); i++) {
            Object elem = byteList.get(i);
            sb.append(String.format("  [%d] value=%-5s type=%s %s\n",
                    i, elem, elem.getClass().getName(),
                    elem instanceof Byte ? "✅ Byte" : "❌ " + elem.getClass().getSimpleName()));
        }

        sb.append("=== Map<String, Byte> 参数 ===\n");
        for (Map.Entry<String, Byte> entry : byteMap.entrySet()) {
            Object val = entry.getValue();
            sb.append(String.format("  [\"%s\"] value=%-5s type=%s %s\n",
                    entry.getKey(), val, val.getClass().getName(),
                    val instanceof Byte ? "✅ Byte" : "❌ " + val.getClass().getSimpleName()));
        }

        System.out.println(sb);
        return sb.toString();
    }
}
