package com.learnpointer.courses;

import java.util.List;

public record QuizSubtopic(String id, String name, List<QuizQuestion> questions) {
}
