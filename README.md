# First-Java-CRUD-REST

Customer CRUD application with a Vaadin GUI and a REST API. Assignment "First Java CRUD – REST API Extension", course Team Project – IT, Vistula University.

**Student ID: 73196**

The project is based on my earlier First Java CRUD lab (the Spring guide "Creating CRUD UI with Vaadin"). This repository adds an `email` field and a REST API. The GUI and the REST API use the same `CustomerRepository`, so they work on the same data.

## How to run

You need JDK 21. Nothing else has to be installed, Gradle is started by the wrapper.

Windows:

```
gradlew.bat bootRun
```

Linux / macOS:

```
./gradlew bootRun
```

Then open:

- GUI: http://localhost:8080
- REST API: http://localhost:8080/api/customers

The data is stored in an H2 in-memory database. Five sample customers are created on every start, and all changes are lost when the application stops.

Run the tests with `gradlew.bat test`.

## API endpoints

All requests and responses use JSON. A customer looks like this:

```json
{"id": 1, "firstName": "Jack", "lastName": "Bauer", "email": "jack.bauer@example.com"}
```

The body of `POST` and `PUT` has `firstName`, `lastName` and `email` (no `id`). All three are required and `email` must look like an email address.

- `GET /api/customers` – returns all customers. `200 OK`.
- `GET /api/customers?name=John` – returns customers whose first name or last name contains the text, case-insensitive. `200 OK`.
- `GET /api/customers/{id}` – returns one customer. `200 OK`, or `404 Not Found`.
- `POST /api/customers` – creates a customer. `201 Created` with the new customer in the body and a `Location` header, or `400 Bad Request`.
- `PUT /api/customers/{id}` – updates a customer. `200 OK` with the updated customer, `404 Not Found`, or `400 Bad Request`.
- `DELETE /api/customers/{id}` – deletes a customer. `204 No Content`, or `404 Not Found`.
- `GET /api/customers/statistics` – returns `totalCustomers` and `contributorStudentId`. Implemented by my partner through a Pull Request.
- `GET /api/info` – returns `studentId`, `applicationName` and `version`. No authentication.

`400 Bad Request` is also returned when the id in the URL is not a number or the body is not valid JSON.

Every error has the same JSON format:

```json
{"status": 404, "error": "Not Found", "message": "Customer with id 999 not found"}
```

## Example requests

The same requests are in [requests.http](requests.http) for the IntelliJ IDEA HTTP Client. With curl (bash):

```bash
# all customers
curl http://localhost:8080/api/customers

# filter by name
curl "http://localhost:8080/api/customers?name=bau"

# one customer
curl http://localhost:8080/api/customers/1

# create
curl -i -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith","email":"john.smith@example.com"}'

# update
curl -X PUT http://localhost:8080/api/customers/6 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Johnny","lastName":"Smith","email":"johnny.smith@example.com"}'

# delete
curl -i -X DELETE http://localhost:8080/api/customers/6

# error: 404
curl -i http://localhost:8080/api/customers/999

# statistics and application info
curl http://localhost:8080/api/customers/statistics
curl http://localhost:8080/api/info
```

## Project structure

All classes are in `src/main/java/com/example/crudwithvaadin`:

- `Customer` – JPA entity.
- `CustomerRepository` – Spring Data repository, used by the GUI and by the REST API.
- `CustomerService` – logic of the REST API: validation, filter, "not found".
- `CustomerRestController` – the `/api/customers` endpoints.
- `ApiExceptionHandler` – turns exceptions into `400` and `404` JSON responses.
- `InfoController` – the `/api/info` endpoint, values come from `application.properties`.
- `MainView`, `CustomerEditor` – Vaadin GUI.

## Team collaboration

Partner: student 71616 ([vistula-team-project-71616](https://github.com/vistula-team-project-71616)).

- Partner's Pull Request in this repository (statistics endpoint): not opened yet
- My Pull Request in the partner's repository (statistics endpoint): not opened yet

## Screenshots

Screenshots are in the [doc](doc) directory.
