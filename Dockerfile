FROM container-registry.oracle.com/graalvm/native-image:23-ol8 AS builder

RUN microdnf install -y gzip tar && \
    microdnf clean all

WORKDIR /app

COPY mvnw .
COPY mvnw.cmd .
COPY .mvn .mvn
COPY pom.xml .

RUN chmod +x ./mvnw

RUN ./mvnw dependency:go-offline -B

COPY src src

RUN ./mvnw -Pnative native:compile -DskipTests

FROM gcr.io/distroless/java-base-debian12

WORKDIR /app

COPY --from=builder /app/target/lambda .

ENTRYPOINT ["./lambda"]
