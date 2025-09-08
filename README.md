# payment-api-2.0 🚀

A Spring Boot REST API that processes bulk **payment cancellations/reversals** from a CSV file.  
The API reads **transaction IDs** from an uploaded CSV file, performs mock cancellations (simulating Adyen/Braintree style APIs), logs the results, and generates an **output CSV file** with success/failure status.

---

## 📂 Project Structure
payment-api-2.0
└── src/main/java/com/code/paymentapi
├── controller # REST controllers
├── service # Business logic
├── model # Data models
└── util # Helper classes (CSV read/write)


---

## ⚡ Features
- REST API with Spring Boot
- Upload CSV with transaction IDs
- Bulk cancel/reverse transactions
- Generate logs for each transaction
- Create output CSV file with results
- Java 8 Streams & Lambdas
- Easy to extend for real payment gateways (Adyen, Braintree)

---

## 🛠️ Tech Stack
- Java 8
- Spring Boot 3.x
- Maven
- OpenCSV (for CSV parsing)
- Postman (for testing)

---

The app will start at: http://localhost:8080

📡 API Endpoints
POST /api/payments/bulk-cancel

Upload a CSV file with transaction IDs.

Returns JSON response with success/failure for each transaction.

Logs results in console.

Generates output file: output/results.csv

Example Request in Postman

Select POST → http://localhost:8080/api/payments/bulk-cancel

Go to Body → form-data

Add key:

file (type = File) → Upload your transactions.csv

Example Input CSV
TXN123
TXN124
123ABC

Example JSON Response
[
  {
    "transactionId": "TXN123",
    "status": "SUCCESS",
    "message": "Transaction cancelled"
  },
  {
    "transactionId": "TXN124",
    "status": "SUCCESS",
    "message": "Transaction cancelled"
  },
  {
    "transactionId": "123ABC",
    "status": "FAILED",
    "message": "Invalid transaction ID format"
  }
]

Example Output CSV (output/results.csv)
Transaction ID,Status,Message
TXN123,SUCCESS,Transaction cancelled
TXN124,SUCCESS,Transaction cancelled
123ABC,FAILED,Invalid transaction ID format
