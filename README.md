# DuckDuckGo Search API - Spring Boot Application

A Spring Boot REST API application that provides search functionality through DuckDuckGo's Instant Answer API.

## Features

- **Text Search**: General web search queries
- **Image Search**: Search for images
- **News Search**: Search for news articles
- **Video Search**: Search for videos
- **Book Search**: Search for books

## Technology Stack

- **Java 21**
- **Spring Boot 3.5.9**
- **Spring Web (MVC)**
- **Jackson (JSON deserialization)**
- **Gradle** (Build tool)

## Project Structure

```
src/
├── main/java/com/example/duckduckgo/
│   ├── controller/
│   │   └── SearchController.java       # REST API endpoints
│   ├── service/
│   │   └── DuckDuckGoService.java      # Business logic for DuckDuckGo API calls
│   └── dto/
│       └── SearchResponse.java         # Data Transfer Object for API responses
└── test/java/com/example/duckduckgo/
    └── DuckduckgoApplicationTests.java # Unit tests
```

## Getting Started

### Prerequisites

- Java 21 or higher
- Gradle 7.0 or higher

### Installation

1. Clone the repository or extract the project files
2. Navigate to the project directory:
   ```bash
   cd duckduckgo
   ```

3. Build the project:
   ```bash
   gradle clean build
   ```

4. Run the application:
   ```bash
   gradle bootRun
   ```

The application will start on `http://localhost:8080`

## API Endpoints

All endpoints require a `q` (query) parameter.

### 1. Text Search
**Endpoint:** `GET /api/search`

**Example:**
```bash
curl "http://localhost:8080/api/search?q=Java"
```

**Response:**
```json
{
  "abstractText": "Java is a high-level...",
  "abstractSource": "Wikipedia",
  "answer": "...",
  "heading": "Java",
  "relatedTopics": [...],
  "results": [...]
}
```

### 2. Image Search
**Endpoint:** `GET /api/search/images`

**Example:**
```bash
curl "http://localhost:8080/api/search/images?q=nature"
```

**Response:**
Returns image search results with image URLs and metadata.

### 3. News Search
**Endpoint:** `GET /api/search/news`

**Example:**
```bash
curl "http://localhost:8080/api/search/news?q=technology"
```

**Response:**
Returns news articles related to the search query.

### 4. Video Search
**Endpoint:** `GET /api/search/videos`

**Example:**
```bash
curl "http://localhost:8080/api/search/videos?q=tutorial"
```

**Response:**
Returns video search results with video information.

### 5. Book Search
**Endpoint:** `GET /api/search/books`

**Example:**
```bash
curl "http://localhost:8080/api/search/books?q=programming"
```

**Response:**
Returns book search results with book information.

## Usage Examples

### Format JSON Response
```bash
curl -s "http://localhost:8080/api/search?q=Python" | jq .
```

### Pretty Print and View First 50 Lines
```bash
curl -s "http://localhost:8080/api/search?q=Spring" | jq . | head -50
```

### Extract Specific Fields
```bash
# Get abstract text
curl -s "http://localhost:8080/api/search?q=Java" | jq '.abstractText'

# Get related topics
curl -s "http://localhost:8080/api/search?q=Java" | jq '.relatedTopics'
```

## Response Structure

The API returns a `SearchResponse` object with the following fields:

| Field | Type | Description |
|-------|------|-------------|
| abstractText | String | Short abstract of the result |
| abstractSource | String | Source of the abstract |
| abstractTextFull | String | Full abstract text |
| abstractUrl | String | URL to the abstract source |
| answer | String | Direct answer if available |
| answerType | String | Type of answer |
| definition | String | Definition if available |
| definitionSource | String | Source of the definition |
| definitionUrl | String | URL to definition source |
| entity | String | Entity information |
| heading | String | Main heading |
| image | String | Image URL |
| imageHeight | Integer | Image height in pixels |
| imageWidth | Integer | Image width in pixels |
| infobox | Object | Information box data |
| redirect | String | Redirect URL if applicable |
| relatedTopics | List | Related search topics |
| results | List | Search results |
| type | String | Type of result |
| meta | Map | Metadata information |

## Error Handling

If an error occurs during the search, the API returns a 500 status code with an error message:

```json
{
  "error": "Failed to search DuckDuckGo: [error details]"
}
```

## Configuration

### User-Agent Header
The service automatically adds a User-Agent header to DuckDuckGo API requests to avoid 403 Forbidden responses. This is configured in `DuckDuckGoService.java`.

### Timeout
Default timeout for API requests is set to 5 seconds.

## Build and Run

### Build JAR
```bash
gradle build
```

This creates a JAR file in `build/libs/`.

### Run JAR
```bash
java -jar build/libs/duckduckgo-0.0.1-SNAPSHOT.jar
```

## Dependencies

```gradle
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-web'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}
```

## Testing

Run the test suite:
```bash
gradle test
```

## External API

This application uses the **DuckDuckGo Instant Answer API**:
- **Endpoint:** `https://api.duckduckgo.com/`
- **Format:** JSON
- **Authentication:** None required
- **Rate Limiting:** Follow DuckDuckGo's usage policies

## Notes

- Unknown fields from the DuckDuckGo API response are automatically ignored to prevent deserialization errors
- The `Infobox` field can be either a String or a Map depending on the search result
- All responses include comprehensive metadata for parsing and filtering

## License

This project is provided as-is for educational purposes.

## Support

For issues or questions, please refer to the DuckDuckGo API documentation or check the application logs for error details.
