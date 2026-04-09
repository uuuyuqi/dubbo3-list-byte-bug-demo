# Dubbo3 Spring Boot Demo Design

**Date:** 2026-04-03

**Goal:** Create a very simple Dubbo3 demo under the current project directory with two independent Spring Boot applications: `provider` and `consumer`.

## Scope

- Generate two standalone Maven projects in the current directory:
  - `provider`
  - `consumer`
- Use Java 17
- Use Spring Boot to build both applications
- Use Dubbo3 for RPC
- Use local Nacos at `127.0.0.1:8848` as the registry
- Expose one very small demo service and verify it through an HTTP endpoint in the consumer

## Architecture

The demo consists of two independent applications. `provider` publishes a Dubbo service to Nacos. `consumer` subscribes to the same service from Nacos and exposes a Spring MVC HTTP endpoint that forwards requests to the remote Dubbo service.

To keep the setup extremely small, there is no shared `api` module. Both projects contain the same `GreetingService` interface with the same package name and method signature.

## Components

### Provider

- Spring Boot application entrypoint
- `GreetingService` interface
- `GreetingServiceImpl` implementation annotated with `@DubboService`
- `application.yml` configuring:
  - application name
  - Nacos address
  - Dubbo protocol and port
  - Spring Boot server port

### Consumer

- Spring Boot application entrypoint
- Local copy of the same `GreetingService` interface
- `HelloController` exposing `GET /hello?name=Tom`
- `@DubboReference` to invoke the provider service
- `application.yml` configuring:
  - application name
  - HTTP server port
  - Nacos address
  - Dubbo consumer settings

## Request Flow

1. Start `provider`
2. `provider` registers the Dubbo service in local Nacos
3. Start `consumer`
4. Send `GET /hello?name=Tom` to the consumer
5. `consumer` invokes the remote Dubbo service through Nacos discovery
6. `provider` returns a simple greeting string
7. `consumer` returns that string as the HTTP response

## Error Handling

- Use default framework behavior for startup and RPC failures
- Do not add extra fallback, retry, or circuit-breaking logic
- If Nacos is unavailable or the provider is not registered, the demo may fail at startup or request time with the default exception output

## Testing Strategy

- Keep automated tests minimal
- At least verify Spring Boot context and the HTTP layer for the consumer with a mocked Dubbo dependency
- Prefer fast unit or slice tests over heavy integration infrastructure
- Final manual verification:
  - start `provider`
  - start `consumer`
  - call `http://localhost:8081/hello?name=Tom`
  - confirm the response includes the provider greeting

## Out of Scope

- Shared API module
- Docker or docker-compose
- Database integration
- Frontend page
- Security, metrics, or tracing
- Production hardening
