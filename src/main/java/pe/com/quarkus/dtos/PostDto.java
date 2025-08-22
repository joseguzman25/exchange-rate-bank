package pe.com.quarkus.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class PostDto {
    private Integer id;
    private String title;
    private String body;
}
