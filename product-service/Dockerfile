# Étape 1 : Build avec Maven
FROM maven:3.9.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .

# Génère application.yml propre dans le conteneur
RUN mkdir -p src/main/resources && \
    echo 'server:' > src/main/resources/application.yml && \
    echo '  port: 8081' >> src/main/resources/application.yml && \
    echo '' >> src/main/resources/application.yml && \
    echo 'spring:' >> src/main/resources/application.yml && \
    echo '  application:' >> src/main/resources/application.yml && \
    echo '    name: product-service' >> src/main/resources/application.yml && \
    echo '  r2dbc:' >> src/main/resources/application.yml && \
    echo '    enabled: false' >> src/main/resources/application.yml && \
    echo '  jpa:' >> src/main/resources/application.yml && \
    echo '    hibernate:' >> src/main/resources/application.yml && \
    echo '      ddl-auto: create' >> src/main/resources/application.yml && \
    echo '  datasource:' >> src/main/resources/application.yml && \
    echo '    url: jdbc:h2:mem:testdb' >> src/main/resources/application.yml && \
    echo '    driver-class-name: org.h2.Driver' >> src/main/resources/application.yml && \
    echo '    username: sa' >> src/main/resources/application.yml && \
    echo '    password: password' >> src/main/resources/application.yml && \
    echo '  h2:' >> src/main/resources/application.yml && \
    echo '    console:' >> src/main/resources/application.yml && \
    echo '      enabled: true' >> src/main/resources/application.yml && \
    echo '  sql:' >> src/main/resources/application.yml && \
    echo '    init:' >> src/main/resources/application.yml && \
    echo '      mode: always' >> src/main/resources/application.yml && \
    echo '      schema-locations: classpath:schema.sql' >> src/main/resources/application.yml && \
    echo '      data-locations: classpath:data.sql' >> src/main/resources/application.yml && \
    echo 'eureka:' >> src/main/resources/application.yml && \
    echo '  client:' >> src/main/resources/application.yml && \
    echo '    service-url:' >> src/main/resources/application.yml && \
    echo '      defaultZone: http://eureka:8761/eureka/' >> src/main/resources/application.yml && \
    echo 'logging:' >> src/main/resources/application.yml && \
    echo '  level:' >> src/main/resources/application.yml && \
    echo '    org.springframework.web: DEBUG' >> src/main/resources/application.yml

# Copie le code source et les fichiers SQL
COPY src/main/java ./src/main/java
COPY src/main/resources/schema.sql ./src/main/resources/schema.sql
COPY src/main/resources/data.sql ./src/main/resources/data.sql

# Build
RUN mvn clean package -DskipTests

# Étape 2 : Runtime
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
