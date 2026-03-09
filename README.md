To build/update the Docker image, run the following command in the terminal:
docker build -t cloud-service .

To run the Docker container, use the following command:
docker run -p 8081:8089 cloud-service
Note: Your app still runs on 8089 internally, but you access it on 8081.