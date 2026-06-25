package controller;

import dtos.answerRequestDTO;
import dtos.answerResponseDTO;
import dtos.questionDTO;
import entities.quizLessonEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import service.QuizService;

import java.util.List;

//That's it. Three endpoints, now go build the controller.
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@RestController

public class AppController {

    //di a service
    private final QuizService appService;

    @GetMapping("/api/lesson/{topic}")
    public quizLessonEntity getLessonByTopic(@PathVariable String topic){
        return appService.getLessonrepo(topic);
    }

    @GetMapping("/api/questions/{topic}")
    public List<questionDTO> getQuestions(@PathVariable String topic){
       return appService.getQuestionByTopic(topic);
    }

    @PostMapping("/api/answer")
    public answerResponseDTO checkAnswer(@RequestBody answerRequestDTO newAnswerRequest){
        return appService.checkAnswer(newAnswerRequest.getId(), newAnswerRequest.getSelectedAnswer());
    }


}
