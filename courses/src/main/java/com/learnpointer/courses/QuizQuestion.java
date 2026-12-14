package com.learnpointer.courses;

import java.util.List;

public record QuizQuestion(int id, String question, List<String> options, int correctAnswer, String explanation) {
}
