# Insurtech API

Insurance Quotes Management REST API for managing insurance providers and quotes.

![insure tech swagger ui](insuretech-swagger-screenshot.png)

## Technology Stack

- **Java 21** with **Spring Boot 3.4.6**
- **PostgreSQL** - Primary database
- **Redis** - Caching and distributed rate limiting
- **Spring Data JPA** - Database access
- **Liquibase** - Database migrations
- **SpringDoc OpenAPI** - API documentation (Swagger)
- **Redisson** - Distributed rate limiting

## Low-Level Design

### Architecture Layers

```
┌─────────────────────────────────────┐
│         Controllers (REST)          │
│  InsuranceQuotesController          │
│  QuotesAdminController              │
│  ProviderAdminController            │
└─────────────────────────────────────┘
                   │
                   ▼
┌─────────────────────────────────────┐
│         Services (Business)         │
│  InsuranceQuotesService             │
│  InsuranceProvidersService          │
└─────────────────────────────────────┘
                   │
                   ▼
┌─────────────────────────────────────┐
│       Repositories (Data Access)    │
│  InsuranceQuotesRepository          │
│  InsuranceProvidersRepository       │
└─────────────────────────────────────┘
                   │
                   ▼
┌─────────────────────────────────────┐
│        Domain (Entities)            │
│  InsuranceQuotes                    │
│  InsuranceProviders                 │
└─────────────────────────────────────┘
```

### Key Components

| Component | Description |
|-----------|-------------|
| **DTOs** | `CreateQuoteRequest`, `AggregateQuoteResponse` |
| **Response** | `QuoteResponse`, `InsuranceProviderListDto` |
| **Constants** | `CoverageType` (HEALTH, CAR, PET, BIKE) |
| **Caching** | Redis with 5-minute TTL for aggregate quotes |
| **Rate Limiting** | Redisson-based distributed rate limiting |

## API Endpoints

### Provider API

| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/provider` | List all providers (paginated) |

**Query Parameters:**
- `page` (default: 0) - Page number
- `size` (default: 10) - Page size
- `sortBy` (default: "id") - Sort field
- `ascending` (default: true) - Sort direction

**Rate Limit:** 10 requests/minute per IP

---

### Quote API (Admin)

#### Create Quote
| Method | Endpoint | Description |
|--------|----------|-------------|
| **POST** | `/quote` | Create a new quote |

**Request Body:**
```json
{
  "providerTitle": "UAE-HEALTH",
  "coverage": "HEALTH",
  "amount": 1000.00,
  "taxAmount": 50.00
}
```

#### Get Quote by ID
| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/quote/{id}` | Get quote by ID |

#### Update Quote
| Method | Endpoint | Description |
|--------|----------|-------------|
| **PUT** | `/quote/{id}` | Update existing quote |

**Request Body:** Same as Create Quote

#### Delete Quote
| Method | Endpoint | Description |
|--------|----------|-------------|
| **DELETE** | `/quote/{id}` | Soft delete quote |

#### List Quotes
| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/quote` | List all quotes (paginated) |

**Query Parameters:**
- `page` (default: 0) - Page number
- `size` (default: 10) - Page size
- `sortBy` (default: "id") - Sort field
- `ascending` (default: true) - Sort direction

**Rate Limit:** 10 requests/minute per IP

---

### Quote Aggregation

| Method | Endpoint | Description |
|--------|----------|-------------|
| **GET** | `/quotes/aggregate` | Get best quote (lowest price) |

**Response:**
```json
{
  "bestQuote": { ... },
  "sortedQuotes": [ ... ],
  "criteria": "LOWEST_PRICE"
}
```

Returns all quotes sorted by grand total (lowest first), with the best quote being the cheapest.

---

## Configuration

| Property | Default Value |
|----------|---------------|
| Server Port | 9099 |
| Database URL | jdbc:postgresql://localhost:5432/insuretech |
| Redis Host | localhost |
| Redis Port | 6379 |

### Swagger UI

Access the interactive API documentation at:

```
http://localhost:9099/api-docs/swagger-ui/index.html
```

### API Docs (OpenAPI JSON)

```
http://localhost:9099/api-docs/manual
```

## Building & Running

### Local Development

```bash
./mvnw spring-boot:run
```

### Docker

```bash
docker-compose up -d
```

### Build JAR

```bash
./mvnw clean package -DskipTests
```

## Coverage Types

- `HEALTH` - Health insurance
- `CAR` - Car insurance
- `PET` - Pet insurance
- `BIKE` - Bike insurance
