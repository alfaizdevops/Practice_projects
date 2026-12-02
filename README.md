# Java Jenkins Practice Project

A deliberately small Java + Maven project for practicing Git, GitHub and Jenkins CI pipelines.

## Requirements
- JDK 17 or later
- Apache Maven 3.8+
- Git
- Jenkins with the Pipeline and JUnit plugins (for Jenkins practice)

## Run locally

Check tools:

```bash
java -version
mvn -version
git --version
```

Build and run tests:

```bash
mvn clean test
```

Package the application:

```bash
mvn clean package
```

Run the generated JAR:

```bash
java -jar target/java-jenkins-practice-1.0.0.jar
java -jar target/java-jenkins-practice-1.0.0.jar Alfaiz
```

Expected output:

```text
Hello, Alfaiz! Your Java CI/CD project is running.
```

## Git practice

Initialize and make your first commit:

```bash
git init
git add .
git commit -m "Initial Java project"
git branch -M main
```

Create an empty GitHub repository, then connect and push:

```bash
git remote add origin https://github.com/YOUR-USERNAME/java-jenkins-practice.git
git push -u origin main
```

Practice branches and merges:

```bash
git switch -c feature/update-greeting
# Make a small change in App.java
git add .
git commit -m "Update greeting"
git push -u origin feature/update-greeting
```

Then create a Pull Request on GitHub and merge it into `main`.

## Jenkins practice

1. Install/configure JDK 17 and Maven on the Jenkins controller or agent.
2. In **Manage Jenkins > Tools**, configure a Maven installation named `Maven3`.
3. Push this project to GitHub.
4. In Jenkins, choose **New Item > Pipeline**.
5. Select **Pipeline script from SCM**, choose **Git**, enter your repository URL and branch (`*/main`).
6. Set Script Path to `Jenkinsfile`, save, and click **Build Now**.

The pipeline runs Checkout → Build → Unit Tests → Package → Run Application.
It publishes JUnit test results and archives the generated JAR.

### Important for Windows-based Jenkins agents
The included Jenkinsfile uses Linux shell steps (`sh`). If your Jenkins agent runs Windows, replace each `sh` with `bat`, for example:

```groovy
bat 'mvn -B clean compile'
```

Also ensure `mvn` and `java` are available in the agent's PATH.

## Suggested exercises

1. Change the greeting and add a matching JUnit test.
2. Intentionally break a test and observe the Jenkins build fail.
3. Fix the test and confirm the next build passes.
4. Create a feature branch and merge it using a Pull Request.
5. Add a pipeline stage that prints the Java and Maven versions.
6. Add a build number to the application output using an environment variable.
7. Configure a GitHub webhook so pushes trigger Jenkins automatically.

## Project structure

```text
java-jenkins-practice/
├── Jenkinsfile
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/java/com/practice/App.java
    └── test/java/com/practice/AppTest.java
```
