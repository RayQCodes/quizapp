package repository;

import entities.quizLessonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface lessonRepo extends JpaRepository<quizLessonEntity, Long> {
    quizLessonEntity findByTopic(String topic);
}
