package pe.com.quarkus.services;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;
import pe.com.quarkus.dtos.PostDto;
import pe.com.quarkus.repository.PostRepository;

@ApplicationScoped
@AllArgsConstructor
public class PostServiceImpl implements PostService {

    private PostRepository postRepository;

    @Override
    public List<PostDto> getPostsByUser(Integer userId) {
        return postRepository.getPostsByUser(userId);
    }
}
