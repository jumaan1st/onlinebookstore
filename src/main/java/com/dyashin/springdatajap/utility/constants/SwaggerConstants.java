package com.dyashin.springdatajap.utility.constants;

public class SwaggerConstants {
    public static final String API_TITLE = "Online Bookstore API";
    public static final String API_VERSION = "1.0";

    public static final String API_DESCRIPTION = """
            The Online Bookstore Management System is a RESTful backend application built using Spring Boot and Spring Data JPA.
            It allows the management of Books, Authors, and Publishers through well-structured API endpoints.

            Key Features:
            • Create, Read, Update, and Delete (CRUD) operations for books, authors, and publishers.
            • Pagination and Sorting for large book catalog browsing.
            • Search and filtering using dynamic queries and custom @Query methods.
            • Entity relationships implemented using JPA/Hibernate (Book ↔ Author ↔ Publisher).
            • Soft delete support to preserve historical data.
            • Batch operations and optimized fetching to improve performance.
            • JSON-based REST endpoints suitable for integration with any frontend or mobile app.

            Technology Stack:
            • Backend: Spring Boot 3+, Spring Data JPA, Hibernate
            • Database: MySQL or PostgreSQL
            • API Documentation: Swagger / OpenAPI
            • Build Tool: Maven or Gradle

            This documentation provides all available API endpoints for interacting with the Online Bookstore System.
            """;
}

