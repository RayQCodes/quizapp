package entities;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Data
@Entity
public class quizLessonEntity {
   //id , topic, content
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String topic;

    @Column(columnDefinition = "TEXT")
    private String content;
}
