package dtos;

import lombok.Data;

@Data
public class answerResponseDTO {
    private boolean correct;
    private String correctAnswer;
    private String explanation;
}
