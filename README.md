Webhook SQL Challenge – Spring Boot

This project is a Spring Boot application that solves the HealthRx hiring challenge.
On startup, the app:

Generates a webhook by calling the API with candidate details.

Retrieves the assigned SQL problem (based on regNo).

Solves the SQL problem (query provided in SqlSolver.java).

Submits the final SQL query to the generated webhook using a JWT token.

🚀 Project Setup
Prerequisites

Java 17+

Git

No need to install Maven (wrapper included: mvnw / mvnw.cmd)

Clone & Run
git clone https://github.com/<your-username>/webhook-sql.git
cd webhook-sql

# Build
./mvnw clean package        # Linux / Mac
.\mvnw.cmd clean package    # Windows

# Run the application
java -jar target/webhook-sql-1.0.0.jar

📂 Project Structure
src/main/java/com/example/webhooksql/
 ├── WebhookSqlApplication.java   # Main entry point
 ├── StartupRunner.java           # Executes on startup
 ├── HiringClient.java            # Handles REST API calls
 ├── SqlSolver.java               # SQL solution placeholder (add your query here)
 ├── dto/                         # DTOs for API requests/responses
 └── config/AppProperties.java    # Candidate details (name, regNo, email)

src/main/resources/
 └── application.yml              # Preconfigured candidate info

✏️ How to Add Your SQL Solution

Open SqlSolver.java.

Replace the TODO with your final SQL query (since 22BCE20362 → last two digits = 62 → Even → Question 2).

@Component
public class SqlSolver {
    public String solve() {
        return "YOUR_SQL_QUERY_HERE";
    }
}


Rebuild the project and run again:

./mvnw clean package
java -jar target/webhook-sql-1.0.0.jar

📤 Submission

Push the project to a public GitHub repo.

Build the JAR (target/webhook-sql-1.0.0.jar).

Create a GitHub Release and upload the JAR for a downloadable link.

Example submission:

GitHub Repo: https://github.com/<your-username>/webhook-sql.git

Public JAR Link: https://github.com/<your-username>/webhook-sql/releases/download/v1.0/webhook-sql-1.0.0.jar
