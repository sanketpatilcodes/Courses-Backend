package com.learnpointer.courses;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

	private final TutorialContentService contentService;

	public QuizController(TutorialContentService contentService) {
		this.contentService = contentService;
	}

	@GetMapping("/topics")
	public ApiResponse<List<QuizTopic>> getQuizTopics() {
		return ApiResponse.success(200, "Quiz topics loaded", contentService.findQuizTopics());
	}

	@GetMapping("/topics/{topicId}")
	public ApiResponse<QuizDocument> getQuizTopic(@PathVariable String topicId) {
		return ApiResponse.success(200, "Quiz topic loaded", contentService.findQuizTopic(topicId));
	}
}
