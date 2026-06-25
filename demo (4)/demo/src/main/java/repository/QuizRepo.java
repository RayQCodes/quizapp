package repository;

import entities.quizQuestionsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizRepo extends JpaRepository<quizQuestionsEntity, Long> {
    //find by topic the questions

    List<quizQuestionsEntity> findByTopic(String topic);
}
