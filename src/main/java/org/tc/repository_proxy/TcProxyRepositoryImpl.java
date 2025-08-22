package org.tc.repository_proxy;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.tc.dto.TcDto;
import org.tc.mapper.TcMapper;
import org.tc.proxy.APIProxy;
import org.tc.proxy.TCProxy;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TcProxyRepositoryImpl implements TcProxyRepository {

    private final APIProxy apiProxy;

    public TcProxyRepositoryImpl(@RestClient APIProxy apiProxy) {
        this.apiProxy = apiProxy;
    }

    @Override
    public TcDto getTcByDay() {
        TCProxy tcProxy = apiProxy.getTcOfDay();
        return TcMapper.INSTANCE.tcProxyToTc(tcProxy);
    }
    
}
