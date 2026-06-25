package entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class quizQuestionsEntity {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private long id;
   public String topic;
    private String quizText;
    private String answerA;
    private String answerB;
    private String answerC;
    private String answerD;
    private String correctAns;



}
