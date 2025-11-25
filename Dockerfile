
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .

COPY src ./src
COPY lib ./lib

RUN mvn install:install-file -Dfile=lib/apiSha256.jar -DgroupId=com.redsys -DartifactId=apiRedsys -Dversion=1.0.0 -Dpackaging=jar && \
    mvn install:install-file -Dfile=lib/bcprov-jdk15on-1.4.7.jar -DgroupId=org.bouncycastle -DartifactId=bcprov-jdk15on -Dversion=1.4.7 -Dpackaging=jar && \
    mvn install:install-file -Dfile=lib/org.json.jar -DgroupId=org.json -DartifactId=json -Dversion=1.0.0 -Dpackaging=jar

RUN mvn -B -q -DskipTests package

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
RUN adduser -S appuser
COPY --from=build /app/target/*.jar app.jar

RUN mkdir -p /uploads/img/productos
VOLUME ["/uploads"]

ENV SPRING_PROFILES_ACTIVE=prod \
    JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75 -Djava.security.egd=file:/dev/./urandom"
USER appuser
EXPOSE 8080
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar app.jar"]
