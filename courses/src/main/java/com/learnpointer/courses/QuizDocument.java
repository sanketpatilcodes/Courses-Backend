package com.learnpointer.courses;

import java.util.List;

public record QuizDocument(String topicId, String topicName, List<QuizSubtopic> subtopics) {
}
