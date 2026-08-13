FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

RUN groupadd --system javatesting && useradd --system --gid javatesting --create-home javatesting

COPY target/java-testing-1.0.0.jar /app/app.jar
RUN chown javatesting:javatesting /app/app.jar

USER javatesting
EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=5s --start-period=20s CMD ["sh", "-c", "exec 3<>/dev/tcp/127.0.0.1/8080"]

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
