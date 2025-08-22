package pe.com.quarkus.repository;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class PostEntity {
    private Integer id;
    private String title;
    private String body;
}
