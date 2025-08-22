package pe.com.quarkus.proxy;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class PostProxy {
    private Integer userId;
    private Integer id;
    private String title;
    private String body;
}