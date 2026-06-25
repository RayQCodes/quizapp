package service;

import dtos.answerResponseDTO;
import dtos.questionDTO;
import entities.quizLessonEntity;
import entities.quizQuestionsEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import repository.QuizRepo;
import repository.lessonRepo;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class QuizService {

    //dependency inject the repo
    private final lessonRepo lessonrepo;
    private final QuizRepo quizquestionrepo;

    //get lesson by topics

    public quizLessonEntity getLessonrepo(String topic) {
        return lessonrepo.findByTopic(topic);
    }
    //get questio nby topic

    public List<questionDTO> getQuestionByTopic(String topicchosen) {
        //map questions
        List<quizQuestionsEntity> questionsEntityList = quizquestionrepo.findByTopic(topicchosen);
        List<questionDTO> dtoList = new ArrayList<>();
        //map dto
        //loop and set new answers
        for (quizQuestionsEntity question : questionsEntityList) {
            questionDTO newDTO = new questionDTO();
            newDTO.setId(question.getId());
            newDTO.setQuestionText(question.getQuizText());
            ArrayList<String> newList = new ArrayList<>();
            newList.add(question.getAnswerA());
            newList.add(question.getAnswerB());
            newList.add(question.getAnswerC());
            newList.add(question.getAnswerD());
            newDTO.setOptions(newList);
            dtoList.add(newDTO);
        }
        return dtoList;
    }


    //cechking answer
    public answerResponseDTO checkAnswer(Long questionId, String selectedAnswer){
        //check if user is right
        quizQuestionsEntity question = quizquestionrepo.findById(questionId).orElseThrow();
        answerResponseDTO answer = new answerResponseDTO();

        if(question.getCorrectAns().equals(selectedAnswer)){
            answer.setCorrect(true);
            answer.setCorrectAnswer(question.getCorrectAns());
            answer.setExplanation("you got it right boss!");
        } else {
            answer.setCorrect(false);
            answer.setCorrectAnswer(question.getCorrectAns());
            answer.setExplanation("Incorrect " + " the answer is " + question.getCorrectAns());
        }

        return answer;

    }




}
