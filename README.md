📌 Task: Student REST API with Exception Handling
🔹 Controller Layer (StudentController)

Configured @RestController with base mapping /api.

Added endpoints:

GET /students → returns all students.

GET /students/{id} → returns student by index.

GET / → returns a simple "Hello Bijay" message.

🔹 Data Initialization

Created an in-memory List<Student> in the constructor.

Preloaded with sample student data (Bijay, Sneha, Shreyasree).

🔹 Exception Handling

Custom Exception

StudentNotFoundException thrown when invalid student ID is requested.

Error Response

StudentErrorResponse used to send structured error details (status, message, timestamp).

Handlers

Specific handler for StudentNotFoundException → returns 404 NOT FOUND.

Generic handler for all other exceptions → returns structured response.

🔹 HTTP Responses

Used ResponseEntity<StudentErrorResponse> for proper status codes.

Differentiated between "Not Found" and "Catch All" exceptions.
