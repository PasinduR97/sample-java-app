# Java Spring Boot Web Application

This is a simple Spring Boot web application for deployment in Red Hat Developer Sandbox or OpenShift.

## Local Run

```bash
mvn clean package -DskipTests
java -jar target/java-web.jar
```

Open:

```text
http://localhost:8080
```

## Docker Build

```bash
docker build -t java-web .
docker run -p 8080:8080 java-web
```

## OpenShift Import from Git Values

```text
Git Repo URL: https://github.com/<your-username>/java-web.git
Git reference: main
Context dir: /
Dockerfile path: Dockerfile
Target port: 8080
Create route: Enabled
```

## Endpoints

```text
/               Web page
/api/message    Sample REST API
/api/health     Simple app health API
/actuator/health Spring Boot actuator health
```
