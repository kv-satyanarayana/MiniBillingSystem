
# Use Java 17 environment
FROM eclipse-temurin:17-jdk

# Set working directory inside container
WORKDIR /app

# Copy all Java files into container
COPY *.java ./

# Compile Java files
RUN javac *.java

# Run the application
CMD ["java", "Main"]
