# syntax=docker/dockerfile:1
#
# The ArcClash backend as a container for LOCAL DEVELOPMENT ONLY (ADR-0002: prototype access
# control, never deploy this publicly). Built and started by the `app` profile of ../compose.yaml.

FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace
COPY . .
# Tolerate a Windows checkout: strip CR line endings from the wrapper and run it through sh, so
# neither line endings nor a missing executable bit can break the build.
RUN sed -i 's/\r$//' mvnw .mvn/wrapper/maven-wrapper.properties
# The tests need Docker (Testcontainers) and run with `./mvnw verify` and in CI, not here.
RUN --mount=type=cache,target=/root/.m2 \
    sh mvnw --batch-mode --quiet package -DskipTests -Djacoco.skip=true \
 && cp target/backend-*.jar /workspace/app.jar

FROM eclipse-temurin:21-jre
RUN useradd --system --no-create-home --uid 10001 arcclash
WORKDIR /app
COPY --from=build /workspace/app.jar app.jar
USER arcclash
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
