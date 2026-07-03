# i2i Academy - Spring Boot 5

This project was developed as part of the i2i Academy Spring Boot assignment. The goal is to build a basic Spring Boot application with a simple REST endpoint, run it locally, and then replicate the exact same setup on a Google Cloud Virtual Machine (VM).

## About the Project

The application exposes a single endpoint defined with `@RestController`, which returns a simple welcome message. The purpose is to gain hands-on experience with the core mechanics of Spring Boot (controllers, the embedded Tomcat server, component scanning) and to deploy the same application both locally and on a cloud environment.

## Tech Stack

- Java 22
- Spring Boot 4.1.0
- Maven
- Embedded Tomcat

## Endpoint

| Method | Path | Description |
|--------|------|--------------|
| GET | `/` | Returns the message "Welcome to i2i Academy" |

## Running Locally

1. Clone this repository:
   ```bash
   git clone https://github.com/your-username/i2i-Academy-Spring-Boot-5.git
   cd i2i-Academy-Spring-Boot-5
   ```

2. Run the application using the Maven Wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```

3. Open your browser and navigate to:
   ```
   http://localhost:8080
   ```

## Running on the Cloud (Google Cloud VM)

1. Package the project:
   ```bash
   ./mvnw clean package
   ```

2. Transfer the generated jar file (located under `target/`) to the VM (via SCP or the file upload feature in the Google Cloud Console SSH window).

3. Make sure the JDK is installed on the VM:
   ```bash
   java -version
   ```

4. Run the application on the VM:
   ```bash
   java -jar i2i-Academy-Spring-Boot-5-0.0.1-SNAPSHOT.jar
   ```

5. Create a firewall rule in Google Cloud Console under **VPC network → Firewall** to allow traffic on port 8080 (Source IP range: `0.0.0.0/0`, Protocol/Port: `tcp:8080`).

6. Test using the VM's external IP address:
   ```
   http://VM_EXTERNAL_IP:8080
   ```

- Auto-generated folders such as `target/` and `.idea/` are excluded from the repository via `.gitignore`.
- The application runs on Spring Boot's embedded Tomcat server, so no separate server installation is required.
