
# Autonomous FNOL Claims Processing Agent

## Overview
This project implements a lightweight autonomous agent that:

- Extracts fields from FNOL PDF documents
- Identifies missing fields
- Routes claims based on business rules
- Returns structured JSON output

## Tech Stack
- Java 17
- Spring Boot
- Apache PDFBox
- REST APIs

## How to Run

1. Build:
```
mvn clean install
```

2. Run:
```
mvn spring-boot:run
```

3. API Endpoint:
POST http://localhost:8080/api/claims/process

Form Data:
file: <upload PDF>

## Routing Rules

- Estimated damage < 25000 → Fast-track
- Missing mandatory fields → Manual review

## Output Format

```
{
 "extractedFields": {},
 "missingFields": [],
 "recommendedRoute": "",
 "reasoning": ""
}
```
