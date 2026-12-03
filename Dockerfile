# ===== Etapa 1: Build =====
FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace

# Copiar Maven Wrapper y POM primero para aprovechar la caché de dependencias
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw
RUN ./mvnw dependency:go-offline -B

# Copiar código fuente y compilar el JAR ejecutable
COPY src/ src/
RUN ./mvnw clean package -DskipTests -B && mv target/*.jar /workspace/app.jar

# ===== Etapa 2: Runtime =====
FROM eclipse-temurin:21-jre-alpine AS runtime
WORKDIR /app

# Instalar tzdata (zona horaria) y curl (healthcheck), y crear usuario no-root
RUN apk add --no-cache tzdata curl \
    && addgroup -S spring \
    && adduser -S spring -G spring

ENV TZ=America/Lima \
    JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"

COPY --from=build --chown=spring:spring /workspace/app.jar /app/app.jar

USER spring:spring

EXPOSE 8081

HEALTHCHECK --interval=30s --timeout=5s --start-period=45s --retries=3 \
    CMD curl -fsS http://localhost:${SERVER_PORT:-8081}/actuator/health || exit 1

ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/app.jar"]
