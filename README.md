# Scalable URL Shortener

## Overview

A URL Shortener built using Spring Boot that converts long URLs into short, shareable links. The system supports custom aliases, click analytics, and URL expiration.

## Features

* URL Shortening
* URL Redirection
* Click Analytics
* Custom Aliases
* URL Expiration
* REST APIs
* Layered Architecture

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* H2 Database
* Maven

## Architecture

Client
↓
Controller
↓
Service
↓
Repository
↓
Database

## APIs

### Create Short URL

POST /api/urls

### Redirect

GET /{shortCode}

### Analytics

GET /api/analytics/{shortCode}

## Future Enhancements

* Redis Caching
* Docker Deployment
* QR Code Generation
* MySQL Integration
* Swagger Documentation
