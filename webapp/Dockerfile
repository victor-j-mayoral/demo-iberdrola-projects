FROM eclipse-temurin:25-jre

RUN apt-get update \
		&& apt-get install -y --no-install-recommends curl \
		&& rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY target/demo-iberdrola.war demo-iberdrola.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "demo-iberdrola.jar"]
