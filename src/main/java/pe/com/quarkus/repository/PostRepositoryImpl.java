package pe.com.quarkus.repository;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.enterprise.context.ApplicationScoped;
import pe.com.quarkus.dtos.PostDto;
import pe.com.quarkus.mapper.PostMapper;
import pe.com.quarkus.proxy.APIProxy;
import pe.com.quarkus.proxy.PostProxy;

@ApplicationScoped
public class PostRepositoryImpl implements PostRepository {
    private final APIProxy apiProxy;

    public PostRepositoryImpl(@RestClient APIProxy apiProxy) {
        this.apiProxy = apiProxy;
    }

    @Override
    public List<PostDto> getPostsByUser(Integer userId) {
        List<PostProxy> proxyPosts = apiProxy.getPostsByUser(userId);
        return PostMapper.INSTANCE.postListProxyToPost(proxyPosts);
    }
}
