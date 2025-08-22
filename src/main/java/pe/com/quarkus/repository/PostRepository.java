package pe.com.quarkus.repository;

import java.util.List;
import pe.com.quarkus.dtos.PostDto;

public interface PostRepository {
    List<PostDto> getPostsByUser(Integer userId);
}
