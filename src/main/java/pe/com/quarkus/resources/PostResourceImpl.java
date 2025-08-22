package pe.com.quarkus.resources;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;
import pe.com.quarkus.dtos.PostDto;
import pe.com.quarkus.services.PostServiceImpl;

import java.util.List;

@ApplicationScoped
@AllArgsConstructor
public class PostResourceImpl implements PostResource {

    private PostServiceImpl postService;

    @Override
    public List<PostDto> getPostsByUser(Integer userId) {
        return postService.getPostsByUser(userId);
    }
}