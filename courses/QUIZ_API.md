# Quiz API

## Base URL

```text
http://localhost:8080
```

## 1. Get quiz topics

Returns the available quiz topics, such as Android and Kotlin.

### Request

```http
GET /api/quiz/topics HTTP/1.1
Host: localhost:8080
Accept: application/json
```

### cURL

```bash
curl --request GET \
  --url http://localhost:8080/api/quiz/topics \
  --header 'Accept: application/json'
```

### Response

**Status:** `200 OK`

```json
{
  "success": true,
  "status": 200,
  "message": "Quiz topics loaded",
  "data": [
    {
      "id": "android",
      "name": "Android",
      "description": "Android application development",
      "icon": "android",
      "questionCount": 50,
      "file": "Android.json"
    },
    {
      "id": "kotlin",
      "name": "Kotlin",
      "description": "Kotlin programming language",
      "icon": "code",
      "questionCount": 50,
      "file": "Kotlin.json"
    }
  ]
}
```

## 2. Get a specific quiz topic

Returns the subtopics and questions for one topic.

### Request

```http
GET /api/quiz/topics/{topicId} HTTP/1.1
Host: localhost:8080
Accept: application/json
```

| Parameter | Location | Required | Example | Description |
| --- | --- | --- | --- | --- |
| `topicId` | URL path | Yes | `android` | The topic ID returned by `/api/quiz/topics`. |

### cURL

```bash
curl --request GET \
  --url http://localhost:8080/api/quiz/topics/android \
  --header 'Accept: application/json'
```

### Response

**Status:** `200 OK`

```json
{
  "success": true,
  "status": 200,
  "message": "Quiz topic loaded",
  "data": {
    "topicId": "android",
    "topicName": "Android",
    "subtopics": [
      {
        "id": "android_fundamentals",
        "name": "Android Fundamentals",
        "questions": [
          {
            "id": 1,
            "question": "Which component represents a single screen in Android?",
            "options": [
              "Service",
              "Activity",
              "BroadcastReceiver",
              "ContentProvider"
            ],
            "correctAnswer": 1,
            "explanation": "An Activity represents a screen that users can interact with."
          }
        ]
      }
    ]
  }
}
```

## Error response

If the topic ID does not exist:

**Status:** `404 Not Found`

```json
{
  "success": false,
  "status": 404,
  "message": "Quiz topic not found",
  "data": {
    "timestamp": "2026-12-14T00:00:00Z",
    "path": "See request URL"
  }
}
```

## Content structure

```text
Quiz
├── Topics.json
├── Android.json
├── Kotlin.json
├── iOS.json
└── Java.json
```

`Topics.json` is used by the topics endpoint. Each topic's `file` field points to the JSON file returned by the specific-topic endpoint.
