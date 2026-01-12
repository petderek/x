# Chatbot Educational Project

An educational chatbot project designed to learn and demonstrate three key JVM technologies:
- **RxJava**: Reactive programming with observables and streams
- **gRPC**: High-performance RPC framework
- **REST**: RESTful API design with Spring Boot

## Project Structure

```
/jvm/chatbot/
├── src/main/
│   ├── java/com/chatbot/
│   │   ├── ChatbotApplication.java      # Main Spring Boot application
│   │   ├── api/
│   │   │   └── ChatbotController.java   # REST API endpoints
│   │   ├── grpc/
│   │   │   ├── ChatbotGrpcService.java  # gRPC service implementation
│   │   │   └── GrpcServerConfig.java    # gRPC server configuration
│   │   ├── service/
│   │   │   └── ChatbotService.java      # Business logic with RxJava
│   │   └── model/
│   │       └── Message.java             # Data model
│   ├── proto/
│   │   └── chatbot.proto                # gRPC service definition
│   └── resources/
│       └── application.properties       # Configuration
└── build.gradle                         # Build configuration
```

## Learning Objectives

### 1. RxJava (Reactive Programming)
- **Observable streams**: Learn how to create and transform data streams
- **Single**: Handle single-value responses reactively
- **Operators**: Practice using map, filter, flatMap, distinct, and delay
- **Backpressure**: Understand reactive stream processing

**Key Files**:
- `ChatbotService.java:17-24` - Single for single responses
- `ChatbotService.java:29-35` - Observable for streaming responses
- `ChatbotService.java:40-47` - Chaining operators (map, flatMap, filter, distinct)

### 2. gRPC (Remote Procedure Calls)
- **Protocol Buffers**: Define service contracts in `.proto` files
- **Unary calls**: Simple request-response pattern
- **Server streaming**: Stream multiple responses from server
- **Service implementation**: Handle gRPC requests in Java

**Key Files**:
- `chatbot.proto` - Service and message definitions
- `ChatbotGrpcService.java` - Service implementation
- `GrpcServerConfig.java` - Server setup and lifecycle

### 3. REST (RESTful APIs)
- **HTTP endpoints**: POST/GET mappings with Spring Boot
- **Request/Response**: JSON serialization
- **Server-Sent Events**: Streaming responses over HTTP
- **Reactive controllers**: Integration with Project Reactor

**Key Files**:
- `ChatbotController.java:23-29` - Standard REST endpoint
- `ChatbotController.java:34-42` - Server-Sent Events streaming
- `ChatbotController.java:47-54` - Reactive analysis endpoint

## Building the Project

```bash
cd /jvm/chatbot
./gradlew build
```

Or if you don't have the wrapper:
```bash
gradle build
```

## Running the Application

```bash
./gradlew bootRun
```

The application will start:
- **REST API** on port `8080`
- **gRPC Server** on port `9090`

## Testing the APIs

### REST API Examples

**Send a message (single response):**
```bash
curl -X POST http://localhost:8080/api/chat/message \
  -H "Content-Type: application/json" \
  -d '{"userId":"user1","content":"Hello chatbot!","timestamp":1234567890}'
```

**Stream messages (Server-Sent Events):**
```bash
curl -X POST http://localhost:8080/api/chat/stream \
  -H "Content-Type: application/json" \
  -d '{"userId":"user1","content":"Tell me more","timestamp":1234567890}'
```

**Analyze message:**
```bash
curl -X POST http://localhost:8080/api/chat/analyze \
  -H "Content-Type: application/json" \
  -d '{"userId":"user1","content":"This is a long message with many words","timestamp":1234567890}'
```

**Health check:**
```bash
curl http://localhost:8080/api/chat/health
```

### gRPC Examples

You can use tools like `grpcurl` or write a client to test gRPC endpoints:

```bash
# Install grpcurl first
# Then list services
grpcurl -plaintext localhost:9090 list

# Call SendMessage
grpcurl -plaintext -d '{"user_id":"user1","message":"Hello","timestamp":1234567890}' \
  localhost:9090 chatbot.ChatbotService/SendMessage

# Call StreamMessages
grpcurl -plaintext -d '{"user_id":"user1","message":"Stream","timestamp":1234567890}' \
  localhost:9090 chatbot.ChatbotService/StreamMessages
```

## Key Concepts Demonstrated

1. **RxJava Observable Patterns**
   - Creating observables from collections
   - Transforming data with operators
   - Converting between RxJava and Reactor types

2. **gRPC Service Implementation**
   - Defining protobuf schemas
   - Implementing unary and streaming RPCs
   - Error handling in gRPC

3. **REST API Design**
   - Standard request-response endpoints
   - Streaming responses with Server-Sent Events
   - Reactive controller methods with Mono and Flux

4. **Integration**
   - Running gRPC and REST servers simultaneously
   - Bridging RxJava with Spring's reactive types
   - Sharing business logic across protocols

## Next Steps

To expand your learning:
1. Add authentication to both REST and gRPC endpoints
2. Implement a message history store (database integration)
3. Create a gRPC client to test bidirectional streaming
4. Add more complex RxJava operators (zip, combine, retry)
5. Implement proper error handling and validation
6. Add metrics and monitoring
7. Write unit and integration tests

## Dependencies

- Java 17+
- Spring Boot 3.2.1
- RxJava 3.1.8
- gRPC 1.60.0
- Gradle 8.5+
