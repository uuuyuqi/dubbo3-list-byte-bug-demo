# Dubbo3 Spring Boot Demo Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build two independent Maven Spring Boot applications named `provider` and `consumer` that communicate through Dubbo3 and register/discover through local Nacos at `127.0.0.1:8848`.

**Architecture:** `provider` exposes a single Dubbo service with `@DubboService`. `consumer` exposes one HTTP endpoint and delegates the request to a remote Dubbo reference. The two projects stay fully independent by duplicating the same `GreetingService` interface in both applications.

**Tech Stack:** Java 17, Maven, Spring Boot 3.2.4, Apache Dubbo 3.3.0, Nacos registry, Spring MVC, JUnit 5, MockMvc

---

## File Structure

- Create: `provider/pom.xml`
- Create: `provider/src/main/java/com/example/provider/ProviderApplication.java`
- Create: `provider/src/main/java/com/example/provider/api/GreetingService.java`
- Create: `provider/src/main/java/com/example/provider/service/GreetingServiceImpl.java`
- Create: `provider/src/main/resources/application.yml`
- Create: `provider/src/test/java/com/example/provider/service/GreetingServiceImplTest.java`
- Create: `consumer/pom.xml`
- Create: `consumer/src/main/java/com/example/consumer/ConsumerApplication.java`
- Create: `consumer/src/main/java/com/example/consumer/api/GreetingService.java`
- Create: `consumer/src/main/java/com/example/consumer/web/HelloController.java`
- Create: `consumer/src/main/resources/application.yml`
- Create: `consumer/src/test/java/com/example/consumer/web/HelloControllerTest.java`
- Create: `README.md`

### Task 1: Scaffold Provider Project

**Files:**
- Create: `provider/pom.xml`
- Create: `provider/src/main/resources/application.yml`
- Test: `provider/src/test/java/com/example/provider/service/GreetingServiceImplTest.java`
- Create: `provider/src/main/java/com/example/provider/api/GreetingService.java`
- Create: `provider/src/main/java/com/example/provider/service/GreetingServiceImpl.java`
- Create: `provider/src/main/java/com/example/provider/ProviderApplication.java`

- [ ] **Step 1: Write the failing provider test**

```java
package com.example.provider.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceImplTest {

    @Test
    void sayHelloReturnsProviderMessage() {
        GreetingServiceImpl service = new GreetingServiceImpl();

        assertEquals("Hello Tom, from provider", service.sayHello("Tom"));
    }
}
```

- [ ] **Step 2: Run test to verify it fails**

Run: `mvn -q -f provider/pom.xml -Dtest=GreetingServiceImplTest test`
Expected: FAIL because `GreetingServiceImpl` does not exist yet

- [ ] **Step 3: Add minimal provider implementation**

`provider/src/main/java/com/example/provider/api/GreetingService.java`

```java
package com.example.provider.api;

public interface GreetingService {
    String sayHello(String name);
}
```

`provider/src/main/java/com/example/provider/service/GreetingServiceImpl.java`

```java
package com.example.provider.service;

import com.example.provider.api.GreetingService;
import org.apache.dubbo.config.annotation.DubboService;

@DubboService
public class GreetingServiceImpl implements GreetingService {

    @Override
    public String sayHello(String name) {
        return "Hello " + name + ", from provider";
    }
}
```

`provider/src/main/java/com/example/provider/ProviderApplication.java`

```java
package com.example.provider;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDubbo
@SpringBootApplication
public class ProviderApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProviderApplication.class, args);
    }
}
```

- [ ] **Step 4: Add provider build and config**

`provider/pom.xml`

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.4</version>
        <relativePath/>
    </parent>
    <groupId>com.example</groupId>
    <artifactId>provider</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <properties>
        <java.version>17</java.version>
        <dubbo.version>3.3.0</dubbo.version>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter</artifactId>
        </dependency>
        <dependency>
            <groupId>org.apache.dubbo</groupId>
            <artifactId>dubbo-spring-boot-starter</artifactId>
            <version>${dubbo.version}</version>
        </dependency>
        <dependency>
            <groupId>org.apache.dubbo</groupId>
            <artifactId>dubbo-registry-nacos</artifactId>
            <version>${dubbo.version}</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

`provider/src/main/resources/application.yml`

```yaml
spring:
  application:
    name: dubbo-demo-provider

server:
  port: 8080

dubbo:
  application:
    name: dubbo-demo-provider
  protocol:
    name: dubbo
    port: 20880
  registry:
    address: nacos://127.0.0.1:8848
  scan:
    base-packages: com.example.provider.service
```

- [ ] **Step 5: Run provider test to verify it passes**

Run: `mvn -q -f provider/pom.xml -Dtest=GreetingServiceImplTest test`
Expected: PASS

- [ ] **Step 6: Commit**

Skip in execution if no git repository is initialized in the current directory.

### Task 2: Scaffold Consumer Project

**Files:**
- Create: `consumer/pom.xml`
- Create: `consumer/src/main/resources/application.yml`
- Test: `consumer/src/test/java/com/example/consumer/web/HelloControllerTest.java`
- Create: `consumer/src/main/java/com/example/consumer/api/GreetingService.java`
- Create: `consumer/src/main/java/com/example/consumer/web/HelloController.java`
- Create: `consumer/src/main/java/com/example/consumer/ConsumerApplication.java`

- [ ] **Step 1: Write the failing consumer web test**

```java
package com.example.consumer.web;

import com.example.consumer.api.GreetingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private GreetingService greetingService;

    @Test
    void helloEndpointDelegatesToGreetingService() throws Exception {
        given(greetingService.sayHello("Tom")).willReturn("Hello Tom, from provider");

        mockMvc.perform(get("/hello").param("name", "Tom"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello Tom, from provider"));
    }
}
```

- [ ] **Step 2: Run test to verify it fails**

Run: `mvn -q -f consumer/pom.xml -Dtest=HelloControllerTest test`
Expected: FAIL because `HelloController` does not exist yet

- [ ] **Step 3: Add minimal consumer implementation**

`consumer/src/main/java/com/example/consumer/api/GreetingService.java`

```java
package com.example.consumer.api;

public interface GreetingService {
    String sayHello(String name);
}
```

`consumer/src/main/java/com/example/consumer/web/HelloController.java`

```java
package com.example.consumer.web;

import com.example.consumer.api.GreetingService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @DubboReference(check = false)
    private GreetingService greetingService;

    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "world") String name) {
        return greetingService.sayHello(name);
    }
}
```

`consumer/src/main/java/com/example/consumer/ConsumerApplication.java`

```java
package com.example.consumer;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDubbo
@SpringBootApplication
public class ConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsumerApplication.class, args);
    }
}
```

- [ ] **Step 4: Add consumer build and config**

`consumer/pom.xml`

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.4</version>
        <relativePath/>
    </parent>
    <groupId>com.example</groupId>
    <artifactId>consumer</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <properties>
        <java.version>17</java.version>
        <dubbo.version>3.3.0</dubbo.version>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.apache.dubbo</groupId>
            <artifactId>dubbo-spring-boot-starter</artifactId>
            <version>${dubbo.version}</version>
        </dependency>
        <dependency>
            <groupId>org.apache.dubbo</groupId>
            <artifactId>dubbo-registry-nacos</artifactId>
            <version>${dubbo.version}</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```

`consumer/src/main/resources/application.yml`

```yaml
spring:
  application:
    name: dubbo-demo-consumer

server:
  port: 8081

dubbo:
  application:
    name: dubbo-demo-consumer
  registry:
    address: nacos://127.0.0.1:8848
  consumer:
    check: false
```

- [ ] **Step 5: Run consumer test to verify it passes**

Run: `mvn -q -f consumer/pom.xml -Dtest=HelloControllerTest test`
Expected: PASS

- [ ] **Step 6: Commit**

Skip in execution if no git repository is initialized in the current directory.

### Task 3: Add Usage Documentation

**Files:**
- Create: `README.md`

- [ ] **Step 1: Write usage instructions**

```md
# Dubbo3 Spring Boot Demo

## Start provider

```bash
cd provider
mvn spring-boot:run
```

## Start consumer

```bash
cd consumer
mvn spring-boot:run
```

## Verify

```bash
curl 'http://localhost:8081/hello?name=Tom'
```
```

- [ ] **Step 2: Run build verification**

Run: `mvn -q -f provider/pom.xml test && mvn -q -f consumer/pom.xml test`
Expected: both test commands pass

- [ ] **Step 3: Commit**

Skip in execution if no git repository is initialized in the current directory.
