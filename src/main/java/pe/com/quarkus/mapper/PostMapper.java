package pe.com.quarkus.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import pe.com.quarkus.dtos.PostDto;
import pe.com.quarkus.proxy.APIProxy;
import pe.com.quarkus.proxy.PostProxy;

@Mapper
public interface PostMapper {

    PostMapper INSTANCE = Mappers.getMapper(PostMapper.class); 
 
    PostDto postProxyToPost(APIProxy postProxy);
    List<PostDto> postListProxyToPost(List<PostProxy> postsProxies);

}
