# Clientes Dos

Spring Boot REST API for creating, listing, updating, and deleting clients.

## Run locally

1. Install JDK 17 or newer and start MySQL.
2. Create the database with `CREATE DATABASE IF NOT EXISTS clientes;`. Hibernate creates the table on startup.
3. Run the following in PowerShell from the project folder. Set your MySQL username and password. Change `3307` to `3306` if your MySQL uses the default port.

```powershell
$env:DB_URL = 'jdbc:mysql://localhost:3307/clientes'
$env:DB_USERNAME = 'your_mysql_user'
$env:DB_PASSWORD = 'your_mysql_password'
.\mvnw.cmd spring-boot:run
```

## Test in Postman

Use `http://localhost:8080` as the base URL. For POST and PUT, choose **Body > raw > JSON**, paste the example, and click **Send**.

```json
{ "nombres": "Ana Torres", "correo": "ana@example.com", "telefono": "987654321" }
```

| Method | Path | Expected result |
| --- | --- | --- |
| POST | `/clientes` | `200 OK` with the saved client. Copy its `id`. |
| GET | `/clientes` | `200 OK` with the list of clients. |
| GET | `/clientes/{id}` | `200 OK` with the client you created. |
| PUT | `/clientes/{id}` | `200 OK` with updated values. Change a field in the JSON and send the full body. |
| DELETE | `/clientes/{id}` | `200 OK` with an empty body. List clients again to verify removal. |

Replace `{id}` with the ID from POST. To test validation, send a POST with `telefono` set to `123`. Expect `400 Bad Request` and a validation message.
