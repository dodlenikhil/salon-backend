# Use official Java runtime
FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Copy project files
COPY . .

# Build the application
RUN ./mvnw clean package -DskipTests || mvn clean package -DskipTests

# Run the jar file
CMD ["java", "-jar", "target/Salon-0.0.1-SNAPSHOT.jar"]