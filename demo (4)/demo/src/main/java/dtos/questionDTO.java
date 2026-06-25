package dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Data
public class questionDTO {

    //have id , questiontext , and the options as list.
    private long id;
    private String questionText;
    List<String> options;

}
