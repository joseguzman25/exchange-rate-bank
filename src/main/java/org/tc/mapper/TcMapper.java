package org.tc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.tc.dto.TcDto;
import org.tc.proxy.TCProxy;

@Mapper
public interface TcMapper {
    TcMapper INSTANCE = Mappers.getMapper(TcMapper.class);

    TcDto tcProxyToTc(TCProxy tcProxy);
}
