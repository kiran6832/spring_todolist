FROM openjdk:21

# Copy the JAR file to the correct directory
COPY target/todo_docker_app.jar /usr/app/

# Set the working directory
WORKDIR /usr/app

# Run the application
ENTRYPOINT ["java", "-jar", "todo_docker_app.jar"]
