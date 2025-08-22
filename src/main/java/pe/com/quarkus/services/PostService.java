package pe.com.quarkus.services;

import java.util.List;

import pe.com.quarkus.dtos.PostDto;

public interface PostService {

    List<PostDto> getPostsByUser(Integer userId);

}
