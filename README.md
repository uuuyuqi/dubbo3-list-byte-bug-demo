# Dubbo3 List\<Byte\> Deserialization Bug Reproduction

Minimal reproduction project for [apache/dubbo#16197](https://github.com/apache/dubbo/issues/16197):

`List<Byte>`, `List<Short>`, `Map<String, Byte>` are deserialized as `List<Integer>`, `Map<String, Integer>` on the provider side.

## Branches

| Branch | Protocol | Purpose |
|---|---|---|
| `hessian2-fix-List-Byte-Integer` | dubbo + hessian2 | Reproduce with dubbo protocol |
| `triple-fix-List-Byte-Integer` | triple + hessian2 | Reproduce with triple protocol |

## Requirements

- Java 17
- Maven 3.9+
- Local Nacos running at `127.0.0.1:8848`

## Reproduce

### 1. Start the provider

```bash
cd provider
mvn spring-boot:run
```

### 2. Start the consumer

```bash
cd consumer
mvn spring-boot:run
```

### 3. Trigger the RPC call

```bash
curl http://localhost:8082/testByte
```

### Expected result (correct)

```
=== List<Byte> 参数 ===
  [0] value=1     type=java.lang.Byte ✅ Byte
  [1] value=2     type=java.lang.Byte ✅ Byte
  [2] value=127   type=java.lang.Byte ✅ Byte
  [3] value=-1    type=java.lang.Byte ✅ Byte
=== Map<String, Byte> 参数 ===
  ["a"] value=10    type=java.lang.Byte ✅ Byte
  ["b"] value=20    type=java.lang.Byte ✅ Byte
```

### Actual result (bug — with Dubbo 3.3.6)

```
=== List<Byte> 参数 ===
  [0] value=1     type=java.lang.Integer ❌ Integer
  [1] value=2     type=java.lang.Integer ❌ Integer
  [2] value=127   type=java.lang.Integer ❌ Integer
  [3] value=-1    type=java.lang.Integer ❌ Integer
=== Map<String, Byte> 参数 ===
  ["a"] value=10    type=java.lang.Integer ❌ Integer
  ["b"] value=20    type=java.lang.Integer ❌ Integer
```

## Key files

- **Interface**: `provider/src/main/java/com/example/api/GreetingService.java`
  - `processByteCollection(List<Byte> byteList, Map<String, Byte> byteMap)` — the method that triggers the bug
- **Provider impl**: `provider/src/main/java/com/example/provider/service/GreetingServiceImpl.java`
  - Prints the actual runtime type of each element to verify the bug
- **Consumer caller**: `consumer/src/main/java/com/example/consumer/service/DubboGreetingServiceAdapter.java`
  - Constructs `List<Byte>` and `Map<String, Byte>` and sends via RPC
