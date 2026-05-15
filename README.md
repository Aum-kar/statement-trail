# statement-trail

`statement-trail` is a backend project focused on parsing bank statement PDF files, storing extracted transaction data, and building analytical capabilities on top of it.

This project is a continuation and redesign of my previous project:
- [java-pdf-parser](https://github.com/Aum-kar/java-pdf-parser.git?utm_source=chatgpt.com)

The earlier project was built as a simple Maven quickstart application. As the scope grew, the structure became difficult to scale and maintain.  
This project rebuilds the idea using Spring Boot with a cleaner and more extensible architecture.

---

## Current Status

Initial project setup.

This commit only contains:
- Spring Boot project structure
- Dependency setup
- PostgreSQL configuration support
- PDF processing libraries
- Base foundation for future development

> No business logic has been implemented yet.

---

## Planned Features

- Upload bank statement PDFs
- Parse statement tables and transaction data
- Store parsed data in PostgreSQL
- Transaction analysis and insights
- Duplicate detection and tracking
- Multi-bank parser support
- Automated statement ingestion from email
- REST APIs for uploads and analytics

---

## Tech Stack

### Backend
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA

### Database
- PostgreSQL

### PDF Processing
- Apache PDFBox
- Tabula

### Utilities
- Lombok

---

## Dependencies

Main libraries currently included:

- `spring-boot-starter-webmvc`
- `spring-boot-starter-data-jpa`
- `postgresql`
- `pdfbox`
- `tabula`

---

## Project Goal

The long-term goal of this project is not just PDF parsing, but building a reliable pipeline that can:
1. Collect statements
2. Extract structured financial data
3. Maintain historical records
4. Generate meaningful analysis from transaction history

---

## Future Direction

Initially, statements will be uploaded manually using Postman or a frontend UI.

As the project evolves, the ingestion process may be automated by integrating with email providers to fetch incoming bank statements directly.

---

## License

This project is currently under development.