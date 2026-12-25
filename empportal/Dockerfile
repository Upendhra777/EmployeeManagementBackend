FROM eclipse-temurin:25-jdk

WORKDIR /app

# Install Maven
RUN apt-get update && apt-get install -y maven && rm -rf /var/lib/apt/lists/*

# Copy Spring Boot project
COPY . .

# Build the application
RUN mvn clean package -DskipTests

# Start Spring Boot application
CMD ["sh", "-c", "java -Dserver.port=${PORT:-10000} -jar target/*.jar"]