# GameFlix Backend (Spring Boot)

## Run with Docker (required for assignment)

### Option A: Build and run the image
From the folder that contains the `pom.xml` and `Dockerfile`:

```bash
# Build image
docker build -t gameflix-backend .

# Run container
docker run --rm -p 8080:8080 gameflix-backend
```

Open in your browser:

- http://localhost:8080

### Option B: Stop the container
If you ran it without `--rm`, find the container and stop it:

```bash
docker ps
docker stop <container_id>
```

## Notes
- This project uses an embedded H2 database (no MySQL container needed).
- The Docker image is built using a multi-stage build (Maven build stage + JRE runtime stage).
