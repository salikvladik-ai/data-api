# 📊 Data Aggregation API

This project provides a unified REST API endpoint to retrieve user data aggregated from multiple databases  
(e.g., **MySQL**, **PostgreSQL**, **SQL Server**).

---

## 🧩 Features

- ✅ REST API defined using **OpenAPI / Swagger** annotations
- 🗄️ Integration with multiple databases
- 🐳 Containerized setup with **Docker Compose**
- 🧰 Example initialization scripts for **PostgreSQL** and **SQL Server**

---

## 🚀 How to Run the Application

Follow these steps to build and run the project locally:

## 1️⃣ Build the Application
```bash
mvn clean package
```
## 2️⃣ Start the Databases

Make sure you have Docker running, then start all services:

```bash
docker compose up -d
```
## 3️⃣ Initialize the Databases

Once containers are up, run the initialization scripts
to create tables and insert sample data:

```bash
docker cp scripts/postgres/initDb.sql postgres-db:/tmp/initDb.sql
docker exec -i postgres-db psql -U pg -d db_pg -f /tmp/initDb.sql
```

```bash
NETWORK=$(docker inspect mssql-db --format '{{range $k,$v := .NetworkSettings.Networks}}{{$k}}{{end}}')

docker run --rm --network "$NETWORK" -v "$(pwd)/scripts/mssql":/scripts mcr.microsoft.com/mssql-tools:latest \
  bash -c "/opt/mssql-tools/bin/sqlcmd -S mssql-db -U SA -P 'mssql1Ipw' -i /scripts/initDb.sql"

```

## 4️⃣ Run the Application

You can start the application manually from your IDE or via terminal:
```bash
mvn spring-boot:run -Dspring-boot.run.main-class=com.example.aggregation.DataApiApplication
```

## 📘 API Documentation

Once the application is running, open your browser and visit:

👉 http://localhost:8080/swagger-ui/index.html

to explore the automatically generated Swagger / OpenAPI documentation.