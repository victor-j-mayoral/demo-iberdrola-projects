FROM eclipse-temurin:25-jre

# 'root' user by default command execution
RUN apt-get update \
		&& apt-get install -y --no-install-recommends curl \
		&& rm -rf /var/lib/apt/lists/*

# Create an user with no privileges and UID 1001
RUN useradd --uid 1001 --create-home --shell /bin/bash demo_iberdrola

# From this point, commands and container process use 'demo_iberdrola'' user
USER demo_iberdrola
		
WORKDIR /home/demo_iberdrola


COPY target/demo-iberdrola.jar demo-iberdrola.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "demo-iberdrola.jar"]
