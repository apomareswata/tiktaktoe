# Use official Maven image with JDK 17 for building
FROM maven:3.9-eclipse-temurin-17 AS builder

# Set working directory
WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Use official JRE 17 for runtime (smaller image)
FROM eclipse-temurin:17-jre

# Set working directory
WORKDIR /app

# Copy the JAR from builder stage
COPY --from=builder /app/target/tiktaktoe-1.0-SNAPSHOT.jar app.jar

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]

