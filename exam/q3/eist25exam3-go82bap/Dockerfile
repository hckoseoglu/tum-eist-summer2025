# Use ghcr.io/ls1-courses/artemis-dos-gcc:latest as base image
FROM ghcr.io/ls1-courses/artemis-dos-gcc:latest

# Set the working directory in the container to /usr/src/spaceship
WORKDIR /usr/src/spaceship

# Copy the current directory contents into the container's app directory
COPY . .

# Compile the C program using make
RUN make

# Command to run the app
CMD ./spaceship