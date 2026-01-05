FROM openjdk:17-bullseye

WORKDIR /app
# TODO Part 3: Complete Dockerfile to create a deployable server application

# TODO: Copy the compiled jar
COPY build/libs/*.jar app.jar
# TODO: Copy the start.sh script
COPY start.sh .
# TODO: Make start.sh executable
RUN chmod 770 start.sh
# TODO: Set the start command
CMD ./start.sh