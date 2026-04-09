# Dubbo3 Spring Boot Demo

This directory contains two independent Spring Boot applications:

- `provider`: Dubbo service provider registered to local Nacos
- `consumer`: Spring Boot web application exposing an HTTP endpoint that calls the Dubbo provider

## Requirements

- Java 17
- Maven 3.9+
- Local Nacos running at `127.0.0.1:8848`

## Start the provider

```bash
cd provider
mvn spring-boot:run
```

## Start the consumer

```bash
cd consumer
mvn spring-boot:run
```

## Verify

```bash
curl 'http://localhost:8081/hello?name=Tom'
```

Expected response:

```text
Hello Tom, from provider
```
