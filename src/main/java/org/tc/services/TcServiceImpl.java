package org.tc.services;

import org.tc.dto.TcDto;
import org.tc.repository_proxy.TcProxyRepository;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;

@ApplicationScoped
@AllArgsConstructor
public class TcServiceImpl implements TcService {

    private TcProxyRepository tcProxyRepository;
    
    @Override
    public TcDto getTcByDay() {
        return tcProxyRepository.getTcByDay();
    }
    
}
