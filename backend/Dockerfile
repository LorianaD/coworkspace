# ========================================
# Stage 1: Build
# ========================================

FROM eclipse-temurin:25-jdk AS build

WORKDIR /app

# Copy Maven Wrapper and configuration
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

# Make Maven Wrapper executable
RUN chmod +x mvnw

# Download project dependencies
RUN ./mvnw --batch-mode --no-transfer-progress dependency:go-offline

# Copy application source code
COPY src/ src/

# Build application
RUN ./mvnw --batch-mode --no-transfer-progress clean package -DskipTests

# ========================================
# Stage 2: Runtime
# ========================================

FROM eclipse-temurin:25-jre AS runtime

WORKDIR /app

# Copy compiled application
COPY --from=build /app/target/*.jar app.jar

# Application port
EXPOSE 8080

# Start application
ENTRYPOINT ["java", "-jar", "app.jar"]
