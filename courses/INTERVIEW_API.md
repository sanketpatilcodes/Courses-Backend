# Interview API

## Base URL

When running locally, the API is available at:

```text
http://localhost:8080
```

The deployed base URL depends on the hosting environment.

## Get interview questions

Returns interview questions for a supported platform.

### Request

```http
GET /api/interviews/{platformSlug} HTTP/1.1
Host: localhost:8080
Accept: application/json
```

| Parameter | Location | Required | Example | Description |
| --- | --- | --- | --- | --- |
| `platformSlug` | URL path | Yes | `android` | The interview platform directory slug. |

There is no request body for this endpoint.

### cURL

```bash
curl --request GET \
  --url http://localhost:8080/api/interviews/android \
  --header 'Accept: application/json'
```

### Successful response

**Status:** `200 OK`

```json
{
  "success": true,
  "status": 200,
  "message": "Interview content loaded",
  "data": {
    "appName": "Android Interview Questions",
    "categories": [
      {
        "id": 1,
        "name": "Android Basics",
        "questions": [
          {
            "id": 101,
            "question": "What is Android?",
            "answer": "Android is an open-source mobile operating system based on the Linux kernel and primarily designed for touchscreen mobile devices."
          },
          {
            "id": 102,
            "question": "What are the main components of an Android application?",
            "answer": "The four main components are Activity, Service, Broadcast Receiver, and Content Provider."
          }
        ]
      },
      {
        "id": 2,
        "name": "Kotlin",
        "questions": [
          {
            "id": 201,
            "question": "What is the difference between val and var in Kotlin?",
            "answer": "val declares a read-only reference, while var declares a mutable variable whose value can be reassigned."
          }
        ]
      }
    ]
  }
}
```

The `categories` and `questions` arrays contain all records from the selected platform's JSON content file. The response example is shortened for readability.

## Error responses

### Interview platform not found

**Status:** `404 Not Found`

```json
{
  "success": false,
  "status": 404,
  "message": "Interview platform not found",
  "data": {
    "timestamp": "2026-12-14T00:26:46.612Z",
    "path": "See request URL"
  }
}
```

### Interview content file not found

**Status:** `404 Not Found`

```json
{
  "success": false,
  "status": 404,
  "message": "Interview content file not found",
  "data": {
    "timestamp": "2026-12-14T00:26:46.612Z",
    "path": "See request URL"
  }
}
```

### Server error

**Status:** `500 Internal Server Error`

```json
{
  "success": false,
  "status": 500,
  "message": "An unexpected error occurred",
  "data": {
    "timestamp": "2026-12-14T00:26:46.612Z",
    "path": "See request URL"
  }
}
```

## Available platform

The repository currently includes:

| `platformSlug` | Content |
| --- | --- |
| `android` | Android interview questions |

