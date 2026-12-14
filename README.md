# COMP301 – Software Architectures: gRPC Product Service

- **Student Name:** Ahmet Burak Deveci
- **Student Number:** 20232905039
- **Course / Assignment:** COMP301 – Building a gRPC-Based Product Service

## Overview

This repository contains the completed gRPC / Protocol Buffers Product Service implementation for the COMP301 Software Architectures laboratory. It provides an in-memory product catalog exposed via unary and server-streaming RPCs over `localhost:9090`.

## Technology Baseline

- Java 21
- Maven 3.9.x (or a compatible later Maven 3.x release)
- gRPC Java `1.86.0`
- Protocol Buffers Java / `protoc` `3.25.9`
- `protobuf-maven-plugin` `0.6.1`
- `os-maven-plugin` `1.7.1`

## Build and Generate Java Sources

Run the following command from the project root directory to compile `src/main/proto/product.proto`, generate Protobuf/gRPC Java sources under `target/generated-sources/`, and compile the application:

```bash
mvn clean compile