# Bajaj Finserv Health (BFHL) REST API Assignment

A clean, light, and robust Spring Boot REST API built for the Bajaj recruitment round. It processes mixed input arrays, extracts categorised data structures, computes sums, and generates a formatted reversed character sequence with alternating capitalization.

## Base Endpoint
- **Method:** `POST`
- **Route:** `/bfhl`

## Sample JSON Request
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

## Sample JSON Response (Status 200)
```json
{
  "is_success": true,
  "user_id": "pradarsh_kumar_mishra_15092003",
  "email": "pradarsh.kumar@xyz.com",
  "roll_number": "21BCE10223",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

## Local Development

### Prerequisites
- JDK 17
- Maven 3.x

### Build & Run
1. Build the project:
   ```bash
   mvn clean install
   ```
2. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080` and expose the endpoint at `/bfhl`.

## Render Deployment
- **Deployment Endpoint:** `https://bajaj-bfhl-assignment-round.onrender.com/bfhl`
