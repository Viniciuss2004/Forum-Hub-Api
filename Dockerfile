# Etapa 1: compila o projeto com Maven
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copia o pom.xml antes do código para reaproveitar o cache das dependências
COPY pom.xml .
RUN mvn -q -B dependency:go-offline

COPY src src
RUN mvn -q -B package -DskipTests

# Etapa 2: imagem final, só com o Java e o jar
FROM eclipse-temurin:17-jre
WORKDIR /app

RUN useradd --system --no-create-home forum
COPY --from=build /app/target/*.jar app.jar
USER forum

EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=60", "-jar", "app.jar"]
