# =============================================
# Stage 1: Build dengan Maven
# =============================================
FROM maven:3.9-eclipse-temurin-11 AS builder

WORKDIR /app

# Copy pom.xml dulu (cache layer dependencies)
COPY pom.xml .
RUN mvn dependency:go-offline -q

# Copy source dan build
COPY src ./src
RUN mvn clean package -DskipTests -q

# =============================================
# Stage 2: Runtime image (lebih kecil)
# =============================================
FROM eclipse-temurin:11-jre-alpine

WORKDIR /app

# Copy jar dari stage build
COPY --from=builder /app/target/credit-simulator.jar credit-simulator.jar

# Untuk mode file input: mount file ke /app/input/
# docker run ... -v /path/ke/file:/app/input credit-simulator /app/input/file_inputs.txt
VOLUME ["/app/input"]

# Default: jalankan mode interaktif
ENTRYPOINT ["java", "-jar", "credit-simulator.jar"]