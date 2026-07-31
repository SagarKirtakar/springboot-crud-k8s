# springboot-crud-k8s

Run & Deploy Spring Boot CRUD Application With MySQL on K8S

Deployment is a Kubernetes object that manages Pods. It ensures the desired number of application instances are always running, automatically recreates failed Pods, performs rolling updates, and uses a Docker image to create Pods. In our project, the Deployment runs two replicas of the Spring Boot application and passes database configuration using environment variables.
